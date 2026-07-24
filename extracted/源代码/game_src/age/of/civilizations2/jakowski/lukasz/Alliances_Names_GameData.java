// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Alliances_Names_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sPackageName;
    private List<Alliances_Names_GameData_Bundle> lBundles;
    
    protected Alliances_Names_GameData() {
        this.lBundles = new ArrayList<Alliances_Names_GameData_Bundle>();
        this.sPackageName = "";
    }
    
    protected final Alliances_Names_GameData_Bundle getBundle(final int i) {
        return this.lBundles.get(i);
    }
    
    protected final void addBundle(final String nWord) {
        this.lBundles.add(new Alliances_Names_GameData_Bundle(nWord));
    }
    
    protected final void removeBundle(final int i) {
        this.lBundles.remove(i);
    }
    
    protected final int getSize() {
        return this.lBundles.size();
    }
    
    protected final String getPackageName() {
        return this.sPackageName;
    }
    
    protected final void setPackageName(final String sPackageName) {
        this.sPackageName = sPackageName;
    }
}
