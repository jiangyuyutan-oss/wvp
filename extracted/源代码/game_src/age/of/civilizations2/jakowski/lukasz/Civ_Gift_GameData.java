// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civ_Gift_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iFromCivID;
    protected int iTurnID;
    
    protected Civ_Gift_GameData(final int iFromCivID, final int iTurnID) {
        this.iFromCivID = iFromCivID;
        this.iTurnID = iTurnID;
    }
}
