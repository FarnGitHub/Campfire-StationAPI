package farn.campfire.recipe;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.tag.TagKey;

public interface CampfireRecipe {

    ItemStack getResult(ItemStack inputStack);

    class TagRecipe implements CampfireRecipe {
        private final TagKey<Item> input;
        private final ItemStack output;

        public TagRecipe(TagKey<Item> input, ItemStack output) {
            this.input = input;
            this.output = output;
        }

        @Override
        public ItemStack getResult(ItemStack inputStack) {
            return inputStack.isIn(this.input) ? this.output : null;
        }
    }

    class ItemStackRecipe implements CampfireRecipe {
        private final ItemStack input;
        private final ItemStack output;

        public ItemStackRecipe(ItemStack input, ItemStack output) {
            this.input = input;
            this.output = output;
        }

        @Override
        public ItemStack getResult(ItemStack inputStack) {
            return inputStack.equals(this.input) ? this.output : null;
        }
    }
}
