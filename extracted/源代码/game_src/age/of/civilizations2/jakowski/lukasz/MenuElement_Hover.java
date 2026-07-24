// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

interface MenuElement_Hover
{
    void draw(final SpriteBatch p0, final int p1, final int p2);
    
    void drawAlwaysBelow(final SpriteBatch p0, final int p1, final int p2);
    
    void drawAlwaysOver(final SpriteBatch p0, final int p1, final int p2);
    
    void drawAlwaysOver_Mobile(final SpriteBatch p0, final int p1, final int p2);
    
    void drawProvinceInfo(final SpriteBatch p0, final int p1, final int p2);
    
    void draw_Hover(final SpriteBatch p0, final int p1, final int p2);
    
    void draw_HoverWithoutAnimation(final SpriteBatch p0, final int p1, final int p2);
}
