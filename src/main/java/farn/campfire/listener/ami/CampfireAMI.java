package farn.campfire.listener.ami;

import farn.campfire.CampFire;
import farn.campfire.recipe.CampFireInput;
import farn.campfire.recipe.CampFireRecipeManager;
import net.glasslauncher.mods.alwaysmoreitems.api.*;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CampfireAMI implements ModPluginProvider {
    public static final Identifier ID = CampFire.NAMESPACE.id("campfire_ami");
    public static final String CATEGORY = "campfire";

    @Override
    public String getName() {
        return "Campfire";
    }

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public void onAMIHelpersAvailable(AMIHelpers amiHelpers) {

    }

    @Override
    public void onItemRegistryAvailable(ItemRegistry itemRegistry) {

    }

    @Override
    public void register(ModRegistry registry) {
        CampFireRecipeManager.init();
        registry.addRecipeHandlers(new CampfireRecipeHandler());
        registry.addRecipeCategories(new CampfireRecipeCategory());
        registry.addRecipes(allPossibleRecipe());
    }

    @Override
    public void onRecipeRegistryAvailable(RecipeRegistry recipeRegistry) {

    }

    @Override
    public SyncableRecipe deserializeRecipe(NbtCompound recipe) {
        ItemStack input = new ItemStack(recipe.getCompound("input"));
        ItemStack output = new ItemStack(recipe.getCompound("output"));
        return new CampfireRecipe(input, output);
    }

    @Override
    public void updateBlacklist(AMIHelpers amiHelpers) {

    }

    private static List<CampfireRecipe> allPossibleRecipe() {
        List<CampfireRecipe> recipes = new ArrayList<>();
        for(Map.Entry<CampFireInput, ItemStack> entry : CampFireRecipeManager.getRecipes().entrySet()) {
            ItemStack output = entry.getValue();
            for(ItemStack input : entry.getKey().getInputs()) {
                recipes.add(new CampfireRecipe(input, output));
            }
        }
        return recipes;
    }
}
