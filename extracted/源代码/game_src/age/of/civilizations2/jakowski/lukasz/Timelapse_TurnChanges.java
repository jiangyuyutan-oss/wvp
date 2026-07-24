// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Timelapse_TurnChanges implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iProvinceID;
    protected int iToCivID;
    protected boolean isOccupied;
    
    protected Timelapse_TurnChanges(final int iProvinceID, final int iToCivID, final boolean isOccupied) {
        this.isOccupied = false;
        this.iProvinceID = iProvinceID;
        this.iToCivID = iToCivID;
        this.isOccupied = isOccupied;
    }
}
