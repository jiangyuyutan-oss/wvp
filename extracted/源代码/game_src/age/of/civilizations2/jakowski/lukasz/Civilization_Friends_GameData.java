// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civilization_Friends_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iCivID;
    protected int iSinceTurnID;
    
    protected Civilization_Friends_GameData(final int iCivID, final int iSinceTurnID) {
        this.iSinceTurnID = 0;
        this.iCivID = iCivID;
        this.iSinceTurnID = iSinceTurnID;
    }
}
