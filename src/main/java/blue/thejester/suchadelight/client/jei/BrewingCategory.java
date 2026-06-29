package blue.thejester.suchadelight.client.jei;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.recipe.BrewingRecipe;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import com.mojang.blaze3d.vertex.PoseStack;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class BrewingCategory implements IRecipeCategory<BrewingRecipe> {
    public final static ResourceLocation UID = new ResourceLocation(SuchADelight.MODID, "brewing");
    public final static ResourceLocation TEXTURE =
            new ResourceLocation(SuchADelight.MODID, "textures/gui/keg_jei.png");

    private final IDrawable background;
    private final IDrawable icon;

    protected final IDrawableAnimated arrow;

    public BrewingCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(TEXTURE, 0, 0, 117, 57);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(SADBlocks.KEG.get()));
        arrow = helper.drawableBuilder(TEXTURE, 119, 1, 52, 16)
                .buildAnimated(2000, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override
    public RecipeType<BrewingRecipe> getRecipeType() {
        return JEISADPlugin.BREWING_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.literal("Brewing");
    }

    @Override
    public IDrawable getBackground() {
        return this.background;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, BrewingRecipe recipe, IFocusGroup focuses) {
        switch (recipe.getIngredients().size()) {
            case 4: builder.addSlot(RecipeIngredientRole.INPUT, 24, 28).addIngredients(recipe.getIngredients().get(3));
            case 3: builder.addSlot(RecipeIngredientRole.INPUT, 4, 28).addIngredients(recipe.getIngredients().get(2));
            case 2: builder.addSlot(RecipeIngredientRole.INPUT, 24, 8).addIngredients(recipe.getIngredients().get(1));
            case 1: builder.addSlot(RecipeIngredientRole.INPUT, 4, 8).addIngredients(recipe.getIngredients().get(0));
        }

        builder.addSlot(RecipeIngredientRole.OUTPUT, 98, 20).addItemStack(recipe.getResultItem());
    }

    @Override
    public void draw(BrewingRecipe recipe, IRecipeSlotsView recipeSlotsView, PoseStack matrixStack, double mouseX, double mouseY) {
        arrow.draw(matrixStack, 43, 20);
    }
}