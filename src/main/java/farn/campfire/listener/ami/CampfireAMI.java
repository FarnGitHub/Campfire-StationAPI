package farn.campfire.listener.ami;

import farn.campfire.CampFire;
import farn.campfire.recipe.CampFireRecipeManager;
import net.glasslauncher.mods.alwaysmoreitems.api.*;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.ArrayList;
import java.util.List;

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
        registry.addRecipes(
                CampFireRecipeManager
                .getRecipes()
                .entrySet()
                .stream()
                .map(CampfireRecipe::new)
                .toList()
        );
        registry.addRecipeCategories(new CampfireRecipeCategory());
    }

    @Override
    public void onRecipeRegistryAvailable(RecipeRegistry recipeRegistry) {

    }

    @Override
    public SyncableRecipe deserializeRecipe(NbtCompound recipe) {
        ItemStack output = new ItemStack(recipe.getCompound("output"));
        List<ItemStack> inputs = new ArrayList<>();
        NbtList inputsTag = recipe.getList("inputs");
        for(int i = 0; i < inputsTag.size(); ++i) {
            NbtCompound inputCom = (NbtCompound) inputsTag.get(i);
            inputs.add(new ItemStack(inputCom));
        }
        return new CampfireRecipe(inputs, output);
    }

    @Override
    public void updateBlacklist(AMIHelpers amiHelpers) {

    }
}
