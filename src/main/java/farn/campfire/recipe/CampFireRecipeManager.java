package farn.campfire.recipe;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.tag.TagKey;

import java.util.ArrayList;
import java.util.List;

public class CampFireRecipeManager {
    private static final List<CampfireRecipe<?>> recipes = new ArrayList<>();

    private CampFireRecipeManager() {
    }

    @SuppressWarnings("unused")
    public static void addRecipe(CampfireRecipe<?> recipe) {
        recipes.add(recipe);
    }

    public static void addRecipe(ItemStack input, ItemStack output) {
        recipes.add(new CampfireRecipe.ItemStackRecipe(input, output));
    }

    public static void addRecipe(TagKey<Item> input, ItemStack output) {
        recipes.add(new CampfireRecipe.TagRecipe(input, output));
    }

    public static ItemStack getResultFor(ItemStack input) {
        for(CampfireRecipe<?> recipe : recipes)
            if(recipe.matches(input)) return recipe.output.copy();
        return null;
    }
}
