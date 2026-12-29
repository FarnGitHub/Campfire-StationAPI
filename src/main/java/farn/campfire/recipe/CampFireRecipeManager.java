package farn.campfire.recipe;
import com.google.gson.Gson;
import farn.campfire.CampFire;
import farn.campfire.event.RegisterCampfireRecipeEvent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.StationAPI;
import net.modificationstation.stationapi.api.item.json.JsonItemKey;
import net.modificationstation.stationapi.api.resource.DataManager;
import net.modificationstation.stationapi.api.resource.ResourceFinder;
import net.modificationstation.stationapi.api.tag.TagKey;

import java.io.BufferedReader;
import java.util.*;

public class CampFireRecipeManager {
    private static final Map<CampFireInput, ItemStack> recipes = new HashMap<>();
    private static boolean loaded = false;

    private CampFireRecipeManager() {
    }

    public static void init() {
        if(loaded) return;
        loaded = true;
        StationAPI.EVENT_BUS.post(new RegisterCampfireRecipeEvent());
        Gson gson = new Gson();
        ResourceFinder.json("campfire_recipe")
                .findResources(DataManager.INSTANCE)
                .forEach((id, resource) -> {
                    try(BufferedReader reader = resource.getReader()) {
                        JsonCooking pair = gson.fromJson(reader, JsonCooking.class);
                        ItemStack outputStack = pair.output.getItemStack();
                        pair.input.get()
                                .ifLeft(stack -> CampFireRecipeManager.addRecipe(stack, outputStack))
                                .ifRight(tag -> CampFireRecipeManager.addRecipe(tag, outputStack));
                    } catch (Exception e) {
                        //noinspection StringConcatenationArgumentToLogCall
                        CampFire.LOGGER.error("error while reading " + id, e);
                    }
                });
    }

    public static class JsonCooking {
        public JsonItemKey input;
        public JsonItemKey output;
    }

    public static void addRecipe(CampFireInput recipe, ItemStack output) {
        recipes.put(recipe, output);
    }

    public static void addRecipe(ItemStack inputStack, ItemStack output) {
        addRecipe(new CampFireInput.ItemStackInput(inputStack), output);
    }

    public static void addRecipe(TagKey<Item> tag, ItemStack output) {
        addRecipe(new CampFireInput.TagInput(tag), output);
    }

    public static Map<CampFireInput, ItemStack> getRecipes() {
        return recipes;
    }

    public static ItemStack getResultFor(ItemStack input) {
        if(input != null)
            for(Map.Entry<CampFireInput, ItemStack> entry : recipes.entrySet())
                if(entry.getKey().match(input)) return entry.getValue();
        return null;
    }
}
