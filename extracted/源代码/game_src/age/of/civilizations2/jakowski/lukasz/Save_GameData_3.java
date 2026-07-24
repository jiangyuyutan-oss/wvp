// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Save_GameData_3 implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Save_CivDiplo_GameData> lCivsDiploData;
    
    public Save_GameData_3() {
        this.lCivsDiploData = new ArrayList<Save_CivDiplo_GameData>();
    }
    
    protected final void buildData() {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            this.lCivsDiploData.add(new Save_CivDiplo_GameData(i));
        }
    }
}
