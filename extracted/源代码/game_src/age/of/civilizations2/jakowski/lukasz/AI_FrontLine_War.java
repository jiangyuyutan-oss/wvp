// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;

class AI_FrontLine_War
{
    protected int i;
    protected int iFrontArmy;
    protected int iNeighboringProvincesLostScore;
    
    protected AI_FrontLine_War(final int nCivID, final int i) {
        this.iFrontArmy = 0;
        this.i = i;
        this.iFrontArmy = this.getFrontLineArmy(nCivID);
        this.iNeighboringProvincesLostScore = this.getNeighboringProvincesLostScore(nCivID);
    }
    
    protected final int getWithCivID(final int nCivID) {
        return CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).iWithCivID;
    }
    
    protected final int getEnemyRating(final int nCivID, final int withCivID) {
        return (int)(CFG.game.getCiv(withCivID).getNumOfUnits() * 1.125f);
    }
    
    protected final int getFrontScore(final int nCivID) {
        return 0 + this.iNeighboringProvincesLostScore + ((CFG.game.getCiv(nCivID).getNumOfUnits() < this.getEnemyRating(nCivID, this.getWithCivID(nCivID))) ? 20 : 0);
    }
    
    protected final int getFrontArmy(final int nCivID) {
        return CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).getFrontLineArmy(nCivID);
    }
    
    protected boolean canRecruitArmy_FrontLine(final int nCivID) {
        for (int j = CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.size() - 1; j >= 0; --j) {
            if (!CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(j)).isOccupied()) {
                return true;
            }
        }
        return false;
    }
    
    protected final int getImportance_OurRegion(final int nCivID) {
        try {
            return CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getPotentialRegion();
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return 0;
        }
    }
    
    protected final int getImportance_Region_NumOfProvinces(final int nCivID) {
        try {
            for (int j = CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvincesSize(); j >= 0; --j) {
                if (CFG.game.getProvince(CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvinces(j)).getCivID() == this.getWithCivID(nCivID)) {
                    return CFG.game.getProvince(CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvinces(j)).getRegion_NumOfProvinces();
                }
            }
            return CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getRegion_NumOfProvinces();
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return 0;
        }
    }
    
    protected final int getEnemyRegion_Potential(final int nCivID) {
        try {
            for (int j = CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvincesSize(); j >= 0; --j) {
                if (CFG.game.getProvince(CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvinces(j)).getCivID() == this.getWithCivID(nCivID)) {
                    return CFG.game.getProvince(CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvinces(j)).getPotentialRegion();
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return 1;
        }
        return 1;
    }
    
    protected final int getEnemyRegion_NumOfProvinces(final int nCivID) {
        try {
            for (int j = CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvincesSize(); j >= 0; --j) {
                if (CFG.game.getProvince(CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvinces(j)).getCivID() == this.getWithCivID(nCivID)) {
                    return CFG.game.getProvince(CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(0)).getNeighboringProvinces(j)).getRegion_NumOfProvinces();
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return 1;
        }
        return 1;
    }
    
    protected final int getEnemyRegion_NumOfRegions(final int nCivID) {
        try {
            return CFG.game.getCiv(this.getWithCivID(nCivID)).getCivRegionsSize();
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return 1;
        }
    }
    
    protected final int getNeighboringProvincesLostScore(final int nCivID) {
        int out = 0;
        for (int j = CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.size() - 1; j >= 0; --j) {
            if (CFG.game.getProvince(CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).lProvinces.get(j)).getNeighbooringProvinceOfCivWasLost() > 0) {
                ++out;
            }
        }
        return out;
    }
    
    protected final int getFrontLineArmy(final int nCivID) {
        return CFG.oAI.lFrontLines.get(nCivID - 1).get(this.i).getFrontLineArmy(nCivID);
    }
}
