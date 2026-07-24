// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Province_GameData2 implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<Short> lPointsX;
    private List<Short> lPointsY;
    private List<Province_Border_GameData> lProvinceBorder;
    private int iLevelOfPort;
    private List<Short> lNeighboringProvinces;
    private List<Short> lNeighboringSeaProvinces;
    protected Province_Info_GameData3 provinceInfo;
    protected int iPort_ShiftX;
    protected int iPort_ShiftY;
    
    protected Province_GameData2() {
        this.provinceInfo = new Province_Info_GameData3();
        this.iPort_ShiftX = 0;
        this.iPort_ShiftY = 0;
        this.lPointsX = new ArrayList<Short>();
        this.lPointsY = new ArrayList<Short>();
        this.lProvinceBorder = new ArrayList<Province_Border_GameData>();
        this.lNeighboringProvinces = new ArrayList<Short>();
        this.lNeighboringSeaProvinces = new ArrayList<Short>();
    }
    
    protected Province_GameData2(final int iLevelOfPort, final List<Short> lPointsX, final List<Short> lPointsY, final List<Province_Border_GameData> lProvinceBorder, final List<Short> lNeighboringProvinces, final List<Short> lNeighboringSeaProvinces) {
        this.provinceInfo = new Province_Info_GameData3();
        this.iPort_ShiftX = 0;
        this.iPort_ShiftY = 0;
        this.iLevelOfPort = iLevelOfPort;
        this.lPointsX = lPointsX;
        this.lPointsY = lPointsY;
        this.lProvinceBorder = lProvinceBorder;
        this.lNeighboringProvinces = lNeighboringProvinces;
        this.lNeighboringSeaProvinces = lNeighboringSeaProvinces;
    }
    
    protected final List<Short> getPointsX() {
        return this.lPointsX;
    }
    
    protected final List<Short> getPointsY() {
        return this.lPointsY;
    }
    
    protected final int getLevelOfPort() {
        return this.iLevelOfPort;
    }
    
    protected final List<Province_Border_GameData> getProvinceBorder() {
        return this.lProvinceBorder;
    }
    
    protected final List<Short> getNeighboringProvinces() {
        return this.lNeighboringProvinces;
    }
    
    protected final List<Short> getNeighboringSeaProvinces() {
        return this.lNeighboringSeaProvinces;
    }
}
