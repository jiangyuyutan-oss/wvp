// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MenuElement_Hover_v2_Element_Type_Flag implements MenuElement_Hover_v2_Element_Type
{
    private int iCivID;
    private int offsetLeft;
    private int offsetRight;
    
    protected MenuElement_Hover_v2_Element_Type_Flag(final int iCivID) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iCivID = iCivID;
        this.offsetLeft = 0;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Flag(final int iCivID, final int offsetLeft) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iCivID = iCivID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Flag(final int iCivID, final int offsetLeft, final int offsetRight) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iCivID = iCivID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = offsetRight;
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, nAlpha));
        try {
            if (this.iCivID >= 0) {
                CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - CFG.game.getCiv(this.iCivID).getFlag().getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f), (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
            }
            else {
                ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f), (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
            }
        }
        catch (IndexOutOfBoundsException e) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f), (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
        }
        ImageManager.getImage(Images.flag_rect).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - ImageManager.getImage(Images.flag_rect).getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f), (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
    }
    
    @Override
    public int getWidth() {
        return this.offsetRight + this.offsetLeft + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale());
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT / (float)CFG.CIV_FLAG_HEIGHT;
    }
}
