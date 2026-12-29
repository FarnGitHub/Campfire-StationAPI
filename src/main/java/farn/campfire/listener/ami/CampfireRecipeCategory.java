package farn.campfire.listener.ami;

import farn.campfire.CampFire;
import net.glasslauncher.mods.alwaysmoreitems.api.gui.*;
import net.glasslauncher.mods.alwaysmoreitems.api.recipe.RecipeCategory;
import net.glasslauncher.mods.alwaysmoreitems.api.recipe.RecipeWrapper;
import net.glasslauncher.mods.alwaysmoreitems.gui.DrawableHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.resource.language.TranslationStorage;
import net.modificationstation.stationapi.api.client.StationRenderAPI;
import net.modificationstation.stationapi.api.client.texture.Sprite;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import org.jspecify.annotations.NonNull;

public class CampfireRecipeCategory implements RecipeCategory {
    protected static final int inputSlot = 0;
    protected static final int outputSlot = 1;
    protected final AnimatedDrawable campfire;
    protected final AnimatedDrawable arrow;
    private final AMIDrawable background;

    public CampfireRecipeCategory() {
        this.background = DrawableHelper.createDrawable("/assets/campfire/gui/campfire.png", 37, 25, 100, 40);

        this.campfire = new AnimatedDrawable() {
            public void draw(int x, int y) {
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
                this.draw(0, 0);
            }

            @Override
            public void draw(@NonNull Minecraft minecraft, int xOffset, int yOffset) {
                this.draw(xOffset, yOffset);
            }
        };

        StaticDrawable arrowDrawable = DrawableHelper.createDrawable("/gui/furnace.png", 176, 14, 24, 17);
        this.arrow = DrawableHelper.createAnimatedDrawable(arrowDrawable, 200, AnimatedDrawable.StartDirection.LEFT, false);
    }

    @Override
    public @NonNull String getUid() {
        return CampfireAMI.CATEGORY;
    }

    @Override
    public @NonNull String getTitle() {
        return TranslationStorage.getInstance().get("campfire.ami.title");
    }

    @Override
    public @NonNull AMIDrawable getBackground() {
        return this.background;
    }

    @Override
    public void drawExtras(Minecraft minecraft) {

    }

    @Override
    public void drawAnimations(Minecraft minecraft) {
        campfire.draw(minecraft, 46, 26);
        arrow.draw(minecraft, 42, 9);
    }

    @Override
    public void setRecipe(@NonNull RecipeLayout recipeLayout, @NonNull RecipeWrapper recipeWrapper) {
        GuiItemStackGroup stackUI = recipeLayout.getItemStacks();
        stackUI.init(inputSlot, true, 0, 0);
        stackUI.init(outputSlot, false, 78, 9);

        stackUI.setFromRecipe(inputSlot, recipeWrapper.getInputs());
        stackUI.setFromRecipe(outputSlot, recipeWrapper.getOutputs());
    }
}
