// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Timelapse_TurnChanges_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<List<Timelapse_TurnChanges>> lTurnChanges;
    
    Timelapse_TurnChanges_GameData() {
        this.lTurnChanges = new ArrayList<List<Timelapse_TurnChanges>>();
    }
}
