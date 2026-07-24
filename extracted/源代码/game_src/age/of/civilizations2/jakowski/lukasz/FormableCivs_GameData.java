// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class FormableCivs_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sFormableCivTag;
    private List<String> sClaimants;
    private List<Integer> lProvinces;
    private int iCapitalProvinceID;
    
    FormableCivs_GameData() {
        this.sFormableCivTag = null;
        this.sClaimants = new ArrayList<String>();
        this.lProvinces = new ArrayList<Integer>();
        this.iCapitalProvinceID = -1;
    }
    
    protected final void addClaimant(final String nTag) {
        if (this.sFormableCivTag != null && this.sFormableCivTag.equals(nTag)) {
            return;
        }
        for (int i = 0; i < this.sClaimants.size(); ++i) {
            if (this.sClaimants.get(i).equals(nTag)) {
                return;
            }
        }
        this.sClaimants.add(nTag);
    }
    
    protected final void removeClaimant(final int i) {
        this.sClaimants.remove(i);
    }
    
    protected final String getClaimant(final int i) {
        return this.sClaimants.get(i);
    }
    
    protected final int getClaimantsSize() {
        return this.sClaimants.size();
    }
    
    protected final void addProvince(final int nProvince) {
        this.lProvinces.add(nProvince);
    }
    
    protected final int getProvinceID(final int i) {
        return this.lProvinces.get(i);
    }
    
    protected final int getProvincesSize() {
        return this.lProvinces.size();
    }
    
    protected final void clearProvinces() {
        this.lProvinces.clear();
    }
    
    protected final void setCapitalProvinceID(final int iCapitalProvinceID) {
        this.iCapitalProvinceID = iCapitalProvinceID;
    }
    
    protected final int getCapitalProvinceID() {
        return this.iCapitalProvinceID;
    }
    
    protected final String getFormableCivTag() {
        return this.sFormableCivTag;
    }
    
    protected final void setFormableCivTag(final String sFormableCivTag) {
        this.sFormableCivTag = sFormableCivTag;
    }
}
