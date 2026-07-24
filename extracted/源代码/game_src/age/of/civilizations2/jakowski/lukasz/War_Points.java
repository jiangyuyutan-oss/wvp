// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class War_Points
{
    protected int iCivID;
    protected int iPoints;
    protected int iNumOfLostProvinces;
    protected int iMinScore;
    
    protected War_Points(final int iCivID) {
        this.iPoints = 0;
        this.iNumOfLostProvinces = 0;
        this.iMinScore = 0;
        this.iCivID = iCivID;
    }
    
    protected void addPoints(final int nP) {
        this.iPoints += nP;
        if (nP > this.iMinScore) {
            this.iMinScore = nP;
        }
        ++this.iNumOfLostProvinces;
    }
    
    protected final int getNumOfProvincesTotal() {
        return this.iNumOfLostProvinces + CFG.game.getCiv(this.iCivID).getNumOfProvinces();
    }
}
