// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.io.Serializable;

class Province_Border_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private int withProvinceID;
    private List<Short> lPointsX;
    private List<Short> lPointsY;
    
    protected Province_Border_GameData(final int withProvinceID, final List<Short> nPointsX, final List<Short> nPointsY) {
        this.withProvinceID = withProvinceID;
        this.lPointsX = nPointsX;
        this.lPointsY = nPointsY;
    }
    
    protected final int getWithProvinceID() {
        return this.withProvinceID;
    }
    
    protected final List<Short> getPointsX() {
        return this.lPointsX;
    }
    
    protected final List<Short> getPointsY() {
        return this.lPointsY;
    }
}
