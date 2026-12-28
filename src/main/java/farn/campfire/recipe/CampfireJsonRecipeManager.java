package farn.campfire.recipe;

import com.google.gson.Gson;
import farn.campfire.CampFire;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.item.json.JsonItemKey;
import net.modificationstation.stationapi.api.resource.DataManager;
import net.modificationstation.stationapi.api.resource.ResourceFinder;

import java.io.*;

public class CampfireJsonRecipeManager {

    private CampfireJsonRecipeManager() {
    }

    public static void readAll() {
        Gson gson = new Gson();
        ResourceFinder.json("campfire_recipe")
                      .findResources(DataManager.INSTANCE)
                      .forEach((id, resource) -> {
            try(BufferedReader reader = resource.getReader()) {
                addRecipeFromPair(gson.fromJson(reader, RecipePair.class));
            } catch (Exception e) {
                //noinspection StringConcatenationArgumentToLogCall
                CampFire.LOGGER.error("error while reading " + id, e);
            }
        });
    }

    public static void addRecipeFromPair(RecipePair pair) {
        ItemStack outputStack = pair.output.getItemStack();
        pair.input.get()
                .ifLeft(stack -> CampFireRecipeManager.addRecipe(stack, outputStack))
                .ifRight(tag -> CampFireRecipeManager.addRecipe(tag, outputStack));
    }

    public static class RecipePair {
        public JsonItemKey input;
        public JsonItemKey output;
    }
}
