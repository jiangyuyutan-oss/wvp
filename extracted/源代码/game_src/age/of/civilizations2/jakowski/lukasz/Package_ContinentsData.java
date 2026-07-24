// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Package_ContinentsData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sPackageName;
    private List<String> lContinentsTags;
    
    protected Package_ContinentsData() {
        this.lContinentsTags = new ArrayList<String>();
        this.sPackageName = "";
        this.lContinentsTags = new ArrayList<String>();
    }
    
    protected final String getPackageName() {
        return this.sPackageName;
    }
    
    protected final void setPackageName(final String sPackageName) {
        this.sPackageName = sPackageName;
    }
    
    protected final String getContinentTag(final int i) {
        return this.lContinentsTags.get(i);
    }
    
    protected final int getContinentsTagsSize() {
        return this.lContinentsTags.size();
    }
    
    protected final void addContinentTag(final String sTag) {
        this.lContinentsTags.add(sTag);
    }
    
    protected final void removeContinentTag(final int i) {
        this.lContinentsTags.remove(i);
    }
}
