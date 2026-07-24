// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MenuElement_Hover_v2_Element_Type_Terrain implements MenuElement_Hover_v2_Element_Type
{
    private int iTerrainID;
    private int offsetLeft;
    private int offsetRight;
    
    protected MenuElement_Hover_v2_Element_Type_Terrain(final int iTerrainID) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iTerrainID = iTerrainID;
        this.offsetLeft = 0;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Terrain(final int iTerrainID, final int offsetLeft) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iTerrainID = iTerrainID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Terrain(final int iTerrainID, final int offsetLeft, final int offsetRight) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iTerrainID = iTerrainID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = offsetRight;
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, nAlpha));
        CFG.terrainTypesManager.getIcon(this.iTerrainID).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() * this.getImageScale() / 2.0f), (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getWidth() * this.getImageScale()), (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() * this.getImageScale()));
        ImageManager.getImage(Images.flag_rect).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - ImageManager.getImage(Images.flag_rect).getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() * this.getImageScale() / 2.0f), (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getWidth() * this.getImageScale()), (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight() * this.getImageScale()));
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    public int getWidth() {
        return this.offsetRight + this.offsetLeft + (int)(CFG.terrainTypesManager.getIcon(this.iTerrainID).getWidth() * this.getImageScale());
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT / (float)CFG.terrainTypesManager.getIcon(this.iTerrainID).getHeight();
    }
}
