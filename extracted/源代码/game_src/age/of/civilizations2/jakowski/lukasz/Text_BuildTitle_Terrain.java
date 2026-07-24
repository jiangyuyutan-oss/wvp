// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text_BuildTitle_Terrain extends Text_BuildTitle
{
    private int iTerrainID;
    
    protected Text_BuildTitle_Terrain(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iTerrainID) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
        this.iTerrainID = iTerrainID;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        CFG.terrainTypesManager.getIcon(this.iTerrainID).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getWidth() * this.getImageScale()) + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() - (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() * this.getImageScale()) / 2 + iTranslateY, (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getWidth() * this.getImageScale()), (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() * this.getImageScale()));
    }
    
    protected float getImageScale() {
        return CFG.TEXT_HEIGHT * 1.0f / CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight();
    }
}
