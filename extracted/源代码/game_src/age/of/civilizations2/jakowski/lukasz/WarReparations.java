// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class WarReparations implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iFromCivID;
    protected int iTurnsLeft;
    
    protected WarReparations(final int iFromCivID, final int iTurnsLeft) {
        this.iFromCivID = 0;
        this.iTurnsLeft = 0;
        this.iFromCivID = iFromCivID;
        this.iTurnsLeft = iTurnsLeft;
    }
}
