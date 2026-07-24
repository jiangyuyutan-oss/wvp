// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MenuElement_Hover_v2_Element_Type_Ideology implements MenuElement_Hover_v2_Element_Type
{
    private int iIdeologyID;
    private int offsetLeft;
    private int offsetRight;
    
    protected MenuElement_Hover_v2_Element_Type_Ideology(final int iIdeologyID) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iIdeologyID = iIdeologyID;
        this.offsetLeft = 0;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Ideology(final int iIdeologyID, final int offsetLeft) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iIdeologyID = iIdeologyID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Ideology(final int iIdeologyID, final int offsetLeft, final int offsetRight) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.iIdeologyID = iIdeologyID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = offsetRight;
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, nAlpha));
        CFG.ideologiesManager.getIdeology(this.iIdeologyID).getCrownImageScaled().draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - CFG.ideologiesManager.getIdeology(this.iIdeologyID).getCrownImageScaled().getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.ideologiesManager.getIdeology(this.iIdeologyID).getCrownImageScaled().getHeight() * this.getImageScale() / 2.0f), (int)(CFG.ideologiesManager.getIdeology(this.iIdeologyID).getCrownImageScaled().getWidth() * this.getImageScale()), (int)(CFG.ideologiesManager.getIdeology(this.iIdeologyID).getCrownImageScaled().getHeight() * this.getImageScale()));
    }
    
    @Override
    public int getWidth() {
        return this.offsetRight + this.offsetLeft + (int)(CFG.ideologiesManager.getIdeology(this.iIdeologyID).getCrownImageScaled().getWidth() * this.getImageScale());
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT / (float)CFG.ideologiesManager.getIdeology(this.iIdeologyID).getCrownImageScaled().getHeight();
    }
}
