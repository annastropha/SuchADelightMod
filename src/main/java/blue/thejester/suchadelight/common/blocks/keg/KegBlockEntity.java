package blue.thejester.suchadelight.common.blocks.keg;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.network.ItemStackS2CPacket;
import blue.thejester.suchadelight.common.network.SADMessages;
import blue.thejester.suchadelight.common.recipe.BrewingRecipe;
import blue.thejester.suchadelight.common.registry.SADBlockEntities;
import blue.thejester.suchadelight.common.registry.SADRecipeTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RecipeWrapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.mixin.accessor.RecipeManagerAccessor;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class KegBlockEntity extends BlockEntity {

    public static final int OUTPUT_SLOT = 4;
    public static final int INVENTORY_SIZE = OUTPUT_SLOT + 1;
    private static final String INVENTORY_NBT_TAG = "inventory";

    private final ItemStackHandler inventory;
    private final LazyOptional<IItemHandler> inputHandler;

    protected final ContainerData cookingPotData;
    private ItemStack mealContainerStack;
    private ResourceLocation runningRecipeResource;
    private BrewingRecipe runningRecipe = null;
    private float xpStored = 0;

    public KegBlockEntity(BlockPos position, BlockState state) {
        super(SADBlockEntities.KEG_BLOCK_ENTITY.get(), position, state);
        this.inventory = createHandler();
        this.inputHandler = LazyOptional.of(() -> new KegItemHandler(inventory, Direction.UP));
        this.mealContainerStack = ItemStack.EMPTY;
        this.cookingPotData = new SimpleContainerData(2);
    }

    private int getCookTime() {
        return cookingPotData.get(0);
    }

    private int getCookTimeTotal() {
        return cookingPotData.get(1);
    }

    private void setCookTime(int x) {
        cookingPotData.set(0, x);
    }

    private void setCookTimeTotal(int x) {
        cookingPotData.set(1, x);
    }

    private ItemStackHandler createHandler() {
        return new ItemStackHandler(INVENTORY_SIZE) {
            @Override
            protected void onContentsChanged(int slot) {
                setChanged();
                if (!level.isClientSide()) {
                    SADMessages.sendToClients(new ItemStackS2CPacket(this, worldPosition));
                }
            }

            @Override
            public int getSlotLimit(int slot) {
                return 1;
            }
        };
    }

    public void setHandler(ItemStackHandler itemStackHandler) {
        for (int i = 0; i < itemStackHandler.getSlots(); i++) {
            inventory.setStackInSlot(i, itemStackHandler.getStackInSlot(i));
        }
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap.equals(ForgeCapabilities.ITEM_HANDLER)) {
            if (getBlockState().getValue(KegBlock.OPEN)) {
                if (!hasActiveRecipe()) {
                    //Only if it is open and there is no recipe,
                    if (side == null || side.equals(Direction.UP)) {
                        //Input only
                        if (!hasOutput()) {
                            //and there is no output
                            return inputHandler.cast();
                        }
                    }
                }
            }
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        inputHandler.invalidate();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        tag.put(INVENTORY_NBT_TAG, inventory.serializeNBT());
        tag.put("Container", mealContainerStack.serializeNBT());
        tag.putInt("cookingTime", getCookTime());
        tag.putInt("cookingTimeTotal", getCookTimeTotal());
        tag.putString("runningRecipe", runningRecipeResource == null ? "" : runningRecipeResource.toString());
        super.saveAdditional(tag);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        inventory.deserializeNBT(tag.getCompound(INVENTORY_NBT_TAG));
        mealContainerStack = ItemStack.of(tag.getCompound("Container"));
        setCookTime(tag.getInt("cookingTime"));
        setCookTimeTotal(tag.getInt("cookingTimeTotal"));
        String rrrs = tag.getString("runningRecipe");
        runningRecipeResource = rrrs.isEmpty() ? null : new ResourceLocation(rrrs);
    }

    public void dropContents() {
        SimpleContainer inv = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < OUTPUT_SLOT; i++) {
            inv.setItem(i, inventory.getStackInSlot(i));
        }
        if (this.level != null) {
            Containers.dropContents(this.level, this.worldPosition, inv);
        }
    }

    public boolean hasInput() {
        for (int i = 0; i < OUTPUT_SLOT; ++i) {
            if (!inventory.getStackInSlot(i).isEmpty()) return true;
        }
        return false;
    }

    public static void serverTick(Level level, BlockPos blockPos, BlockState blockState, KegBlockEntity blockEntity) {
        if (level.isClientSide()) {
            return;
        }
        boolean checkState = false;
        //if open
        if (blockState.getValue(KegBlock.OPEN)) {
            //lose some progress
            blockEntity.setCookTime(Mth.clamp(blockEntity.getCookTime() - 2, 0, blockEntity.getCookTimeTotal()));
            checkState = blockEntity.hasActiveRecipe() && level.isLoaded(blockPos);
        } else { //if closed
            //if doing recipe
            if (blockEntity.hasActiveRecipe() && level.isLoaded(blockPos)) {
                //progress recipe with light
                int progress = 32 - level.getRawBrightness(blockPos, 0);
                // SuchADelight.LOGGER.info("PROGRESS TICK: " + progress);
                blockEntity.setCookTime(Mth.clamp(blockEntity.getCookTime() + progress, 0, blockEntity.getCookTimeTotal()));
                checkState = true;
                //when done
                if (blockEntity.getCookTime() >= blockEntity.getCookTimeTotal()) {
                    //fill the output and container slots
                    blockEntity.inventory.setStackInSlot(OUTPUT_SLOT, blockEntity.getActiveRecipe().getResultItem().copy());
                    blockEntity.mealContainerStack = blockEntity.getActiveRecipe().getOutputContainer().copy();
                    //clear the recipe
                    blockEntity.setActiveRecipe(null);
                    //and set state to done
                    level.setBlockAndUpdate(blockPos, level.getBlockState(blockPos).setValue(KegBlock.STATE, KegBlock.KegState.DONE));
                }
            }
        }
        if (checkState) {
            //check for progress to update state/model
            KegBlock.KegState prevState = blockState.getValue(KegBlock.STATE);
            KegBlock.KegState newState = blockEntity.getProgressState();
            if (!prevState.equals(newState)) {
                level.setBlockAndUpdate(blockPos, level.getBlockState(blockPos).setValue(KegBlock.STATE, newState));
            }
        }
    }

    private static void splitAndSpawnExperience(ServerLevel level, Vec3 pos, float experience) {
        int expTotal = Mth.floor(experience);
        float expFraction = Mth.frac(experience);
        if (expFraction != 0.0F && Math.random() < (double) expFraction) {
            ++expTotal;
        }

        ExperienceOrb.award(level, pos, expTotal);
    }

    private boolean hasActiveRecipe() {
        return getActiveRecipe() != null;
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, KegBlockEntity kegEntity) {
        RandomSource rng = level.random;
        //throw bubbles around the lid
        if (rng.nextFloat() < 0.2F) {
            if (kegEntity.inWorkingState(state)) {
                Direction face = Direction.Plane.HORIZONTAL.getRandomDirection(rng);
                float rv1 = rng.nextFloat() - 0.5f;
                float rv2 = rng.nextFloat() - 0.5f;

                float x = pos.getX() + 0.5f + face.getNormal().getX() * 0.3f + Mth.abs(face.getNormal().getZ()) * rv1 * .6f;
                float z = pos.getZ() + 0.5f + face.getNormal().getZ() * 0.3f + Mth.abs(face.getNormal().getX()) * rv2 * .6f;
                float y = pos.getY() + 1.05f;
                level.addParticle(ParticleTypes.BUBBLE_POP, x, y, z, 0.0D, 0.0D, 0.0D);
            }
        }
        if (rng.nextFloat() < 0.2F * (1 - level.getRawBrightness(pos, 0) / 16f)) {
            if (kegEntity.inWorkingState(state)) {
                Direction face = Direction.Plane.HORIZONTAL.getRandomDirection(rng);
                float rv1 = rng.nextFloat() - 0.5f;
                float rv2 = rng.nextFloat() - 0.5f;
                float rv3 = rng.nextFloat();

                float x = pos.getX() + 0.5f + face.getNormal().getX() * 0.5f + Mth.abs(face.getNormal().getZ()) * rv1;
                float z = pos.getZ() + 0.5f + face.getNormal().getZ() * 0.5f + Mth.abs(face.getNormal().getX()) * rv2;
                float y = pos.getY() + 0.1f + rv3 * rv3;


                level.addParticle(ParticleTypes.CRIT, x, y, z, 0.0D, 0.0D, 0.0D);
            }
        }

    }

    private boolean inWorkingState(BlockState state) {
        return KegBlock.KegState.isWorking(state);
    }

    private void setActiveRecipe(BrewingRecipe recipe) {
        runningRecipe = recipe;
        runningRecipeResource = recipe == null ? null : recipe.getId();
    }

    private BrewingRecipe getActiveRecipe() {
        if (level == null) {
            return null;
        }
        //if the recipe and location are null, return null
        if (runningRecipe != null) {
            return runningRecipe;
        } else {
            if (runningRecipeResource == null) {
                return null;
            } else {
                Recipe<RecipeWrapper> recipe = ((RecipeManagerAccessor) level.getRecipeManager())
                        .getRecipeMap(SADRecipeTypes.BREWING.get())
                        .get(runningRecipeResource);
                if (recipe instanceof BrewingRecipe brewingRecipe) {
                    runningRecipe = brewingRecipe;
                } else {
                    runningRecipeResource = null;
                }
                return getActiveRecipe();
            }
        }
        //if the recipe is there, return that
        //otherwise get the recipe. Either null the location or set it, and call again
    }

    private KegBlock.KegState getProgressState() {
        int f = (int) (getCookTime() * 3f / getCookTimeTotal());
        return switch (f) {
            case 0 -> KegBlock.KegState.WORK_0;
            case 1 -> KegBlock.KegState.WORK_1;
            default -> KegBlock.KegState.WORK_2;
        };
    }

    public boolean addStack(ItemStack stack) {
        if (stack.hasTag() || stack.isEmpty() || hasOutput()) {
            return false;
        }
        for (int i = 0; i < OUTPUT_SLOT; i++) {
            if (inventory.getStackInSlot(i).isEmpty()) {
                inventory.setStackInSlot(i, new ItemStack(stack.getItem()));
                stack.shrink(1);
                return true;
            }
        }
        return false;
    }


    public boolean removeStack(Player player) {

        for (int i = OUTPUT_SLOT - 1; i >= 0; i--) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) {
                inventory.setStackInSlot(i, ItemStack.EMPTY);
                if (!player.getInventory().add(stack)) {
                    player.drop(stack, false);
                }
                return true;
            }
        }
        return false;
    }

    public ItemStack getMeal() {
        return inventory.getStackInSlot(OUTPUT_SLOT);
    }

    public ItemStack getContainer() {
        if (!mealContainerStack.isEmpty()) {
            return mealContainerStack;
        } else {
            return getMeal().getCraftingRemainingItem();
        }
    }

    public List<ItemStack> getIngredients(boolean clearSlots) {
        ArrayList<ItemStack> inv = new ArrayList<>();
        for (int i = 0; i < OUTPUT_SLOT; i++) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                inv.add(inventory.getStackInSlot(i));
                if (clearSlots) {
                    inventory.setStackInSlot(i, ItemStack.EMPTY);
                }
            }
        }
        return inv;
    }

    public List<ItemStack> getIngredients() {
        return getIngredients(false);
    }

    public int getIngredientCount() {
        int acc = 0;
        for (int i = 0; i < OUTPUT_SLOT; i++) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                acc++;
            }
        }
        return acc;
    }

    public ItemStack getOutput(ItemStack stack, Player player, BlockPos blockPos) {
        ItemStack potentialOutput = getMeal();
        Item correctContainer = getContainer().getItem();
        boolean success = false;
        if (correctContainer == Items.AIR) {
            success = true;
        } else if (stack.is(correctContainer)) {
            stack.shrink(1);
            success = true;
        } else {
            //correct container is not air and we don't have it
            if (player != null) {
                player.displayClientMessage(Component.translatable("suchadelight.block.keg.invalid_container"), true);
            }
        }
        if (success) {
            if (player != null) {
                awardExp(player);
            }
            inventory.setStackInSlot(OUTPUT_SLOT, ItemStack.EMPTY);
            level.setBlockAndUpdate(blockPos, level.getBlockState(blockPos).setValue(KegBlock.STATE, KegBlock.KegState.EMPTY));
            return potentialOutput;
        }
        return null;
    }

    private void awardExp(Player pPlayer) {
        if (!pPlayer.level.isClientSide && pPlayer.getLevel() instanceof ServerLevel) {
            splitAndSpawnExperience((ServerLevel) pPlayer.getLevel(), pPlayer.position(), xpStored);
        }
    }

    public boolean hasOutput() {
        ItemStack potentialOutput = getMeal();
        return !potentialOutput.isEmpty();
    }

    public boolean tryStartCraft() {
        if (getActiveRecipe() != null || !getMeal().isEmpty()) {
            return false;
        }

        Optional<BrewingRecipe> recipe = level.getRecipeManager().getRecipeFor(SADRecipeTypes.BREWING.get(), new RecipeWrapper(inventory), level);
        if (recipe.isPresent()) {
            setActiveRecipe(recipe.get());
            for (int i = 0; i < OUTPUT_SLOT; i++) {
                inventory.setStackInSlot(i, inventory.getStackInSlot(i).getCraftingRemainingItem());
            }
            setCookTime(0);
            setCookTimeTotal(recipe.get().getCookTime());
            return true;
        } else {
            return false;
        }
    }

    public String stateDump() {
        StringBuilder invStringBuilder = new StringBuilder();
        for (int i = 0; i < OUTPUT_SLOT; i++) {
            invStringBuilder.append(inventory.getStackInSlot(i).getItem());
            invStringBuilder.append(", ");
        }
        String invString = invStringBuilder.toString();
        String output = inventory.getStackInSlot(OUTPUT_SLOT).getItem().toString();
        String container = mealContainerStack.getItem().toString();
        String recipe = runningRecipe == null ? "null" : runningRecipe.getId().toString();
        String recipeResource = runningRecipeResource == null ? "null" : runningRecipeResource.toString();
        return "INVENTORY: " + invString +
                "\n OUTPUT: " + output +
                "\n CONTAINER: " + container +
                "\n TIMERS: " + getCookTime() + "/" + getCookTimeTotal() +
                "\n RECIPE: " + recipe +
                "\n RECIPE_R: " + recipeResource;

    }
}
