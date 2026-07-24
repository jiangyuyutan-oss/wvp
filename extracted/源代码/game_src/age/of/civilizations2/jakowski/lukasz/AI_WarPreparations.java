// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class AI_WarPreparations implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iLeaderCivID;
    protected int onCivID;
    protected int iNumOfTurnsLeft;
    protected boolean declareWar;
    
    protected AI_WarPreparations(final int iLeaderCivID, final int onCivID, final boolean declareWar, final int numOfTurns) {
        this.iLeaderCivID = 0;
        this.iNumOfTurnsLeft = 0;
        this.declareWar = true;
        this.onCivID = onCivID;
        this.declareWar = declareWar;
        this.iLeaderCivID = iLeaderCivID;
        this.iNumOfTurnsLeft = numOfTurns;
    }
}
