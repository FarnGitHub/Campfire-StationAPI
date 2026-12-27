package farn.campfire.packet;

import farn.campfire.CampFireStationAPI;
import farn.campfire.block_entity.CampFireBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.NetworkHandler;
import net.minecraft.network.packet.Packet;
import net.modificationstation.stationapi.api.entity.player.PlayerHelper;
import net.modificationstation.stationapi.api.network.packet.ManagedPacket;
import net.modificationstation.stationapi.api.network.packet.PacketType;
import net.modificationstation.stationapi.api.util.SideUtil;
import org.jetbrains.annotations.NotNull;

import java.io.*;

public class CampfireUpdatePacket extends Packet implements ManagedPacket<CampfireUpdatePacket> {

    int x,y,z;
    public ItemStack[] stack = new ItemStack[4];
    public static final PacketType<CampfireUpdatePacket> TYPE = PacketType.builder(true, false, CampfireUpdatePacket::new).build();

    public CampfireUpdatePacket() {
        this.worldPacket = true;
    }

    @Environment(EnvType.SERVER)
    public CampfireUpdatePacket(CampFireBlockEntity te) {
        this();
        this.x = te.x;
        this.y = te.y;
        this.z = te.z;
        this.stack = te.cooking_food;
    }

    @Override
    public void read(DataInputStream stream) {
        try {
            this.x = stream.readInt();
            this.y = stream.readInt();
            this.z = stream.readInt();
            for(int slot = 0; slot < 4; slot++) {
               if(stream.readBoolean()) {
                   NbtCompound data = new NbtCompound();
                   data.read(stream);
                   stack[slot] = new ItemStack(data);
               } else stack[slot] = null;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void write(DataOutputStream stream) {
        try {
            stream.writeInt(x);
            stream.writeInt(y);
            stream.writeInt(z);
            for(int slot = 0; slot < 4; slot++) {
                ItemStack item = stack[slot];
                if(item != null) {
                    stream.writeBoolean(true);
                    item.writeNbt(new NbtCompound())
                        .write(stream);
                } else stream.writeBoolean(false);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void apply(NetworkHandler networkHandler) {
        SideUtil.run(() -> handleClient(networkHandler),()->{});
    }

    @Environment(EnvType.CLIENT)
    public void handleClient(NetworkHandler networkHandler) {
        try {
            PlayerEntity player = PlayerHelper.getPlayerFromPacketHandler(networkHandler);
            if(player.world.getBlockEntity(x,y,z) instanceof CampFireBlockEntity campFire)
                campFire.cooking_food = this.stack;
        } catch (Exception e){
            CampFireStationAPI.LOGGER.info(e);
        }

    }

    @Override
    public int size() {
        return 12;
    }

    @Override
    public @NotNull PacketType<CampfireUpdatePacket> getType() {
        return TYPE;
    }
}
