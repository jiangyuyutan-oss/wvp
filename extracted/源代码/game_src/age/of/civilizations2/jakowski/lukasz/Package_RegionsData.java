// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Package_RegionsData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sPackageName;
    private List<String> lRegionsTags;
    
    protected Package_RegionsData() {
        this.lRegionsTags = new ArrayList<String>();
        this.sPackageName = "";
        this.lRegionsTags = new ArrayList<String>();
    }
    
    protected final String getPackageName() {
        return this.sPackageName;
    }
    
    protected final void setPackageName(final String sPackageName) {
        this.sPackageName = sPackageName;
    }
    
    protected final String getRegionTag(final int i) {
        return this.lRegionsTags.get(i);
    }
    
    protected final int getRegionsTagsSize() {
        return this.lRegionsTags.size();
    }
    
    protected final void addRegionTag(final String sTag) {
        this.lRegionsTags.add(sTag);
    }
    
    protected final void removeRegionTag(final int i) {
        this.lRegionsTags.remove(i);
    }
}
