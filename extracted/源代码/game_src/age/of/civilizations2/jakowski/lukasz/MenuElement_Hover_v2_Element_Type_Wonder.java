// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MenuElement_Hover_v2_Element_Type_Wonder implements MenuElement_Hover_v2_Element_Type
{
    private int iProvinceID;
    private int iWonderID;
    private int offsetLeft;
    private int offsetRight;
    
    protected MenuElement_Hover_v2_Element_Type_Wonder(final int nProvinceID) {
        this.iProvinceID = nProvinceID;
        this.offsetLeft = 0;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Wonder(final int nProvinceID, final int offsetLeft) {
        this.iProvinceID = nProvinceID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Wonder(final int nProvinceID, final int iWonderID, final int offsetLeft, final int offsetRight) {
        this.iProvinceID = nProvinceID;
        this.iWonderID = iWonderID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = offsetRight;
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        try {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, nAlpha));
            CFG.game.getProvince(this.iProvinceID).getWonder(this.iWonderID).nImage.draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - CFG.game.getProvince(this.iProvinceID).getWonder(this.iWonderID).nImage.getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.game.getProvince(this.iProvinceID).getWonder(this.iWonderID).nImage.getHeight() * this.getImageScale() / 2.0f), (int)(CFG.game.getProvince(this.iProvinceID).getWonder(this.iWonderID).nImage.getWidth() * this.getImageScale()), (int)(CFG.game.getProvince(this.iProvinceID).getWonder(this.iWonderID).nImage.getHeight() * this.getImageScale()));
        }
        catch (IndexOutOfBoundsException ex) {}
        catch (NullPointerException ex2) {}
    }
    
    @Override
    public int getWidth() {
        try {
            return this.offsetLeft + this.offsetRight + (int)(CFG.game.getProvince(this.iProvinceID).getWonder(this.iWonderID).nImage.getWidth() * this.getImageScale());
        }
        catch (IndexOutOfBoundsException ex) {
            return this.offsetLeft + this.offsetRight;
        }
        catch (NullPointerException ex2) {
            return this.offsetLeft + this.offsetRight;
        }
    }
    
    private final float getImageScale() {
        try {
            return CFG.TEXT_HEIGHT * 0.75f / CFG.game.getProvince(this.iProvinceID).getWonder(this.iWonderID).nImage.getHeight();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.TEXT_HEIGHT * 0.75f;
        }
        catch (NullPointerException ex2) {
            return CFG.TEXT_HEIGHT * 0.75f;
        }
    }
}
