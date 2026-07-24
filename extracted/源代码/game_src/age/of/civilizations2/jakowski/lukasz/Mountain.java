// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.io.Serializable;

class Mountain implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sName;
    private int iPosX;
    private int iPosY;
    private int iElevation;
    
    protected Mountain(final String sName, final int iElevation, final int nPosX, final int nPosY) {
        this.sName = null;
        this.sName = sName;
        this.iElevation = iElevation;
        this.iPosX = nPosX;
        this.iPosY = nPosY;
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale) {
        this.draw(oSB, nProvinceID, nScale, new Color(1.0f, 1.0f, 1.0f, 0.85f), Images.mount);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final int nImageID) {
        this.draw(oSB, nProvinceID, nScale, new Color(1.0f, 1.0f, 1.0f, 0.85f), nImageID);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final Color nColor) {
        this.draw(oSB, nProvinceID, nScale, nColor, Images.mount);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final Color nColor, final int nImageID) {
        ImageManager.getImage(nImageID).draw(oSB, (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - ImageManager.getImage(nImageID).getWidth() / 2), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale) - ImageManager.getImage(nImageID).getHeight() / 2);
        CFG.drawText(oSB, this.getName(), (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale + ImageManager.getImage(nImageID).getWidth() / 2 + 1.0f), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale - ImageManager.getImage(nImageID).getHeight() / 2 + ImageManager.getImage(nImageID).getHeight() / 2 - CFG.ARMY_HEIGHT / 4 + 1.0f), nColor);
        CFG.drawText(oSB, "" + this.iElevation + "m", (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale + ImageManager.getImage(nImageID).getWidth() / 2 + 1.0f), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale - ImageManager.getImage(nImageID).getHeight() / 2 + ImageManager.getImage(nImageID).getHeight() / 2 + CFG.ARMY_HEIGHT / 4 + 1.0f + CFG.PADDING), CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
    }
    
    protected final void drawImage(final SpriteBatch oSB, final int nProvinceID, final float nScale) {
        ImageManager.getImage(Images.mount).draw(oSB, (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - ImageManager.getImage(Images.mount).getWidth() / 2), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale) - ImageManager.getImage(Images.mount).getHeight() / 2);
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
    }
    
    protected final int getPosX() {
        return this.iPosX;
    }
    
    protected final void setPosX(final int iPosX) {
        this.iPosX = iPosX;
    }
    
    protected final int getPosY() {
        return this.iPosY;
    }
    
    protected final void setPosY(final int iPosY) {
        this.iPosY = iPosY;
    }
    
    protected final int getElevation() {
        return this.iElevation;
    }
    
    protected final void setElevation(final int iElevation) {
        this.iElevation = iElevation;
    }
}
