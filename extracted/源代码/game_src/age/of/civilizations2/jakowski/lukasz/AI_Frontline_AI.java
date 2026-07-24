// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_Frontline_AI
{
    private List<AI_Frontline> lFrontLines;
    private List<Boolean> lFrontLines_OwnFront;
    private int iFrontLinesSize;
    private int iWithCivID;
    
    protected AI_Frontline_AI(final int iWithCivID, final AI_Frontline nFront, final boolean ownFront) {
        this.lFrontLines = new ArrayList<AI_Frontline>();
        this.lFrontLines_OwnFront = new ArrayList<Boolean>();
        this.iFrontLinesSize = 0;
        this.iWithCivID = 0;
        this.iWithCivID = iWithCivID;
        this.lFrontLines.add(nFront);
        this.lFrontLines_OwnFront.add(ownFront);
        this.iFrontLinesSize = this.lFrontLines.size();
    }
    
    protected final void addFrontLine(final AI_Frontline nFront, final boolean ownFront) {
        this.lFrontLines.add(nFront);
        this.lFrontLines_OwnFront.add(ownFront);
        this.iFrontLinesSize = this.lFrontLines.size();
    }
    
    protected final AI_Frontline getFrontLine(final int id) {
        return this.lFrontLines.get(id);
    }
    
    protected final int getFrontLinesSize() {
        return this.iFrontLinesSize;
    }
    
    protected final int getWithCivID() {
        return this.iWithCivID;
    }
    
    protected boolean ownFront(final int i) {
        return this.lFrontLines_OwnFront.get(i);
    }
}
