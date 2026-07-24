// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Save_GameData_8 implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<PeaceTreaty_GameData_MessageData> lPeaceTreaties;
    
    public Save_GameData_8() {
        this.lPeaceTreaties = new ArrayList<PeaceTreaty_GameData_MessageData>();
    }
    
    protected final void buildData() {
        for (int i = 0; i < CFG.game.lPeaceTreaties.size(); ++i) {
            this.lPeaceTreaties.add(CFG.game.lPeaceTreaties.get(i));
        }
    }
}
