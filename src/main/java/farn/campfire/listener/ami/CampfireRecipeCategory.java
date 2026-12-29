package farn.campfire.listener.ami;

import net.glasslauncher.mods.alwaysmoreitems.api.gui.*;
import net.glasslauncher.mods.alwaysmoreitems.api.recipe.RecipeCategory;
import net.glasslauncher.mods.alwaysmoreitems.api.recipe.RecipeWrapper;
import net.glasslauncher.mods.alwaysmoreitems.gui.DrawableHelper;
import net.minecraft.client.Minecraft;
import org.jspecify.annotations.NonNull;

import javax.annotation.Nonnull;

public class CampfireRecipeCategory implements RecipeCategory {
    protected static final int inputSlot = 0;
    protected static final int outputSlot = 1;
    @Nonnull
    protected final AnimatedDrawable flame;
    @Nonnull
    protected final AnimatedDrawable arrow;
    @Nonnull
    private final AMIDrawable background;

    public CampfireRecipeCategory() {
        this.background = DrawableHelper.createDrawable("/assets/campfire/gui/campfire.png", 37, 25, 100, 40);

        this.flame = new CampfireAnimatedIcon();

        StaticDrawable arrowDrawable = DrawableHelper.createDrawable("/gui/furnace.png", 176, 14, 24, 17);
        this.arrow = DrawableHelper.createAnimatedDrawable(arrowDrawable, 200, AnimatedDrawable.StartDirection.LEFT, false);
    }

    @Override
    public @NonNull String getUid() {
        return CampfireAMI.CATEGORY;
    }

    @Override
    public @NonNull String getTitle() {
        return "Campfire";
    }

    @Override
    public @NonNull AMIDrawable getBackground() {
        return this.background;
    }

    @Override
    public void drawExtras(Minecraft minecraft) {

    }

    @Override
    public void drawAnimations(Minecraft minecraft) {
        flame.draw(minecraft, 46, 26);
        arrow.draw(minecraft, 42, 9);
    }

    @Override
    public void setRecipe(@NonNull RecipeLayout recipeLayout, @NonNull RecipeWrapper recipeWrapper) {
        GuiItemStackGroup stackUI = recipeLayout.getItemStacks();
        stackUI.init(inputSlot, true, 0, 0);
        stackUI.init(outputSlot, false, 78, 9);

        stackUI.setFromRecipe(inputSlot, recipeWrapper.getInputs());
        stackUI.setFromRecipe(outputSlot, recipeWrapper.getOutputs());
    }
}
