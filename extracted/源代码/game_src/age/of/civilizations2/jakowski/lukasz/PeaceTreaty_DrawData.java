// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class PeaceTreaty_DrawData
{
    protected int iCivID;
    protected int iProvinceValue;
    protected boolean isToTake;
    protected int isTaken;
    
    protected PeaceTreaty_DrawData(final int iCivID, final int iProvinceValue, final boolean isToTake) {
        this.iCivID = 0;
        this.iProvinceValue = 0;
        this.isToTake = false;
        this.isTaken = -1;
        this.iCivID = iCivID;
        this.iProvinceValue = iProvinceValue;
        this.isToTake = isToTake;
        this.isTaken = -1;
    }
}
