package farn.campfire.listener.ami;

import net.glasslauncher.mods.alwaysmoreitems.api.recipe.RecipeHandler;
import net.glasslauncher.mods.alwaysmoreitems.api.recipe.RecipeWrapper;
import org.jspecify.annotations.NonNull;

public class CampfireRecipeHandler implements RecipeHandler<CampfireRecipe> {
    @Override
    public @NonNull Class<CampfireRecipe> getRecipeClass() {
        return CampfireRecipe.class;
    }

    @Override
    public @NonNull String getRecipeCategoryUid() {
        return CampfireAMI.CATEGORY;
    }

    @Override
    public @NonNull RecipeWrapper getRecipeWrapper(@NonNull CampfireRecipe recipe) {
        return recipe;
    }

    @Override
    public boolean isRecipeValid(@NonNull CampfireRecipe recipe) {
        return !recipe.getInputs().isEmpty() && !recipe.getOutputs().isEmpty();
    }
}
