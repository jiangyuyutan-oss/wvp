// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Ultimatum_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected boolean demandAnexation;
    protected boolean demandVasalization;
    protected boolean demandMilitaryAccess;
    protected List<Integer> demandProvinces;
    protected List<Integer> demandLiberation;
    protected int numOfUntis;
    
    Ultimatum_GameData() {
        this.demandAnexation = false;
        this.demandVasalization = false;
        this.demandMilitaryAccess = false;
        this.demandProvinces = new ArrayList<Integer>();
        this.demandLiberation = new ArrayList<Integer>();
        this.numOfUntis = 0;
    }
    
    protected boolean isLiberationDemanded(final int nCivID) {
        for (int i = 0; i < this.demandLiberation.size(); ++i) {
            if (this.demandLiberation.get(i) == nCivID) {
                return true;
            }
        }
        return false;
    }
    
    protected void updateLiberationDemand(final int nCivID) {
        for (int i = 0; i < this.demandLiberation.size(); ++i) {
            if (this.demandLiberation.get(i) == nCivID) {
                this.demandLiberation.remove(i);
                return;
            }
        }
        this.demandLiberation.add(nCivID);
    }
    
    protected final boolean canBeSend() {
        return this.demandAnexation || this.demandVasalization || this.demandMilitaryAccess || this.demandProvinces.size() > 0 || this.demandLiberation.size() > 0;
    }
}
