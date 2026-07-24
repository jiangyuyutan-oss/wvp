// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Scenario_GameData_Diplomacy_AlliancesData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sName;
    private Color_GameData oColor;
    private List<Integer> lCivs;
    
    protected Scenario_GameData_Diplomacy_AlliancesData(final String sName, final Color_GameData oColor) {
        this.setName(sName);
        this.setColor(oColor);
        this.lCivs = new ArrayList<Integer>();
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
    }
    
    protected final Color_GameData getColor() {
        return this.oColor;
    }
    
    protected final void setColor(final Color_GameData oColor) {
        this.oColor = oColor;
    }
    
    protected final List<Integer> getCivs() {
        return this.lCivs;
    }
    
    protected final void addCiv(final int nCivID) {
        this.lCivs.add(nCivID);
    }
}
