package farn.campfire.recipe;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.registry.ItemRegistry;
import net.modificationstation.stationapi.api.tag.TagKey;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public interface CampFireInput {

    boolean match(ItemStack input);

    List<ItemStack> getInputs();

    class TagInput implements CampFireInput {
        private final TagKey<Item> tag;

        public TagInput(TagKey<Item> tag) {
            this.tag = tag;
        }

        @Override
        public boolean match(ItemStack input) {
            return input.isIn(tag);
        }

        @Override
        public List<ItemStack> getInputs() {
            List<ItemStack> stacks = new ArrayList<>();
            ItemRegistry.INSTANCE.getEntryList(tag).ifPresent(
                entryList -> entryList.forEach(entry -> stacks.add(new ItemStack(entry.value()))
            ));
            return stacks;
        }

    }

    class ItemStackInput implements CampFireInput {
        private final ItemStack item;

        public ItemStackInput(ItemStack item) {
            this.item = item;
        }

        @Override
        public boolean match(ItemStack input) {
            return item.isItemEqual(input);
        }

        @Override
        public List<ItemStack> getInputs() {
            return Collections.singletonList(item);
        }

    }
}
