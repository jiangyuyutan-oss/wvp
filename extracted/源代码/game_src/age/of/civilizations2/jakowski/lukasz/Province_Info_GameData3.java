// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

public class Province_Info_GameData3 implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected float fGrowthRate;
    protected String sTerrainTAG;
    protected int iContinentID;
    protected int iRegionID;
    protected int iShiftX;
    protected int iShiftY;
    
    public Province_Info_GameData3() {
        this.iContinentID = 0;
        this.iRegionID = 0;
        this.iShiftX = 0;
        this.iShiftY = 0;
    }
}
