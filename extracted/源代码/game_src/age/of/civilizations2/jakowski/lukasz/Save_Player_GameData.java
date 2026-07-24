// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.io.Serializable;

class Save_Player_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iCivID;
    protected List<Boolean> metProvince;
    protected List<Boolean> metCivilization;
    protected boolean lostNextTurn;
    
    Save_Player_GameData() {
        this.iCivID = -1;
        this.lostNextTurn = false;
    }
}
