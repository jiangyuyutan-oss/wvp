// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Flag_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iDivisionID;
    protected List<Color_GameData> lDivisionColors;
    protected List<Flag_Overlay_GameData> lOverlays;
    
    public Flag_GameData() {
        this.lDivisionColors = new ArrayList<Color_GameData>();
        this.lOverlays = new ArrayList<Flag_Overlay_GameData>();
    }
}
