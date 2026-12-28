package farn.campfire;

import farn.campfire.block.CampFireBlock;
import farn.campfire.block.entity.CampFireBlockEntity;
import farn.campfire.block.entity.CampFireBlockEntityRenderer;
import farn.campfire.listener.CampFireGlassConfig;
import farn.campfire.packet.CampfireUpdatePacket;
import farn.campfire.recipe.CampfireJsonRecipeManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.client.event.block.entity.BlockEntityRendererRegisterEvent;
import net.modificationstation.stationapi.api.event.block.entity.BlockEntityRegisterEvent;
import net.modificationstation.stationapi.api.event.init.InitFinishedEvent;
import net.modificationstation.stationapi.api.event.network.packet.PacketRegisterEvent;
import net.modificationstation.stationapi.api.event.registry.BlockRegistryEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.registry.PacketTypeRegistry;
import net.modificationstation.stationapi.api.registry.Registry;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;
import org.apache.logging.log4j.Logger;

@SuppressWarnings("unused")
public class CampFire {
    @Entrypoint.Namespace
    public static Namespace NAMESPACE = Null.get();

    @Entrypoint.Logger
    public static Logger LOGGER = Null.get();

    @ConfigRoot(value="campfire_config", visibleName="Campfire Configuration")
    public static final CampFireGlassConfig CONFIG = new CampFireGlassConfig();

    public static Block CAMPFIRE;

    @EventListener
    public void readCampfireJsonRecipe(InitFinishedEvent event) {
        CampfireJsonRecipeManager.readAll();
    }

    @EventListener
    public void registerBlocks(BlockRegistryEvent event) {
        CAMPFIRE = new CampFireBlock(NAMESPACE.id("campfire"), Material.WOOD).setTranslationKey(NAMESPACE, "camp_fire").setSoundGroup(Block.WOOD_SOUND_GROUP).setHardness(0.5F);
    }

    @EventListener
    public void registerBlockEntity(BlockEntityRegisterEvent event) {
        event.register(NAMESPACE.id("Campfire_entity"), CampFireBlockEntity.class);
    }

    @EventListener
    public void registerPacket(PacketRegisterEvent event) {
        Registry.register(PacketTypeRegistry.INSTANCE, NAMESPACE.id("campfire_client"), CampfireUpdatePacket.TYPE);
    }

    @Environment(EnvType.CLIENT)
    @EventListener
    public void registerTileEntityRender(BlockEntityRendererRegisterEvent e) {
        e.renderers.put(CampFireBlockEntity.class, new CampFireBlockEntityRenderer());
    }
}
