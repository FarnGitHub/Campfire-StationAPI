package farn.campfire.block.entity;

import farn.farn_util.api.static_item.StaticItemRendererAPI;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.ItemEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.BlockItem;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.state.property.Properties;
import org.lwjgl.opengl.GL11;

import net.minecraft.item.ItemStack;

public class CampFireBlockEntityRenderer extends BlockEntityRenderer {
    private static final double FOOD_WIDTH = 0.8125;
    private static final double FOOD_HEIGHT = 0.45;
    private static final double SCALE = 0.0625;
    private static final double[][] RENDER_POSITION_ITEM = new double[][] {
            {FOOD_WIDTH + SCALE, FOOD_HEIGHT, 1 - FOOD_WIDTH},
            {FOOD_WIDTH, FOOD_HEIGHT, FOOD_WIDTH + SCALE},
            {1 - FOOD_WIDTH - SCALE, FOOD_HEIGHT, FOOD_WIDTH},
            {1 - FOOD_WIDTH, FOOD_HEIGHT, 1 - FOOD_WIDTH - SCALE}
    };
    private static final double[][] RENDER_POSITION_BLOCK_ITEM = new double[][] {
            {FOOD_WIDTH, FOOD_HEIGHT, 1 - FOOD_WIDTH},
            {FOOD_WIDTH, FOOD_HEIGHT, FOOD_WIDTH},
            {1 - FOOD_WIDTH, FOOD_HEIGHT, FOOD_WIDTH},
            {1 - FOOD_WIDTH, FOOD_HEIGHT, 1 - FOOD_WIDTH}
    };
    private static final int[][] RENDER_SLOT_MAPPING = new int[][] {
            { 3, 0, 1, 2 },
            { 1, 2, 3, 0 },
            { 2, 3, 0, 1 },
            { 0, 1, 2, 3 }
    };

    @Override
    public void render(BlockEntity tile, double x, double y, double z, float scale) {
        if(tile.world == null || !(tile instanceof Inventory inv)) return;

        ItemEntity item = new ItemEntity(tile.world);
        item.setPosition(tile.x,tile.y,tile.z);
        BlockState state = tile.world.getBlockState(tile.x, tile.y, tile.z);
        int[] map = switch(state.get(Properties.HORIZONTAL_FACING)) {
            case EAST -> RENDER_SLOT_MAPPING[3];
            case WEST -> RENDER_SLOT_MAPPING[2];
            case SOUTH -> RENDER_SLOT_MAPPING[1];
            default /*NORTH*/ -> RENDER_SLOT_MAPPING[0];
        };
        for(int slot = 0; slot < inv.size(); ++slot) {
            ItemStack stack = inv.getStack(slot);
            if (stack != null) {
                int renderSlot = map[slot];
                double[] position;
                item.stack = stack;
                GL11.glPushMatrix();
                GL11.glDisable(GL11.GL_BLEND);
                if (stack.getItem() instanceof BlockItem block && BlockRenderManager.isSideLit(block.getBlock().getRenderType())) {
                    position = RENDER_POSITION_BLOCK_ITEM[renderSlot % 4];
                    GL11.glTranslated(x + position[0], y + position[1], z + position[2]);
                    GL11.glRotatef(renderSlot * 90, 0, 1, 0);
                    GL11.glTranslated(0.0, 0.075, 0.0);
                } else {
                    position = RENDER_POSITION_ITEM[renderSlot % 4];
                    GL11.glTranslated(x + position[0], y + position[1], z + position[2]);
                    GL11.glRotatef(180, 0, 1, 1);
                    GL11.glRotatef(renderSlot * -90, 0, 0, 1);
                    GL11.glRotatef(270, 0, 0, 1);
                }
                GL11.glScalef(0.625F, 0.625F, 0.625F);
                StaticItemRendererAPI.setStaticItemRender(true);
                EntityRenderDispatcher.INSTANCE.render(item, 0, 0, 0, 0.0F, 0.0F);
                StaticItemRendererAPI.setStaticItemRender(false);
                GL11.glPopMatrix();
            }
        }
    }

}
