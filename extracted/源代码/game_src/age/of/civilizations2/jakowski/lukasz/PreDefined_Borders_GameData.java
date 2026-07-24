// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class PreDefined_Borders_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<PreDefined_Borders_Data_GameData> lData;
    
    protected PreDefined_Borders_GameData() {
        this.lData = new ArrayList<PreDefined_Borders_Data_GameData>();
    }
    
    protected final int getDataSize() {
        return this.lData.size();
    }
    
    protected final PreDefined_Borders_Data_GameData getData(final int i) {
        return this.lData.get(i);
    }
    
    protected final void removeData(final int i) {
        this.lData.remove(i);
    }
    
    protected final void addData(final PreDefined_Borders_Data_GameData nData) {
        this.lData.add(nData);
    }
}
