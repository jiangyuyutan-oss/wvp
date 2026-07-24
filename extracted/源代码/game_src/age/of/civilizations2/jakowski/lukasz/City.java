// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.io.Serializable;

class City implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sCityName;
    protected int iWidth;
    private int iPosX;
    private int iPosY;
    private int iCityLevel;
    
    protected City(final String sName, final int nPosX, final int nPosY, final int iCityLevel) {
        this.sCityName = null;
        this.iWidth = 0;
        this.iCityLevel = 0;
        this.sCityName = sName;
        this.updateCityNameWidth();
        this.iPosX = nPosX;
        this.iPosY = nPosY;
        this.iCityLevel = iCityLevel;
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale) {
        this.draw(oSB, nProvinceID, nScale, CFG.COLOR_CITY_NAME, this.getCityLevel());
    }
    
    protected final void drawInLine(final SpriteBatch oSB, final int nProvinceID, final float nScale) {
        this.drawInLine(oSB, nProvinceID, nScale, CFG.COLOR_CITY_NAME, this.getCityLevel());
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final int nImageID) {
        this.draw(oSB, nProvinceID, nScale, CFG.COLOR_CITY_NAME, nImageID);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final Color nColor) {
        this.draw(oSB, nProvinceID, nScale, nColor, this.getCityLevel());
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final Color nColor, final int nImageID) {
        CFG.drawText(oSB, this.getCityName(), (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - this.iWidth / 2.0f), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale) - ImageManager.getImage(nImageID).getHeight() / 2 + ImageManager.getImage(nImageID).getHeight() + 2, nColor);
        ImageManager.getImage(nImageID).draw(oSB, (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - ImageManager.getImage(nImageID).getWidth() / 2), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale) - ImageManager.getImage(nImageID).getHeight() / 2);
    }
    
    protected final void drawInLine(final SpriteBatch oSB, final int nProvinceID, final float nScale, final Color nColor, final int nImageID) {
        ImageManager.getImage(nImageID).draw(oSB, (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - ImageManager.getImage(nImageID).getWidth() / 2), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale) - ImageManager.getImage(nImageID).getHeight() / 2);
        CFG.drawText(oSB, this.getCityName(), (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale + ImageManager.getImage(nImageID).getWidth() / 2 + 1.0f), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale - ImageManager.getImage(nImageID).getHeight() / 2 + ImageManager.getImage(nImageID).getHeight() / 2 - CFG.ARMY_HEIGHT / 4 + 1.0f), nColor);
    }
    
    protected final void drawCityImage_Level(final SpriteBatch oSB, final int nProvinceID, final float nScale) {
        ImageManager.getImage(this.getCityLevel()).draw(oSB, (int)((this.getPosX() * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - ImageManager.getImage(this.getCityLevel()).getWidth() / 2), (int)((this.getPosY() * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale) - ImageManager.getImage(this.getCityLevel()).getHeight() / 2);
    }
    
    protected final void updateCityNameWidth() {
        CFG.glyphLayout.setText(CFG.fontMain, this.sCityName);
        this.iWidth = (int)(CFG.glyphLayout.width * CFG.settingsManager.CITIES_FONT_SCALE);
    }
    
    protected final String getCityName() {
        return this.sCityName;
    }
    
    protected final void setCityName(final String sCityName) {
        this.sCityName = sCityName;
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
    
    protected final int getCityLevel() {
        return this.iCityLevel;
    }
    
    protected final void setCityLevel(final int iCityLevel) {
        this.iCityLevel = iCityLevel;
    }
}
