package farn.campfire.listener.ami;

import farn.campfire.CampFire;
import net.glasslauncher.mods.alwaysmoreitems.api.gui.AnimatedDrawable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.Tessellator;
import net.modificationstation.stationapi.api.client.StationRenderAPI;
import net.modificationstation.stationapi.api.client.texture.Sprite;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import org.jspecify.annotations.NonNull;

public class CampfireAnimatedIcon implements AnimatedDrawable {

    public void drawAnimated(int x, int y) {
        StationRenderAPI.getBakedModelManager().getAtlas(Atlases.GAME_ATLAS_TEXTURE).bindTexture();
        Sprite sprite = CampFire.CAMPFIRE_ICON;
        double minU = sprite.getMinU();
        double minV = sprite.getMinV();
        double maxU = sprite.getMaxU();
        double maxV = sprite.getMaxV();
        Tessellator tess = Tessellator.INSTANCE;
        tess.startQuads();
        tess.vertex(x, y + 16, 0.0, minU, maxV); // bl
        tess.vertex(x + 16, y + 16, 0.0, maxU, maxV); // br
        tess.vertex(x + 16, y, 0.0, maxU, minV); // tr
        tess.vertex(x, y, 0.0, minU, minV); // tl
        tess.draw();

    }

    @Override
    public int getWidth() {
        return 16;
    }

    @Override
    public int getHeight() {
        return 16;
    }

    @Override
    public void draw(@NonNull Minecraft minecraft) {
        this.drawAnimated(0, 0);
    }

    @Override
    public void draw(@NonNull Minecraft minecraft, int xOffset, int yOffset) {
        this.drawAnimated(xOffset, yOffset);
    }
}
