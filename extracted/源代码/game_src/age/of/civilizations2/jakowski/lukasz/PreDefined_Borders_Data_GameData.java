// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class PreDefined_Borders_Data_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<Integer> lProvinces;
    private int iCapitalProvinceID;
    
    protected PreDefined_Borders_Data_GameData() {
        this.lProvinces = new ArrayList<Integer>();
        this.iCapitalProvinceID = -1;
    }
    
    protected final void setCapitalProvinceID(final int nProvinceID) {
        this.iCapitalProvinceID = nProvinceID;
    }
    
    protected final int getCapitalProvinceID() {
        return this.iCapitalProvinceID;
    }
    
    protected final int getProvincesSize() {
        return this.lProvinces.size();
    }
    
    protected final int getProvinceID(final int i) {
        return this.lProvinces.get(i);
    }
    
    protected final boolean hasProvinceID(final int nProvinceID) {
        for (int i = 0; i < this.lProvinces.size(); ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                return true;
            }
        }
        return false;
    }
    
    protected final void addProvinceID(final int nProvinceID) {
        for (int i = 0; i < this.lProvinces.size(); ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                return;
            }
        }
        this.lProvinces.add(nProvinceID);
    }
    
    protected final void removeProvinceID(final int nProvinceID) {
        for (int i = 0; i < this.lProvinces.size(); ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                this.lProvinces.remove(i);
                return;
            }
        }
    }
}
