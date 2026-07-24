// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class PeaceTreaty_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iWarID;
    protected String WAR_TAG;
    protected int TRUCE_LENGTH;
    protected List<PeaceTreaty_Civs> lCivsData_Defenders;
    protected List<PeaceTreaty_Civs> lCivsData_Aggressors;
    protected List<PeaceTreaty_Demands> lCivsDemands_Defenders;
    protected List<PeaceTreaty_Demands> lCivsDemands_Aggressors;
    
    PeaceTreaty_GameData() {
        this.TRUCE_LENGTH = 45;
        this.lCivsData_Defenders = new ArrayList<PeaceTreaty_Civs>();
        this.lCivsData_Aggressors = new ArrayList<PeaceTreaty_Civs>();
        this.lCivsDemands_Defenders = new ArrayList<PeaceTreaty_Demands>();
        this.lCivsDemands_Aggressors = new ArrayList<PeaceTreaty_Demands>();
    }
}
