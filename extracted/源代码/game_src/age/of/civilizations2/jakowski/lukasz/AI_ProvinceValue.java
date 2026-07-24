// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_ProvinceValue
{
    protected int iProvinceID;
    protected float iValue;
    
    protected AI_ProvinceValue(final int iProvinceID) {
        this.iProvinceID = iProvinceID;
        this.iValue = 0.0f;
    }
    
    protected AI_ProvinceValue(final int iProvinceID, final int iValue) {
        this.iProvinceID = iProvinceID;
        this.iValue = (float)iValue;
    }
}
