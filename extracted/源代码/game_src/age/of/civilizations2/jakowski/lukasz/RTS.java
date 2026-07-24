// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class RTS
{
    protected static final int MAX_SPEED = 6;
    protected static int SPEED;
    protected static boolean PAUSE;
    protected static boolean PAUSED_BY_NEXT_TURN;
    protected static int SOURCE;
    protected static final int[] TIME_REQUIRED_TO_ACTION;
    protected static final int[] TIME_REQUIRED_TO_ACTION_MOVEUNITS;
    protected static final int[] TIME_REQUIRED_TO_ACTION_REPORT;
    protected static final int[] TIME_REQUIRED_TO_ACTION_LOADAI;
    protected static final boolean[] SHOW_REPORT;
    protected static long TIME_PAST;
    protected static long TIME_LAST_UPDATE;
    
    protected static void updateTimePast_AfterAction(final float fPerc) {
        RTS.TIME_PAST -= (int)(RTS.TIME_REQUIRED_TO_ACTION[RTS.SPEED] * fPerc);
        if (RTS.TIME_PAST < 0L) {
            RTS.TIME_PAST = 0L;
        }
    }
    
    protected static final void updateTime() {
        if (addTime()) {
            RTS.TIME_PAST += System.currentTimeMillis() - RTS.TIME_LAST_UPDATE;
            RTS.TIME_LAST_UPDATE = System.currentTimeMillis();
        }
        else {
            RTS.TIME_LAST_UPDATE = System.currentTimeMillis();
        }
        if (timePasted()) {
            RTS.TIME_PAST = 0L;
            if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS) {
                CFG.gameAction.tryToTakeNexTurn();
            }
            else if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.TURN_ACTIONS) {
                CFG.gameAction.tryToTakeNexTurn();
            }
            else if ((CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.LOAD_AI_RTO || CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.LOADING_NEXT_TURN) && CFG.menuManager.getInGame_ProvinceInfo().getMenuElement(0).getClickable()) {
                CFG.gameAction.tryToTakeNexTurn();
                resetTime();
            }
        }
    }
    
    private static final boolean timePasted() {
        return RTS.TIME_PAST > getRequiredTime();
    }
    
    protected static final int getRequiredTime() {
        if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS) {
            return RTS.TIME_REQUIRED_TO_ACTION[RTS.SPEED];
        }
        if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.TURN_ACTIONS) {
            if (CFG.gameAction.getCurrentMoveunits() != null) {
                return RTS.TIME_REQUIRED_TO_ACTION_MOVEUNITS[RTS.SPEED];
            }
            return RTS.TIME_REQUIRED_TO_ACTION_REPORT[RTS.SPEED];
        }
        else {
            if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.LOAD_AI_RTO || CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.LOADING_NEXT_TURN) {
                return RTS.TIME_REQUIRED_TO_ACTION_LOADAI[RTS.SPEED];
            }
            return RTS.TIME_REQUIRED_TO_ACTION[RTS.SPEED];
        }
    }
    
    protected static final boolean showReport() {
        return RTS.SHOW_REPORT[RTS.SPEED];
    }
    
    private static final boolean addTime() {
        if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS) {
            if (CFG.menuManager.getInGameView_Options() || CFG.menuManager.getInGameView_EndOfGame()) {
                resetTime();
                return false;
            }
            if (!CFG.SPECTATOR_MODE && ((CFG.viewsManager.getActiveViewID() >= 0 && !CFG.viewsManager.getActiveView().canMoveArmy && CFG.viewsManager.getActiveViewID() != ViewsManager.VIEW_DISEASES_MODE) || CFG.chooseProvinceMode || CFG.menuManager.getInGame_ProvinceMoveUnits_Visible() || CFG.menuManager.getInGame_ProvinceRecruit_Visible() || CFG.menuManager.getInGame_ProvinceRegroupArmy_Visible() || CFG.menuManager.getInGame_ProvinceDisband_Visible() || CFG.menuManager.getInGame_ProvinceBuild_Visible() || CFG.menuManager.getInGame_ProvinceChooseProvince_Visible() || CFG.menuManager.getVisible_InGame_FlagAction() || CFG.menuManager.getVisible_InGame_Budget() || CFG.menuManager.getVisibleInGame_Event())) {
                return false;
            }
        }
        return true;
    }
    
    protected static final void resetTime() {
        RTS.TIME_PAST = 0L;
        RTS.TIME_LAST_UPDATE = System.currentTimeMillis();
    }
    
    protected static final float getTimePerc() {
        return Math.min(RTS.TIME_PAST / (float)getRequiredTime(), 1.0f);
    }
    
    protected static final void reset() {
        RTS.PAUSE = true;
        RTS.PAUSED_BY_NEXT_TURN = false;
        resetTime();
    }
    
    protected static boolean isEnabled() {
        return CFG.game.getPlayersSize() == 1;
    }
    
    protected static void pauseUnpause() {
        RTS.PAUSE = !RTS.PAUSE;
        RTS.PAUSED_BY_NEXT_TURN = false;
        if (!RTS.PAUSE) {
            RTS.TIME_LAST_UPDATE = System.currentTimeMillis();
        }
        CFG.toast.setInView(RTS.PAUSE ? CFG.langManager.get("Paused") : CFG.langManager.get("Unpaused"));
    }
    
    protected static void updateSpeed(final int nDiff) {
        final float tempTimePastPerc = getTimePerc();
        RTS.SPEED += nDiff;
        if (RTS.SPEED < 1) {
            RTS.SPEED = 1;
        }
        else if (RTS.SPEED > 6) {
            RTS.SPEED = 6;
        }
        RTS.TIME_PAST = (long)(RTS.TIME_REQUIRED_TO_ACTION[RTS.SPEED] * tempTimePastPerc);
        CFG.toast.setInView(CFG.langManager.get("Speed") + ": " + RTS.SPEED);
    }
    
    static {
        RTS.SPEED = 1;
        RTS.PAUSE = true;
        RTS.PAUSED_BY_NEXT_TURN = false;
        RTS.SOURCE = 0;
        TIME_REQUIRED_TO_ACTION = new int[] { 1, 6500, 4000, 3000, 2000, 1250, 250 };
        TIME_REQUIRED_TO_ACTION_MOVEUNITS = new int[] { 1, 1750, 1250, 1000, 1000, 750, 500 };
        TIME_REQUIRED_TO_ACTION_REPORT = new int[] { 1, 2250, 2000, 1750, 1650, 1500, 500 };
        TIME_REQUIRED_TO_ACTION_LOADAI = new int[] { 1, 750, 500, 1, 1, 1, 1 };
        SHOW_REPORT = new boolean[] { true, true, true, true, true, true, false };
        RTS.TIME_PAST = 0L;
        RTS.TIME_LAST_UPDATE = 0L;
    }
}
