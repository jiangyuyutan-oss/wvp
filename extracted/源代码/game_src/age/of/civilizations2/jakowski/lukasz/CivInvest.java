// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class CivInvest implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iProvinceID;
    protected int iTurnsLeft;
    protected int iEconomyLeft;
    protected int iEconomyPerTurn;
    
    protected CivInvest(final int iProvinceID, final int iTurnsLeft, final int iEconomyLeft, final int iEconomyPerTurn) {
        this.iProvinceID = iProvinceID;
        this.iTurnsLeft = iTurnsLeft;
        this.iEconomyLeft = iEconomyLeft;
        this.iEconomyPerTurn = iEconomyPerTurn;
    }
}
