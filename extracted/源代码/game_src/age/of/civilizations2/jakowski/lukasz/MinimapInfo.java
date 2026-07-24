// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MinimapInfo extends MenuElement
{
    private float scale;
    
    protected MinimapInfo(final int nPosX, final int nPosY, final int nWidth) {
        this.typeOfElement = TypeOfElement.MINIMAPINFO;
        this.setPosX(nPosX);
        this.setPosY(nPosY);
        this.scale = nWidth / (float)CFG.map.getMapBG().getWidth();
        this.setWidth(nWidth);
        this.setHeight((int)(CFG.map.getMapBG().getHeight() * this.scale));
    }
    
    @Override
    protected final void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        oSB.end();
        AoCGame.viewport.setWorldSize(CFG.GAME_WIDTH * (CFG.map.getMapBG().getWidth() / (float)this.getWidth()), CFG.GAME_HEIGHT * (CFG.map.getMapBG().getHeight() / (float)this.getHeight()));
        AoCGame.viewport.apply();
        AoCGame.camera.setToOrtho(true, CFG.GAME_WIDTH * (CFG.map.getMapBG().getWidth() / (float)this.getWidth()), -(CFG.GAME_HEIGHT * (CFG.map.getMapBG().getHeight() / (float)this.getHeight())));
        oSB.setProjectionMatrix(AoCGame.camera.combined);
        oSB.begin();
        CFG.map.getMapBG().drawMap(oSB, (int)((this.getPosX() + iTranslateX) * (CFG.map.getMapBG().getWidth() / (float)this.getWidth())), (int)((this.getPosY() + iTranslateY) * (CFG.map.getMapBG().getHeight() / (float)this.getHeight())));
        CFG.game.drawProvinces(oSB, (int)((this.getPosX() + iTranslateX) * (CFG.map.getMapBG().getWidth() / (float)this.getWidth())), (int)((this.getPosY() + iTranslateY) * (CFG.map.getMapBG().getHeight() / (float)this.getHeight())), 1.0f, 255);
        oSB.end();
        AoCGame.camera.setToOrtho(false, (float)CFG.GAME_WIDTH, (float)(-CFG.GAME_HEIGHT));
        AoCGame.viewport.setWorldSize((float)CFG.GAME_WIDTH, (float)CFG.GAME_HEIGHT);
        AoCGame.viewport.apply();
        oSB.setProjectionMatrix(AoCGame.camera.combined);
        oSB.begin();
    }
}
