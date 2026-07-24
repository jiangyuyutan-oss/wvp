// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Timelapse_Capitals implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Timelapse_Capital> lCapitals;
    
    protected Timelapse_Capitals(final int iProvinceID, final int iSinceTurnID) {
        (this.lCapitals = new ArrayList<Timelapse_Capital>()).add(new Timelapse_Capital(iProvinceID, iSinceTurnID));
    }
    
    protected void updateCapital(final int iProvinceID, final int iSinceTurnID) {
        try {
            if (this.lCapitals.get(this.lCapitals.size() - 1).iProvinceID != iProvinceID) {
                this.lCapitals.add(new Timelapse_Capital(iProvinceID, iSinceTurnID));
            }
        }
        catch (IndexOutOfBoundsException ex) {
            this.lCapitals.add(new Timelapse_Capital(iProvinceID, iSinceTurnID));
        }
    }
    
    protected int getCapitalID(final int iTurnID) {
        for (int i = 0; i < this.lCapitals.size() - 1; ++i) {
            if (this.lCapitals.get(i).iSinceTurnID <= iTurnID && this.lCapitals.get(i + 1).iSinceTurnID > iTurnID) {
                return this.lCapitals.get(i).iProvinceID;
            }
        }
        return this.lCapitals.get(this.lCapitals.size() - 1).iProvinceID;
    }
}
