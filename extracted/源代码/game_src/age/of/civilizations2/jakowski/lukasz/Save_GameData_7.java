// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Save_GameData_7 implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<War_GameData> lWars;
    
    public Save_GameData_7() {
        this.lWars = new ArrayList<War_GameData>();
    }
    
    protected final void buildData() {
        for (int i = 0; i < CFG.game.getWarsSize(); ++i) {
            this.lWars.add(CFG.game.getWar(i));
        }
    }
}
