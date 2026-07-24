// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class HolyRomanEmpire_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<Integer> lProvinces;
    private int iProvincesSize;
    private int iEmperorID;
    private int iEmperorAuthority;
    private List<Integer> lElectors;
    private int iElectorsSize;
    private List<Integer> lPrinces;
    private int iPrincesSize;
    protected List<Integer> lVotesFor;
    private int iNextElectionsIn;
    
    public HolyRomanEmpire_GameData() {
        this.lProvinces = new ArrayList<Integer>();
        this.iProvincesSize = 0;
        this.iEmperorID = -1;
        this.iEmperorAuthority = 0;
        this.lElectors = new ArrayList<Integer>();
        this.iElectorsSize = 0;
        this.lPrinces = new ArrayList<Integer>();
        this.iPrincesSize = 0;
        this.lVotesFor = new ArrayList<Integer>();
        this.iNextElectionsIn = 30;
    }
    
    protected final void updateHRE_AfterRemoveCivilization(final int nCivID) {
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (this.getPrince(i) == nCivID) {
                this.removePrince(nCivID);
                --i;
            }
            else if (this.getPrince(i) > nCivID) {
                this.lPrinces.set(i, this.lPrinces.get(i) - 1);
            }
        }
    }
    
    protected final int getProvinces(final int i) {
        return this.lProvinces.get(i);
    }
    
    protected final boolean addProvince(final int nProvinceID) {
        for (int i = 0; i < this.getProvincesSize(); ++i) {
            if (this.getProvinces(i) == nProvinceID) {
                return false;
            }
        }
        this.lProvinces.add(nProvinceID);
        this.iProvincesSize = this.lProvinces.size();
        CFG.game.getProvince(nProvinceID).setIsPartOfHolyRomanEmpire(true);
        return true;
    }
    
    protected final boolean removeProvince(final int nProvinceID) {
        for (int i = 0; i < this.getProvincesSize(); ++i) {
            if (this.getProvinces(i) == nProvinceID) {
                CFG.game.getProvince(nProvinceID).setIsPartOfHolyRomanEmpire(false);
                this.lProvinces.remove(i);
                this.iProvincesSize = this.lProvinces.size();
                return true;
            }
        }
        return false;
    }
    
    protected final int getProvincesSize() {
        return this.iProvincesSize;
    }
    
    protected final boolean getIsImperialProvince(final int nProvinceID) {
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (this.getProvinces(i) == nProvinceID) {
                return true;
            }
        }
        return false;
    }
    
    protected final int getPrince(final int i) {
        return this.lPrinces.get(i);
    }
    
    protected final void addPrince(final int nCivID) {
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (this.getPrince(i) == nCivID) {
                return;
            }
        }
        this.lPrinces.add(nCivID);
        this.iPrincesSize = this.lPrinces.size();
        CFG.game.getCiv(nCivID).setIsPartOfHolyRomanEmpire(true);
    }
    
    protected final void removePrinceID(final int nID) {
        this.removePrince(this.getPrince(nID));
    }
    
    protected final void removePrince(final int nCivID) {
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (this.getPrince(i) == nCivID) {
                CFG.game.getCiv(nCivID).setIsPartOfHolyRomanEmpire(false);
                this.removeElector(nCivID);
                this.lPrinces.remove(i);
                this.iPrincesSize = this.lPrinces.size();
                for (int j = 0; j < this.getElectorsSize(); ++j) {
                    if (this.lElectors.get(j) > i) {
                        this.lElectors.set(j, this.lElectors.get(j) - 1);
                    }
                }
                if (this.iEmperorID == i) {
                    if (this.getElectorsSize() > 0) {
                        this.iEmperorID = this.getElector(0);
                    }
                    else {
                        this.iEmperorID = -1;
                    }
                }
                else if (this.iEmperorID > i) {
                    --this.iEmperorID;
                }
                return;
            }
        }
    }
    
    protected final int getPrincesSize() {
        return this.iPrincesSize;
    }
    
    protected final int getPrincesSize_True() {
        int out = 0;
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (CFG.game.getCiv(this.getPrince(i)).getNumOfProvinces() > 0) {
                ++out;
            }
        }
        return out;
    }
    
    protected final boolean getIsPrince(final int nCivID) {
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (this.getPrince(i) == nCivID) {
                return true;
            }
        }
        return false;
    }
    
    protected final int getEmperor() {
        return this.lPrinces.get(this.iEmperorID);
    }
    
    protected final void setEmperor(final int nCivID) {
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (this.getPrince(i) == nCivID) {
                this.iEmperorID = i;
                this.removeElector(nCivID);
                return;
            }
        }
    }
    
    protected final void setEmperorID(final int nID) {
        if (this.iEmperorID == nID || nID >= this.getPrincesSize()) {
            this.iEmperorID = -1;
        }
        else {
            this.iEmperorID = nID;
        }
    }
    
    protected final int getEmperorAuthority() {
        return this.iEmperorAuthority;
    }
    
    protected final void setEmperorAuthority(final int iEmperorAuthority) {
        this.iEmperorAuthority = iEmperorAuthority;
    }
    
    protected boolean getIsEmperor(final int nCivID) {
        return this.iEmperorID >= 0 && this.getPrince(this.iEmperorID) == nCivID;
    }
    
    protected final int getElector(final int i) {
        return this.lElectors.get(i);
    }
    
    protected final void addElector(final int nCivID) {
        if (this.getElectorsSize() < 7) {
            for (int i = 0; i < this.getPrincesSize(); ++i) {
                if (this.getPrince(i) == nCivID) {
                    this.lElectors.add(i);
                    this.iElectorsSize = this.lElectors.size();
                    this.buildVotesFor();
                    return;
                }
            }
        }
    }
    
    protected final void removeElector(final int nCivID) {
        for (int i = 0; i < this.getElectorsSize(); ++i) {
            if (this.getPrince(this.lElectors.get(i)) == nCivID) {
                this.lElectors.remove(i);
                this.iElectorsSize = this.lElectors.size();
                this.buildVotesFor();
                return;
            }
        }
    }
    
    protected final int getElectorsSize() {
        return this.iElectorsSize;
    }
    
    protected final boolean getIsElector(final int nCivID) {
        for (int i = 0; i < this.getElectorsSize(); ++i) {
            if (this.getPrince(this.getElector(i)) == nCivID) {
                return true;
            }
        }
        return false;
    }
    
    protected final void setElectorID(final int nID) {
        if (nID < this.getPrincesSize()) {
            if (this.getIsElector(this.getPrince(nID))) {
                this.removeElector(this.getPrince(nID));
            }
            else {
                this.addElector(this.getPrince(nID));
            }
        }
    }
    
    protected final void addStrongestPrinceAsElector() {
        final List<Integer> tPossibleElectors = new ArrayList<Integer>();
        for (int i = 0; i < this.getPrincesSize(); ++i) {
            if (CFG.game.getCiv(this.getPrince(i)).getNumOfProvinces() > 0 && !this.getIsElector(this.getPrince(i)) && !this.getIsEmperor(this.getPrince(i))) {
                tPossibleElectors.add(this.getPrince(i));
            }
        }
        if (tPossibleElectors.size() > 0) {
            int tBest = 0;
            for (int j = 0; j < tPossibleElectors.size(); ++j) {
                if (CFG.game.getCiv(tPossibleElectors.get(j)).countPopulation() > CFG.game.getCiv(tPossibleElectors.get(tBest)).countPopulation()) {
                    tBest = j;
                }
            }
            this.addElector(tPossibleElectors.get(tBest));
        }
    }
    
    protected final void buildVotesFor() {
        if (this.lVotesFor == null) {
            this.lVotesFor = new ArrayList<Integer>();
        }
        if (this.lVotesFor.size() == 0) {
            for (int i = 0; i < this.getElectorsSize(); ++i) {
                this.lVotesFor.add(this.getPrince(this.getElector(i)));
            }
        }
        else {
            final List<Integer> oldVotes = new ArrayList<Integer>();
            for (int j = 0; j < this.lVotesFor.size(); ++j) {
                oldVotes.add(this.lVotesFor.get(j));
            }
            this.lVotesFor.clear();
            for (int j = 0; j < this.getElectorsSize(); ++j) {
                if (CFG.game.getCiv(this.getPrince(this.getElector(j))).getControlledByPlayer()) {
                    try {
                        this.lVotesFor.add(oldVotes.get(j));
                    }
                    catch (IndexOutOfBoundsException ex) {
                        this.lVotesFor.add(this.getPrince(this.getElector(j)));
                    }
                }
                else {
                    this.lVotesFor.add(this.getPrince(this.getElector(j)));
                }
            }
        }
    }
    
    protected final int getNextElectionsIn() {
        return this.iNextElectionsIn;
    }
    
    protected final void setNextElectionsIn(final int iNextElectionsIn) {
        this.iNextElectionsIn = iNextElectionsIn;
    }
    
    protected final void randomNextElections() {
        this.iNextElectionsIn = 32 + CFG.oR.nextInt(60);
    }
}
