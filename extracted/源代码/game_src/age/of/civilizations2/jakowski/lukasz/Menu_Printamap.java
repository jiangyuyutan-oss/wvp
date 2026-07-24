// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_Printamap extends SliderMenu
{
    private int iMapPosX;
    private int iMapPosY;
    private int id;
    
    protected Menu_Printamap() {
        this.iMapPosX = 0;
        this.iMapPosY = 0;
        this.id = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        CFG.map.getMapCoordinates().setNewPosX(this.iMapPosX);
        CFG.map.getMapCoordinates().setNewPosY(this.iMapPosY);
        this.iMapPosX -= CFG.GAME_WIDTH;
        if (-this.iMapPosX >= CFG.map.getMapBG().getWidth()) {
            this.iMapPosX = 0;
            this.iMapPosY -= CFG.GAME_HEIGHT;
            if (-this.iMapPosY >= CFG.map.getMapBG().getHeight()) {
                this.onBackPressed();
                CFG.toast.setInView(CFG.langManager.get("Saved"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
            }
        }
        this.saveScenarioMinimapPreviewTexture(oSB);
        CFG.setRender_3(true);
    }
    
    @Override
    protected void actionElement(final int nMenuElementID) {
    }
    
    @Override
    protected final void onBackPressed() {
        CFG.menuManager.setViewIDWithoutAnimation(CFG.backToMenu);
        CFG.menuManager.setBackAnimation(true);
    }
    
    protected final void saveScenarioMinimapPreviewTexture(final SpriteBatch oSB) {
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex) {}
        Image tempMinimapPrerivew = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - CFG.GAME_HEIGHT, CFG.GAME_WIDTH, CFG.GAME_HEIGHT)));
        try {
            tempMinimapPrerivew.getTexture().getTextureData().prepare();
        }
        catch (GdxRuntimeException ex2) {}
        PixmapIO.writePNG(Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "PRINT/map" + this.id++ + ".png"), tempMinimapPrerivew.getTexture().getTextureData().consumePixmap());
        CFG.setRender_3(true);
        tempMinimapPrerivew.getTexture().dispose();
        tempMinimapPrerivew = null;
    }
}
