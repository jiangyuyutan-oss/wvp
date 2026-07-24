// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class VicotryManager
{
    protected static int VICTORY_CONTROL_PROVINCES_PERC;
    protected static int VICTORY_LIMIT_OF_TURNS;
    protected static float VICTORY_TECHNOLOGY;
    protected static int domination_NumOfCivsInGame;
    protected static int controlProvinces_NumOfProvinces;
    
    protected static float getDefault_VcitoryTechnology() {
        return 0.0f;
    }
    
    protected static final void checkVictoryConditions() {
        updateVictoryConditions();
        if (VicotryManager.VICTORY_TECHNOLOGY > 0.0f) {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (VicotryManager.VICTORY_TECHNOLOGY <= CFG.game.getCiv(i).getTechnologyLevel()) {
                    VicotryManager.VICTORY_TECHNOLOGY = CFG.game.getCiv(i).getTechnologyLevel() + 0.01f;
                    if (CFG.game.getCiv(i).getTechnologyLevel() >= 1.0f) {
                        VicotryManager.VICTORY_TECHNOLOGY = 0.0f;
                        break;
                    }
                }
            }
        }
        if (VicotryManager.VICTORY_CONTROL_PROVINCES_PERC < 100) {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (controlProvinces_GetCivScore(i) >= VicotryManager.VICTORY_CONTROL_PROVINCES_PERC) {
                    VicotryManager.VICTORY_CONTROL_PROVINCES_PERC = (int)Math.ceil(controlProvinces_GetCivScore(i)) + 1;
                }
            }
        }
    }
    
    protected static final void updateVictoryConditions() {
        domination_UpdateNumOfCivs();
        controlProvinces_UpdateNumOfProvinces();
    }
    
    protected static final void domination_UpdateNumOfCivs() {
        VicotryManager.domination_NumOfCivsInGame = 0;
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                ++VicotryManager.domination_NumOfCivsInGame;
            }
        }
        VicotryManager.domination_NumOfCivsInGame = Math.max(VicotryManager.domination_NumOfCivsInGame, 1);
    }
    
    protected static final int domination_CivScore(final int nCivID) {
        if (CFG.game.getCiv(nCivID).getNumOfProvinces() <= 0) {
            return CFG.game.getCiv(nCivID).getNumOfProvinces();
        }
        int out = 1;
        for (int i = CFG.game.getCiv(nCivID).civGameData.lVassals.size() - 1; i >= 0; --i) {
            if (CFG.game.getCiv(CFG.game.getCiv(nCivID).civGameData.lVassals.get(i).iCivID).getNumOfProvinces() > 0) {
                ++out;
            }
        }
        return out;
    }
    
    protected static final void controlProvinces_UpdateNumOfProvinces() {
        VicotryManager.controlProvinces_NumOfProvinces = 0;
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            VicotryManager.controlProvinces_NumOfProvinces += CFG.game.getCiv(i).getNumOfProvinces();
        }
        VicotryManager.controlProvinces_NumOfProvinces = Math.max(VicotryManager.controlProvinces_NumOfProvinces, 1);
    }
    
    protected static final float controlProvinces_GetCivScore(final int nCivID) {
        return CFG.game.getCiv(nCivID).getNumOfProvinces() / (float)VicotryManager.controlProvinces_NumOfProvinces * 100.0f;
    }
    
    protected static int turnsLimit_TurnsLeft() {
        return VicotryManager.VICTORY_LIMIT_OF_TURNS - Game_Calendar.TURN_ID;
    }
    
    protected static int technology_BestCiv() {
        int iBest = 0;
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0 && (CFG.game.getCiv(iBest).getTechnologyLevel() < CFG.game.getCiv(i).getTechnologyLevel() || iBest == 0)) {
                iBest = i;
            }
        }
        return iBest;
    }
    
    static {
        VicotryManager.VICTORY_CONTROL_PROVINCES_PERC = 100;
        VicotryManager.VICTORY_LIMIT_OF_TURNS = 0;
        VicotryManager.VICTORY_TECHNOLOGY = 0.0f;
        VicotryManager.domination_NumOfCivsInGame = 1;
        VicotryManager.controlProvinces_NumOfProvinces = 1;
    }
}
