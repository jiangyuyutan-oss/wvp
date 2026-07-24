// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class PeaceTreaty_Demands implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iCivID;
    protected int iVictoryPointsLeft;
    protected boolean peaceTreatyAccepted;
    protected List<Integer> lDemands;
    protected int iTotalNumOfVicotryPoints;
    protected List<Integer> lWarReparationsFromCivsID;
    protected int iPaysWarReparationsToCivID;
    protected List<Integer> lWillVassalizeCivsID;
    protected int iWillBecomeVassalOfCivID;
    protected List<PeaceTreaty_ReleaseableVassals> lReleasableCivs;
    protected List<PeaceTreaty_ReleaseableVassals_TakeConrol> lReleasableCivs_TakeControl;
    
    protected PeaceTreaty_Demands(final int iCivID, final int iVictoryPointsLeft) {
        this.peaceTreatyAccepted = false;
        this.lDemands = new ArrayList<Integer>();
        this.iTotalNumOfVicotryPoints = 0;
        this.lWarReparationsFromCivsID = new ArrayList<Integer>();
        this.iPaysWarReparationsToCivID = -1;
        this.lWillVassalizeCivsID = new ArrayList<Integer>();
        this.iWillBecomeVassalOfCivID = -1;
        this.lReleasableCivs = new ArrayList<PeaceTreaty_ReleaseableVassals>();
        this.lReleasableCivs_TakeControl = new ArrayList<PeaceTreaty_ReleaseableVassals_TakeConrol>();
        this.iCivID = iCivID;
        this.iVictoryPointsLeft = iVictoryPointsLeft;
    }
    
    protected final void addDemandOnProvince(final int nProvinceID) {
        for (int i = 0; i < this.lDemands.size(); ++i) {
            if (this.lDemands.get(i) == nProvinceID) {
                return;
            }
        }
        this.lDemands.add(nProvinceID);
    }
    
    protected final void removeDemandOnProvince(final int nProvinceID) {
        for (int i = 0; i < this.lDemands.size(); ++i) {
            if (this.lDemands.get(i) == nProvinceID) {
                this.lDemands.remove(i);
                break;
            }
        }
    }
    
    protected final void removeWarReparationsFromCivID(final int nID) {
        for (int i = 0; i < this.lWarReparationsFromCivsID.size(); ++i) {
            if (this.lWarReparationsFromCivsID.get(i) == nID) {
                this.lWarReparationsFromCivsID.remove(i);
                return;
            }
        }
    }
    
    protected final void addWarReparationsFromCivID(final int nID) {
        for (int i = 0; i < this.lWarReparationsFromCivsID.size(); ++i) {
            if (this.lWarReparationsFromCivsID.get(i) == nID) {
                return;
            }
        }
        this.lWarReparationsFromCivsID.add(nID);
    }
    
    protected final void removeWillVassalizeCivID(final int nID) {
        for (int i = 0; i < this.lWillVassalizeCivsID.size(); ++i) {
            if (this.lWillVassalizeCivsID.get(i) == nID) {
                this.lWillVassalizeCivsID.remove(i);
                return;
            }
        }
    }
    
    protected final void addWillVassalizeCivID(final int nID) {
        for (int i = 0; i < this.lWillVassalizeCivsID.size(); ++i) {
            if (this.lWarReparationsFromCivsID.get(i) == nID) {
                return;
            }
        }
        this.lWillVassalizeCivsID.add(nID);
    }
    
    protected final void removeReleaseVassal_TakeControl(final int nFromCivID, final int nVassalID) {
        for (int i = 0; i < this.lReleasableCivs_TakeControl.size(); ++i) {
            if (this.lReleasableCivs_TakeControl.get(i).iFromCivID == nFromCivID && this.lReleasableCivs_TakeControl.get(i).iVassalCivID == nVassalID) {
                this.lReleasableCivs_TakeControl.remove(i);
                return;
            }
        }
    }
    
    protected final void addReleaseVassal_TakeControl(final int nFromCivID, final int nVassalID) {
        for (int i = 0; i < this.lReleasableCivs_TakeControl.size(); ++i) {
            if (this.lReleasableCivs_TakeControl.get(i).iFromCivID == nFromCivID && this.lReleasableCivs_TakeControl.get(i).iVassalCivID == nVassalID) {
                return;
            }
        }
        this.lReleasableCivs_TakeControl.add(new PeaceTreaty_ReleaseableVassals_TakeConrol(nFromCivID, nVassalID));
    }
}
