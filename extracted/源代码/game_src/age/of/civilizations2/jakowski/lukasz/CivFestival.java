// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class CivFestival implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iProvinceID;
    protected int iTurnsLeft;
    
    protected CivFestival(final int iProvinceID, final int iTurnsLeft) {
        this.iProvinceID = iProvinceID;
        this.iTurnsLeft = iTurnsLeft;
    }
}
