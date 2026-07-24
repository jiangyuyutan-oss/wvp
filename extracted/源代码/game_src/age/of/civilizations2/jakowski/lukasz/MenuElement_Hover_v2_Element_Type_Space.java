// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MenuElement_Hover_v2_Element_Type_Space implements MenuElement_Hover_v2_Element_Type
{
    private static final String sText = "-----";
    private int iTextWidth;
    
    protected MenuElement_Hover_v2_Element_Type_Space() {
        CFG.glyphLayout.setText(CFG.fontMain, "-----");
        this.iTextWidth = (int)(CFG.glyphLayout.width * 0.75f);
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        CFG.drawText(oSB, "-----", nPosX, nPosY + CFG.PADDING + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.75f) / 2.0f), new Color(0.85f, 0.85f, 0.85f, nAlpha));
    }
    
    @Override
    public int getWidth() {
        return this.iTextWidth;
    }
}
