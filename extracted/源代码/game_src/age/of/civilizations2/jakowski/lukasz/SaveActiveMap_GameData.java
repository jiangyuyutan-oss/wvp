// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class SaveActiveMap_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iActiveMapID;
    protected int iActiveMapScale;
    
    SaveActiveMap_GameData() {
        this.iActiveMapID = 0;
        this.iActiveMapScale = 1;
    }
}
