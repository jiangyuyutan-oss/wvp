// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

class RandomTurnOrder
{
    private List<Integer> lRandomTurnOrder;
    private int iRTOSize;
    
    RandomTurnOrder() {
        this.lRandomTurnOrder = new ArrayList<Integer>();
        this.iRTOSize = 0;
    }
    
    protected final void buildRandomOrder() {
        this.lRandomTurnOrder.clear();
        final List<Integer> tempIDs = new ArrayList<Integer>();
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                tempIDs.add(i);
            }
        }
        final Random oR = new Random();
        while (tempIDs.size() > 0) {
            final int tempID = oR.nextInt(tempIDs.size());
            this.lRandomTurnOrder.add(tempIDs.get(tempID));
            tempIDs.remove(tempID);
        }
        this.iRTOSize = this.lRandomTurnOrder.size();
    }
    
    protected final int getRTO(final int i) {
        return this.lRandomTurnOrder.get(i);
    }
    
    protected final int getPositionInRTOOfCiv(final int nCivID) {
        for (int i = 0; i < this.iRTOSize; ++i) {
            if (nCivID == this.lRandomTurnOrder.get(i)) {
                return i + 1;
            }
        }
        return 0;
    }
    
    protected final int getRTOSize() {
        return this.iRTOSize;
    }
}
