// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class MenuElement_Hover_v2_Element2
{
    private List<MenuElement_Hover_v2_Element_Type> lElements;
    
    protected MenuElement_Hover_v2_Element2(final List<MenuElement_Hover_v2_Element_Type> nElements) {
        this.lElements = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        for (int i = 0; i < nElements.size(); ++i) {
            this.lElements.add(nElements.get(i));
        }
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        int i = 0;
        int tX = 0;
        while (i < this.lElements.size()) {
            this.lElements.get(i).draw(oSB, nPosX + tX, nPosY, nAlpha);
            tX += this.lElements.get(i).getWidth();
            ++i;
        }
    }
    
    protected final int getWidth() {
        int out = 0;
        for (int i = 0; i < this.lElements.size(); ++i) {
            out += this.lElements.get(i).getWidth();
        }
        return out;
    }
}
