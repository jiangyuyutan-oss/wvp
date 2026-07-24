// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MenuElement_Hover_v2_Element_Type_Leader implements MenuElement_Hover_v2_Element_Type
{
    protected MenuElement_Hover_v2_Element_Type_Leader() {
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        try {
            if (CFG.activeCivLeader != null) {
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, nAlpha));
                CFG.activeCivLeader.draw(oSB, nPosX, nPosY + CFG.PADDING);
                oSB.setColor(Color.WHITE);
            }
        }
        catch (NullPointerException ex) {}
        catch (GdxRuntimeException ex2) {}
    }
    
    @Override
    public int getWidth() {
        try {
            return (CFG.activeCivLeader != null) ? CFG.activeCivLeader.getWidth() : 0;
        }
        catch (NullPointerException ex) {}
        catch (GdxRuntimeException ex2) {}
        return 0;
    }
}
