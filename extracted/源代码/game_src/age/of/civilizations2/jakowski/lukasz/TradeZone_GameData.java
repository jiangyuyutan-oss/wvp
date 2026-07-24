// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class TradeZone_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sName;
    private List<Integer> lProvinces;
    private int iCenterOfTradeProvinceID;
    private int iAgeID;
    private Color_GameData oColor;
    
    protected TradeZone_GameData() {
        this.lProvinces = new ArrayList<Integer>();
        this.sName = "";
    }
    
    protected TradeZone_GameData(final String sName, final List<Integer> lProvinces, final int iCenterOfTradeProvinceID, final int iAgeID, final Color_GameData oColor) {
        this.lProvinces = lProvinces;
        this.iCenterOfTradeProvinceID = iCenterOfTradeProvinceID;
        this.sName = sName;
        this.iAgeID = iAgeID;
        this.oColor = oColor;
    }
    
    protected final int getProvince(final int i) {
        return this.lProvinces.get(i);
    }
    
    protected final int getCenterOfTradeProvinceID() {
        return this.iCenterOfTradeProvinceID;
    }
    
    protected final int getProvincesSize() {
        return this.lProvinces.size();
    }
    
    protected final int getAge() {
        return this.iAgeID;
    }
    
    protected final void setAge(final int iAgeID) {
        this.iAgeID = iAgeID;
    }
    
    protected final Color_GameData getColor() {
        return this.oColor;
    }
    
    protected final void setColor(final Color_GameData oColor) {
        this.oColor = oColor;
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
    }
    
    protected final List<Integer> getProvinces() {
        return this.lProvinces;
    }
}
