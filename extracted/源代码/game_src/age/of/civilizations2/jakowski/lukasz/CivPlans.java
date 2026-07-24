// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class CivPlans implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<AI_WarPreparations> warPreparations;
    protected int iWarPreparationsSize;
    protected List<CivArmyMission> lArmiesMissions;
    
    CivPlans() {
        this.warPreparations = new ArrayList<AI_WarPreparations>();
        this.iWarPreparationsSize = 0;
        this.lArmiesMissions = new ArrayList<CivArmyMission>();
    }
    
    protected final void addNewWarPreparations(final int iLeaderCivID, final int iCivID, final int onCivID, final int numOfTurns) {
        if (!CFG.game.getCivsAtWar(iCivID, onCivID)) {
            if (this.isPreparingForTheWar(onCivID)) {
                this.updatePreparationsTime(onCivID, numOfTurns);
                return;
            }
            Gdx.app.log("AoC", "Plans: addNewWarPreparations: " + CFG.game.getCiv(iCivID).getCivName() + " -> " + CFG.game.getCiv(onCivID).getCivName());
            this.warPreparations.add(new AI_WarPreparations(iLeaderCivID, onCivID, true, numOfTurns));
            this.iWarPreparationsSize = this.warPreparations.size();
        }
    }
    
    protected final boolean isPreparingForTheWar() {
        return this.warPreparations.size() > 0;
    }
    
    protected final boolean checkWarPreparations(final int nCivID) {
        for (int i = 0; i < CFG.game.getCiv(nCivID).civGameData.civPlans.warPreparations.size(); ++i) {
            if (CFG.game.getCivsAtWar(nCivID, CFG.game.getCiv(nCivID).civGameData.civPlans.warPreparations.get(i).onCivID)) {
                CFG.game.getCiv(nCivID).civGameData.civPlans.warPreparations.remove(i--);
                this.iWarPreparationsSize = this.warPreparations.size();
            }
        }
        return this.warPreparations.size() > 0;
    }
    
    protected final boolean isPreparingForTheWar(final int onCivID) {
        for (int i = 0; i < this.warPreparations.size(); ++i) {
            if (this.warPreparations.get(i).onCivID == onCivID) {
                return true;
            }
        }
        return false;
    }
    
    protected final boolean isPreparingForTheWar(final int iWarLeaderID, final int onCivID) {
        for (int i = 0; i < this.warPreparations.size(); ++i) {
            if (this.warPreparations.get(i).onCivID == onCivID && this.warPreparations.get(i).iLeaderCivID == iWarLeaderID) {
                return true;
            }
        }
        return false;
    }
    
    protected final void updatePreparationsTime(final int onCivID, final int numOfTurns) {
        for (int i = 0; i < this.warPreparations.size(); ++i) {
            if (this.warPreparations.get(i).onCivID == onCivID) {
                this.warPreparations.get(i).iNumOfTurnsLeft = numOfTurns;
                return;
            }
        }
    }
    
    protected final int getPreparationsTime(final int onCivID) {
        for (int i = 0; i < this.warPreparations.size(); ++i) {
            if (this.warPreparations.get(i).onCivID == onCivID) {
                return this.warPreparations.get(i).iNumOfTurnsLeft;
            }
        }
        return 0;
    }
    
    protected final int getPreparations_LeaderCivID(final int onCivID) {
        for (int i = 0; i < this.warPreparations.size(); ++i) {
            if (this.warPreparations.get(i).onCivID == onCivID) {
                return this.warPreparations.get(i).iLeaderCivID;
            }
        }
        return 0;
    }
    
    protected final boolean addNewArmyMission(final int nProvinceID, final CivArmyMission nMission) {
        for (int i = this.lArmiesMissions.size() - 1; i >= 0; --i) {
            if (this.lArmiesMissions.get(i).iProvinceID == nProvinceID) {
                return false;
            }
        }
        this.lArmiesMissions.add(nMission);
        return true;
    }
    
    protected final void checkArmyMissions(final int nCivID) {
        for (int i = 0; i < this.lArmiesMissions.size(); ++i) {
            if (CFG.game.getProvince(this.lArmiesMissions.get(i).iProvinceID).getArmyCivID(nCivID) <= 0) {
                this.lArmiesMissions.remove(i--);
            }
        }
    }
    
    protected final void removeMission(final int nProvinceID) {
        for (int i = 0; i < this.lArmiesMissions.size(); ++i) {
            if (this.lArmiesMissions.get(nProvinceID).iProvinceID == nProvinceID) {
                this.lArmiesMissions.remove(i--);
                return;
            }
        }
    }
    
    protected final boolean haveMission(final int nProvinceID) {
        for (int i = 0; i < this.lArmiesMissions.size(); ++i) {
            if (this.lArmiesMissions.get(i).iProvinceID == nProvinceID) {
                return true;
            }
        }
        return false;
    }
    
    protected final int haveMission_Army(final int nProvinceID) {
        int out = 0;
        for (int i = 0; i < this.lArmiesMissions.size(); ++i) {
            if (this.lArmiesMissions.get(i).iProvinceID == nProvinceID) {
                out += this.lArmiesMissions.get(i).iArmy;
            }
        }
        return out;
    }
    
    protected final int haveMission_Army_ToProvinceID(final int nProvinceID) {
        for (int i = 0; i < this.lArmiesMissions.size(); ++i) {
            if (this.lArmiesMissions.get(i).toProvinceID == nProvinceID) {
                return this.lArmiesMissions.get(i).iArmy;
            }
        }
        return 0;
    }
    
    protected final void updateObsolateMissions() {
        for (int i = 0; i < this.lArmiesMissions.size(); ++i) {
            if (this.lArmiesMissions.get(i).iObsolate-- <= 0) {
                this.lArmiesMissions.remove(i--);
            }
        }
    }
}
