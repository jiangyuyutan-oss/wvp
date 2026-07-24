// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Save_GameData_6 implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Alliance> lAlliances;
    
    public Save_GameData_6() {
        this.lAlliances = new ArrayList<Alliance>();
    }
    
    protected final void buildData() {
        for (int i = 0; i < CFG.game.getAlliancesSize(); ++i) {
            this.lAlliances.add(CFG.game.getAlliance(i));
        }
    }
}
