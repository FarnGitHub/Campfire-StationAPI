package farn.campfire.listener.ami;

import farn.campfire.recipe.CampFireInput;
import net.glasslauncher.mods.alwaysmoreitems.api.SyncableRecipe;
import net.glasslauncher.mods.alwaysmoreitems.api.recipe.BlankRecipeWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.modificationstation.stationapi.api.util.Identifier;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class CampfireRecipe extends BlankRecipeWrapper implements SyncableRecipe {
    private final List<List<ItemStack>> inputs;
    private final List<ItemStack> output;

    public CampfireRecipe(Map.Entry<CampFireInput, ItemStack> entry) {
        this(entry.getKey().getInputs(), entry.getValue());
    }

    public CampfireRecipe(List<ItemStack> inputs, ItemStack output) {
        this.inputs = Collections.singletonList(inputs);
        this.output = Collections.singletonList(output);
    }

    @Override
    public List<List<ItemStack>> getInputs() {
        return inputs;
    }

    @Override
    public List<ItemStack> getOutputs() {
        return output;
    }

    @Override
    public NbtCompound exportRecipe() {
        NbtCompound compound = new NbtCompound();
        NbtList list = new NbtList();
        compound.put("inputs", list);
        this.inputs.get(0).forEach(stack -> list.add(stack.writeNbt(new NbtCompound())));
        compound.put("output", output.get(0).writeNbt(new NbtCompound()));
        return compound;
    }

    @Override
    public Identifier getPlugin() {
        return CampfireAMI.ID;
    }
}
