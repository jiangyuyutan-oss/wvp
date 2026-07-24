// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class PlagueProvince_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iPlagueID_InGame;
    protected int iSinceTurnID;
    protected int iDeaths;
    protected float iDurationTurnsLeft;
    
    protected PlagueProvince_GameData(final int iPlagueID_InGame, final int iSinceTurnID, final float iDurationTurnsLeft, final int iDeaths) {
        this.iPlagueID_InGame = 0;
        this.iSinceTurnID = 0;
        this.iDeaths = 0;
        this.iDurationTurnsLeft = 0.0f;
        this.iPlagueID_InGame = iPlagueID_InGame;
        this.iSinceTurnID = iSinceTurnID;
        this.iDurationTurnsLeft = iDurationTurnsLeft;
        this.iDeaths = iDeaths;
    }
}
