// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class TradeRequest_List implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iGold;
    protected List<Integer> lProvinces;
    protected int iDeclarWarOnCivID;
    protected int iFormCoalitionAgainst;
    protected boolean defensivePact;
    protected boolean nonAggressionPact;
    protected boolean proclaimIndependence;
    protected boolean militaryAccess;
    
    TradeRequest_List() {
        this.iGold = 0;
        this.lProvinces = new ArrayList<Integer>();
        this.iDeclarWarOnCivID = -1;
        this.iFormCoalitionAgainst = -1;
        this.defensivePact = false;
        this.nonAggressionPact = false;
        this.proclaimIndependence = false;
        this.militaryAccess = false;
    }
}
