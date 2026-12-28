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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.client.event.block.entity.BlockEntityRendererRegisterEvent;
import net.modificationstation.stationapi.api.event.block.entity.BlockEntityRegisterEvent;
import net.modificationstation.stationapi.api.event.init.InitFinishedEvent;
import net.modificationstation.stationapi.api.event.network.packet.PacketRegisterEvent;
import net.modificationstation.stationapi.api.event.recipe.RecipeRegisterEvent;
import net.modificationstation.stationapi.api.event.registry.BlockRegistryEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.network.packet.MessagePacket;
import net.modificationstation.stationapi.api.recipe.CraftingRegistry;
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
    public void readJsonRecipe(InitFinishedEvent event) {
        CampfireJsonRecipeManager.readAll();
    }

    @EventListener
    public void registerBlocks(BlockRegistryEvent event) {
        CAMPFIRE = new CampFireBlock(NAMESPACE.id("campfire"), Material.WOOD).setTranslationKey(NAMESPACE, "camp_fire").setSoundGroup(Block.WOOD_SOUND_GROUP).setHardness(0.5F);
    }

    @EventListener
    public void registerRecipe(RecipeRegisterEvent event) {
        RecipeRegisterEvent.Vanilla type = RecipeRegisterEvent.Vanilla.fromType(event.recipeId);

        if(type == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED) {
            CraftingRegistry.addShapedRecipe(new ItemStack(CAMPFIRE),
                    " s ",
                            "scs",
                            "lll",
                    's', Item.STICK,
                    'c', new ItemStack(Item.COAL, 1, 1),
                    'l', Block.LOG);
            CraftingRegistry.addShapedRecipe(new ItemStack(CAMPFIRE),
                    " s ",
                            "scs",
                            "lll",
                    's', Item.STICK,
                    'c', new ItemStack(Item.COAL, 1, 0),
                    'l', Block.LOG);

        }

    }

    @EventListener
    public void registerBlockEntity(BlockEntityRegisterEvent event) {
        event.register(NAMESPACE.id("Campfire_entity"), CampFireBlockEntity.class);
    }

    @EventListener
    public void registerTileEntityRender(BlockEntityRendererRegisterEvent e) {
        e.renderers.put(CampFireBlockEntity.class, new CampFireBlockEntityRenderer());
    }

    @EventListener
    public void registerPacket(PacketRegisterEvent event) {
        Registry.register(PacketTypeRegistry.INSTANCE, NAMESPACE.id("campfire_client"), CampfireUpdatePacket.TYPE);
    }

    @Environment(EnvType.CLIENT)
    private void parseCampfireData(PlayerEntity playerEntity, MessagePacket messagePacket) {
        if(playerEntity.world.getBlockEntity
                (messagePacket.ints[0],messagePacket.ints[1],messagePacket.ints[2])
                instanceof CampFireBlockEntity campfire)
        {
            for(int index = 0; index < 4; ++index) {
                if (messagePacket.ints[index + 3] != 0)
                    campfire.setStack(index, new ItemStack(messagePacket.ints[index + 3], 1, messagePacket.ints[index + 7]));
                else
                    campfire.setStack(index, null);
            }
        }
    }
}
