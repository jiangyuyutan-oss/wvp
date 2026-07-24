// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class HistoryManager
{
    protected static List<String> lHistoryDates;
    protected static List<Integer> lHistoryDatesWidth;
    protected static int HISTORY_LIMIT;
    
    protected HistoryManager() {
        CFG.timelapseManager.timelapseStatsGD.lHistory = new ArrayList<List<HistoryLog>>();
        this.addNewTurn();
        HistoryLog.ICON_WIDTH = (int)(ImageManager.getImage(Images.diplo_war).getWidth() * HistoryLog.getImageScale(Images.diplo_war));
        if (HistoryLog.ICON_WIDTH < (int)(ImageManager.getImage(Images.diplo_war).getWidth() * HistoryLog.getImageScale(Images.diplo_truce))) {
            HistoryLog.ICON_WIDTH = (int)(ImageManager.getImage(Images.diplo_war).getWidth() * HistoryLog.getImageScale(Images.diplo_truce));
        }
        if (HistoryLog.ICON_WIDTH < (int)(ImageManager.getImage(Images.diplo_war).getWidth() * HistoryLog.getImageScale(Images.diplo_alliance))) {
            HistoryLog.ICON_WIDTH = (int)(ImageManager.getImage(Images.diplo_war).getWidth() * HistoryLog.getImageScale(Images.diplo_alliance));
        }
        for (int i = 0; i < CFG.ideologiesManager.getIdeologiesSize(); ++i) {
            if (HistoryLog.ICON_WIDTH < (int)(CFG.ideologiesManager.getIdeology(i).getiCrownVassalImage().getWidth() * HistoryLog.getImageScale_CrownVassal(i))) {
                HistoryLog.ICON_WIDTH = (int)(CFG.ideologiesManager.getIdeology(i).getiCrownVassalImage().getWidth() * HistoryLog.getImageScale_CrownVassal(i));
            }
        }
        HistoryLog.ICON_WIDTH += CFG.PADDING * 3;
        HistoryManager.HISTORY_LIMIT = (CFG.isDesktop() ? 200 : 50);
    }
    
    protected final void updateLanguage() {
        for (int i = 0; i < CFG.timelapseManager.timelapseStatsGD.lHistory.size(); ++i) {
            for (int j = 0; j < CFG.timelapseManager.timelapseStatsGD.lHistory.get(j).size(); ++j) {
                CFG.timelapseManager.timelapseStatsGD.lHistory.get(i).get(j).updateLanguage();
            }
        }
    }
    
    protected static final void buildHistoryDates() {
        clearHistoryDates();
        for (int i = 1; i < Game_Calendar.TURN_ID; ++i) {
            HistoryManager.lHistoryDates.add(Game_Calendar.getDate_ByTurnID(i));
        }
        HistoryManager.lHistoryDates.add(Game_Calendar.getCurrentDate());
        for (int i = 0, iSize = HistoryManager.lHistoryDates.size(); i < iSize; ++i) {
            CFG.glyphLayout.setText(CFG.fontMain, HistoryManager.lHistoryDates.get(i) + ": ");
            HistoryManager.lHistoryDatesWidth.add((int)(CFG.glyphLayout.width * 0.7f));
        }
    }
    
    protected static final void clearHistoryDates() {
        HistoryManager.lHistoryDates.clear();
        HistoryManager.lHistoryDatesWidth.clear();
    }
    
    protected final boolean haveHistory() {
        for (int i = 0; i < CFG.timelapseManager.timelapseStatsGD.lHistory.size(); ++i) {
            if (CFG.timelapseManager.timelapseStatsGD.lHistory.get(i).size() > 0) {
                return true;
            }
        }
        return false;
    }
    
    protected final void addNewTurn() {
        final List<HistoryLog> turnHistory = new ArrayList<HistoryLog>();
        CFG.timelapseManager.timelapseStatsGD.lHistory.add(turnHistory);
        if (CFG.timelapseManager.timelapseStatsGD.lHistory.size() > HistoryManager.HISTORY_LIMIT) {
            CFG.timelapseManager.timelapseStatsGD.lHistory.remove(0);
        }
    }
    
    protected final void addHistoryLog(final HistoryLog tHL) {
        try {
            CFG.timelapseManager.timelapseStatsGD.lHistory.get(CFG.timelapseManager.timelapseStatsGD.lHistory.size() - 1).add(tHL);
            if (CFG.menuManager.getVisibleInGame_History()) {
                CFG.menuManager.rebuildInGame_History();
            }
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
    }
    
    protected final void addHistory(final int iTurnID, final HistoryLog nHistory) {
        CFG.timelapseManager.timelapseStatsGD.lHistory.get(iTurnID).add(nHistory);
    }
    
    protected final HistoryLog getHistory(final int iTurnID, final int i) {
        return CFG.timelapseManager.timelapseStatsGD.lHistory.get(iTurnID).get(i);
    }
    
    protected final void clearHistory() {
        CFG.timelapseManager.timelapseStatsGD.lHistory.clear();
    }
    
    protected final int getHistorySize() {
        return CFG.timelapseManager.timelapseStatsGD.lHistory.size();
    }
    
    protected final int getHistoryTurnSize(final int iTurnID) {
        return CFG.timelapseManager.timelapseStatsGD.lHistory.get(iTurnID).size();
    }
    
    static {
        HistoryManager.lHistoryDates = new ArrayList<String>();
        HistoryManager.lHistoryDatesWidth = new ArrayList<Integer>();
        HistoryManager.HISTORY_LIMIT = 200;
    }
}
