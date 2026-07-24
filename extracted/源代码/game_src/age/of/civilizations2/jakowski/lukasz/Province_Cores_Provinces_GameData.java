// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Province_Cores_Provinces_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iProvinceID;
    protected List<Province_Cores_Civs_GameData> lCores;
    
    protected Province_Cores_Provinces_GameData(final int nProvinceID, final int nCivID, final int nPerc) {
        this.lCores = new ArrayList<Province_Cores_Civs_GameData>();
        this.iProvinceID = nProvinceID;
        this.addCore(nCivID, nPerc);
    }
    
    protected final void addCore(final int nCivID, final int nPerc) {
        for (int i = 0; i < this.lCores.size(); ++i) {
            if (this.lCores.get(i).iCivID == nCivID) {
                return;
            }
        }
        this.lCores.add(new Province_Cores_Civs_GameData(nCivID, Math.min(nPerc, 100 - this.lCores.size())));
        this.updateCorePercOfPopulation(nCivID, nPerc);
    }
    
    protected final void updateCorePercOfPopulation(final int nCivID, final int nPerc) {
        if (this.lCores.size() > 1) {
            for (int i = 0; i < this.lCores.size(); ++i) {
                if (this.lCores.get(i).iCivID == nCivID) {
                    this.lCores.get(i).setPerc(nPerc / 100.0f);
                    break;
                }
            }
            float tempPercAll = 0.0f;
            for (int j = 0; j < this.lCores.size(); ++j) {
                tempPercAll += this.lCores.get(j).fPercPop;
            }
            if (tempPercAll > 1.0f) {
                float tempTotal = 0.0f;
                float tempCivTotal = 0.0f;
                for (int k = 0; k < this.lCores.size(); ++k) {
                    if (this.lCores.get(k).iCivID != nCivID) {
                        tempTotal += this.lCores.get(k).fPercPop;
                    }
                    else {
                        this.lCores.get(k).setPerc(Math.min(nPerc, 100 - this.lCores.size()) / 100.0f);
                        tempCivTotal = this.lCores.get(k).fPercPop;
                    }
                }
                final float tDiff = 1.0f - Math.min(1.0f, tempCivTotal);
                for (int l = 0; l < this.lCores.size(); ++l) {
                    if (this.lCores.get(l).iCivID != nCivID) {
                        this.lCores.get(l).setPerc(tDiff * this.lCores.get(l).fPercPop / tempTotal);
                    }
                }
                tempTotal = 0.0f;
                for (int l = 0; l < this.lCores.size(); ++l) {
                    tempTotal += this.lCores.get(l).fPercPop;
                }
                tempTotal = 1.0f - tempTotal;
                if (tempTotal > 0.0f) {
                    this.lCores.get(this.lCores.size() - 1).setPerc(this.lCores.get(this.lCores.size() - 1).fPercPop + tempTotal);
                }
            }
        }
        else if (this.lCores.size() > 0) {
            if (nPerc > 100) {
                this.lCores.get(0).setPerc(1.0f);
            }
            else if (nPerc < 1) {
                this.lCores.get(0).setPerc(0.01f);
            }
            else {
                this.lCores.get(0).setPerc(nPerc / 100.0f);
            }
        }
    }
    
    protected final void removeCore(final int nCivID) {
        for (int i = 0; i < this.lCores.size(); ++i) {
            if (this.lCores.get(i).iCivID == nCivID) {
                this.lCores.remove(i);
                return;
            }
        }
    }
    
    protected final float getPercOfPop(final int nCivID) {
        for (int i = 0; i < this.lCores.size(); ++i) {
            if (this.lCores.get(i).iCivID == nCivID) {
                return this.lCores.get(i).fPercPop;
            }
        }
        return 0.0f;
    }
    
    protected final void updateAfterRemove(final int nRemovedCivID) {
        for (int i = 0; i < this.lCores.size(); ++i) {
            if (this.lCores.get(i).iCivID > nRemovedCivID) {
                --this.lCores.get(i).iCivID;
            }
            else if (this.lCores.get(i).iCivID == nRemovedCivID) {
                this.lCores.remove(i--);
            }
        }
    }
}
