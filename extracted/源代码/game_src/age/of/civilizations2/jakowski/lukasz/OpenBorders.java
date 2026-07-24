// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class OpenBorders
{
    private int iToCivID;
    private int iNumOfTurns;
    
    protected OpenBorders(final int iToCivID, final int iNumOfTurns) {
        this.iToCivID = iToCivID;
        this.iNumOfTurns = iNumOfTurns;
    }
    
    protected final int getToCivID() {
        return this.iToCivID;
    }
    
    protected final void setToCivID(final int iToCivID) {
        this.iToCivID = iToCivID;
    }
    
    protected final int getNumOfTurns() {
        return this.iNumOfTurns;
    }
    
    protected final void setNumOfTurns(final int iNumOfTurns) {
        this.iNumOfTurns = iNumOfTurns;
    }
}
