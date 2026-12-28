package farn.campfire.recipe;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.tag.TagKey;

public abstract class CampfireRecipe<T> {
    T input;
    ItemStack output;

    public CampfireRecipe(T input, ItemStack output) {
        this.input = input;
        this.output = output;
    }

    abstract boolean matches(ItemStack inputStack);

    public static class TagRecipe extends CampfireRecipe<TagKey<Item>> {
        public TagRecipe(TagKey<Item> input, ItemStack output) {
            super(input, output);
        }

        @Override
        boolean matches(ItemStack inputStack) {
            return inputStack.isIn(this.input);
        }
    }

    public static class ItemStackRecipe extends CampfireRecipe<ItemStack> {

        public ItemStackRecipe(ItemStack input, ItemStack output) {
            super(input, output);
        }

        @Override
        boolean matches(ItemStack inputStack) {
            return inputStack.equals(this.input);
        }
    }
}
