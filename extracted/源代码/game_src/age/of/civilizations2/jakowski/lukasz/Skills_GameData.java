// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Skills_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int POINTS_POP_GROWTH;
    protected int POINTS_ECONOMY_GROWTH;
    protected int POINTS_INCOME_TAXATION;
    protected int POINTS_INCOME_PRODUCTION;
    protected int POINTS_ADMINISTRATION;
    protected int POINTS_MILITARY_UPKEEP;
    protected int POINTS_RESEARCH;
    protected int POINTS_COLONIZATION;
    
    Skills_GameData() {
        this.POINTS_POP_GROWTH = 0;
        this.POINTS_ECONOMY_GROWTH = 0;
        this.POINTS_INCOME_TAXATION = 0;
        this.POINTS_INCOME_PRODUCTION = 0;
        this.POINTS_ADMINISTRATION = 0;
        this.POINTS_MILITARY_UPKEEP = 0;
        this.POINTS_RESEARCH = 0;
        this.POINTS_COLONIZATION = 0;
    }
    
    protected final int getPointsLeft(final int nCivID) {
        return CFG.game.getCiv(nCivID).getTechnologyLevel_INT() - this.POINTS_POP_GROWTH - this.POINTS_ECONOMY_GROWTH - this.POINTS_INCOME_TAXATION - this.POINTS_INCOME_PRODUCTION - this.POINTS_ADMINISTRATION - this.POINTS_MILITARY_UPKEEP - this.POINTS_RESEARCH - this.POINTS_COLONIZATION;
    }
}
