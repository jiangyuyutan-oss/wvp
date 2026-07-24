// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class MenuElement_Hover_v2_Element_Type_Text implements MenuElement_Hover_v2_Element_Type
{
    private String sText;
    private int iTextWidth;
    private Color oColor;
    
    protected MenuElement_Hover_v2_Element_Type_Text(final String sText) {
        this.init(sText, new Color(0.9843137f, 0.9843137f, 0.9843137f, 1.0f));
    }
    
    protected MenuElement_Hover_v2_Element_Type_Text(final String sText, final Color nColor) {
        this.init(sText, nColor);
    }
    
    private final void init(final String sText, final Color oColor) {
        this.sText = sText;
        this.oColor = oColor;
        CFG.glyphLayout.setText(CFG.fontMain, sText);
        this.iTextWidth = (int)(CFG.glyphLayout.width * 0.75f);
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        CFG.drawText(oSB, this.sText, nPosX, nPosY + CFG.PADDING + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.75f) / 2.0f), new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
    }
    
    @Override
    public int getWidth() {
        return this.iTextWidth;
    }
}
