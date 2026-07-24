// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Timelapse_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Timelapse_Capitals> lCivsCapitals;
    
    Timelapse_GameData() {
        this.lCivsCapitals = new ArrayList<Timelapse_Capitals>();
    }
}
