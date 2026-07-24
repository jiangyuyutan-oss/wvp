// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Save_GameData_4 implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Save_Provinces_GameData> lProvincesData;
    
    public Save_GameData_4() {
        this.lProvincesData = new ArrayList<Save_Provinces_GameData>();
    }
    
    protected final void buildData() {
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            this.lProvincesData.add(CFG.game.getProvince(i).saveProvinceData);
        }
    }
}
