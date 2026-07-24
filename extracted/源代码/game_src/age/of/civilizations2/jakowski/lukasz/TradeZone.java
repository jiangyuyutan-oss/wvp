// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class TradeZone
{
    private String sName;
    private List<Integer> lProvinces;
    private int iCenterOfTradeProvinceID;
    private int iProvincesSize;
    private int iAgeID;
    private Color cColor;
    
    protected TradeZone(final int nCenterOfTrade) {
        (this.lProvinces = new ArrayList<Integer>()).add(nCenterOfTrade);
        this.iCenterOfTradeProvinceID = 0;
        this.iProvincesSize = this.lProvinces.size();
        final Color tempColor = CFG.getRandomColor();
        this.cColor = new Color(tempColor.r, tempColor.g, tempColor.b, 0.65f);
    }
    
    protected TradeZone(final String sName, final List<Integer> lProvinces, final int iCenterOfTradeProvinceID, final int iAgeID, final Color cColor) {
        this.lProvinces = lProvinces;
        this.iCenterOfTradeProvinceID = iCenterOfTradeProvinceID;
        this.iAgeID = iAgeID;
        this.loadName(sName);
        this.cColor = cColor;
        this.iProvincesSize = lProvinces.size();
    }
    
    private final void loadName(String sName) {
        if (sName == null || sName.length() == 0) {
            sName = "???";
        }
        else {
            this.sName = sName;
        }
    }
    
    protected final void addProvinceID(final int nProvinceID) {
    }
    
    private final boolean isConnected(final int nProvinceID) {
        if (CFG.game.getProvince(nProvinceID).getNeighboringSeaProvincesSize() > 0) {
            for (int i = 0; i < this.iProvincesSize; ++i) {
                if (CFG.game.getProvince(this.getProvince(i)).getNeighboringSeaProvincesSize() > 0) {
                    return true;
                }
            }
        }
        for (int i = 0; i < this.iProvincesSize; ++i) {
            for (int j = 0; j < CFG.game.getProvince(this.getProvince(i)).getNeighboringProvincesSize(); ++j) {
                if (CFG.game.getProvince(this.getProvince(i)).getNeighboringProvinces(j) == nProvinceID) {
                    return true;
                }
            }
        }
        return false;
    }
    
    protected final void removeProvinceID(final int nProvinceID) {
        int i = 0;
        while (i < this.iProvincesSize) {
            if (this.lProvinces.get(i) == nProvinceID) {
                if (i == this.iCenterOfTradeProvinceID) {
                    break;
                }
                this.lProvinces.remove(i);
                if (this.iCenterOfTradeProvinceID > i) {
                    --this.iCenterOfTradeProvinceID;
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        this.iProvincesSize = this.lProvinces.size();
    }
    
    protected final List<Integer> getProvinces() {
        return this.lProvinces;
    }
    
    protected final int getProvince(final int i) {
        return this.lProvinces.get(i);
    }
    
    protected final int getCenterOfTradeProvinceID_Real() {
        return this.iCenterOfTradeProvinceID;
    }
    
    protected final int getCenterOfTradeProvinceID() {
        return this.lProvinces.get(this.iCenterOfTradeProvinceID);
    }
    
    protected final void setCenterOfTrade(final int nProvinceID) {
        for (int i = 0; i < this.iProvincesSize; ++i) {
            if (nProvinceID == this.lProvinces.get(i)) {
                this.iCenterOfTradeProvinceID = i;
                return;
            }
        }
    }
    
    protected final int getProvincesSize() {
        return this.iProvincesSize;
    }
    
    protected final int getAge() {
        return this.iAgeID;
    }
    
    protected final void setAgeID(final int iAgeID) {
        this.iAgeID = iAgeID;
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
    }
    
    protected final Color getColor() {
        return this.cColor;
    }
    
    protected final void setColor(final Color cColor) {
        this.cColor = cColor;
    }
}
