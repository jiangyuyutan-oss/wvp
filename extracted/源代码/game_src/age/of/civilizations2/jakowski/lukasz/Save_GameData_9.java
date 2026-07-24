// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Save_GameData_9 implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Plague_GameData> lPlagues_INGAME;
    
    public Save_GameData_9() {
        this.lPlagues_INGAME = new ArrayList<Plague_GameData>();
    }
    
    protected final void buildData() {
        for (int i = 0; i < CFG.plagueManager.lPlagues_INGAME.size(); ++i) {
            this.lPlagues_INGAME.add(CFG.plagueManager.lPlagues_INGAME.get(i));
        }
    }
}
