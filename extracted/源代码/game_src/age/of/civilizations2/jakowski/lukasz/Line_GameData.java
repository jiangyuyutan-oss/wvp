// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Line_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sImageName;
    private boolean reapeatImage;
    private boolean flipX;
    private boolean movable;
    
    protected Line_GameData() {
        this.reapeatImage = true;
        this.flipX = false;
        this.movable = true;
    }
    
    protected final String getImageName() {
        return this.sImageName;
    }
    
    protected final void setImageName(final String sImageName) {
        this.sImageName = sImageName;
    }
    
    protected final boolean getRapeatImage() {
        return this.reapeatImage;
    }
    
    protected final void setReapeatImage(final boolean reapeatImage) {
        this.reapeatImage = reapeatImage;
    }
    
    protected final boolean getFlipX() {
        return this.flipX;
    }
    
    protected final void setFlipX(final boolean flipX) {
        this.flipX = flipX;
    }
    
    protected final boolean getMovable() {
        return this.movable;
    }
    
    protected final void setMovable(final boolean movable) {
        this.movable = movable;
    }
}
