// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_BordersWith
{
    protected int iWithCivID;
    protected int iNumOfConnections;
    
    protected AI_BordersWith(final int iWithCivID) {
        this.iNumOfConnections = 0;
        this.iWithCivID = iWithCivID;
        this.iNumOfConnections = 1;
    }
    
    protected AI_BordersWith(final int iWithCivID, final int iNumOfConnections) {
        this.iNumOfConnections = 0;
        this.iWithCivID = iWithCivID;
        this.iNumOfConnections = iNumOfConnections;
    }
}
