// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Union_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected String lCreateCivTag;
    protected List<String> lCivsTags;
    
    Union_GameData() {
        this.lCreateCivTag = "";
        this.lCivsTags = new ArrayList<String>();
    }
}
