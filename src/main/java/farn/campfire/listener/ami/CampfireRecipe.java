package farn.campfire.listener.ami;

import net.glasslauncher.mods.alwaysmoreitems.api.SyncableRecipe;
import net.glasslauncher.mods.alwaysmoreitems.api.recipe.BlankRecipeWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Collections;
import java.util.List;

public class CampfireRecipe extends BlankRecipeWrapper implements SyncableRecipe {
    private final List<ItemStack> input;
    private final List<ItemStack> output;

    public CampfireRecipe(ItemStack input, ItemStack output) {
        this.input = Collections.singletonList(input);
        this.output = Collections.singletonList(output);
    }

    @Override
    public List<ItemStack> getInputs() {
        return input;
    }

    @Override
    public List<ItemStack> getOutputs() {
        return output;
    }

    @Override
    public NbtCompound exportRecipe() {
        NbtCompound compound = new NbtCompound();
        compound.put("input", fromItemStack(input));
        compound.put("output", fromItemStack(output));
        return compound;
    }

    @Override
    public Identifier getPlugin() {
        return CampfireAMI.ID;
    }

    private NbtCompound fromItemStack(List<ItemStack> stacks) {
        return stacks.get(0).writeNbt(new NbtCompound());
    }
}
