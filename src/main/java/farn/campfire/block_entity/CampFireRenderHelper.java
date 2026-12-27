package farn.campfire.block_entity;

public class CampFireRenderHelper {

    private static final double[][] RENDER_POSITION_ITEM = new double[][] {
            {0.875, 0.45, 0.1875},
            {0.8125, 0.45, 0.875},
            {0.1125, 0.45, 0.8125},
            {0.1875, 0.45, 0.1125}
    };
    private static final double[][] RENDER_POSITION_BLOCK_ITEM = new double[][] {
            {0.825, 0.45, 0.1875},
            {0.825, 0.45, 0.825},
            {0.1875, 0.45, 0.825},
            {0.1875, 0.45, 0.1875}
    };
    public static final int[] MAPPING = new int[]{3, 0, 1, 2};

    public static double[] getItemPos(int renderslot) {
        return RENDER_POSITION_ITEM[Math.abs(renderslot) % 4];
    }

    public static double[] getBlockPos(int renderslot) {
        return RENDER_POSITION_BLOCK_ITEM[Math.abs(renderslot) % 4];
    }
}
