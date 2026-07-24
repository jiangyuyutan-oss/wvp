// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

class Game_Calendar
{
    protected static int TURN_ID;
    protected static int TURNS_SINCE_LAST_WAR;
    protected static int CURRENT_AGEID;
    protected static int currentDay;
    protected static int currentMonth;
    protected static int currentYear;
    protected static float GAME_SPEED;
    protected static float GAME_SPEED_MIN;
    protected static float GAME_SPEED_MAX;
    protected static float AI_AGGRESSIVNESS;
    protected static boolean ENABLE_COLONIZATION;
    protected static boolean ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
    protected static float COLONIZATION_TECH_LEVEL;
    protected static final int COLONIZATION_ENABLED_SINCE_AGE_ID = 4;
    private static final int[] NUM_OF_DAYS_IN_MONTH;
    private static final int NUM_OF_MONTHS = 12;
    
    protected static boolean getColonizationOfWastelandIsEnabled() {
        return Game_Calendar.ENABLE_COLONIZATION;
    }
    
    protected static boolean getCanColonize_TechLevel(final int nCivID) {
        return CFG.game.getCiv(nCivID).getTechnologyLevel() >= Game_Calendar.COLONIZATION_TECH_LEVEL;
    }
    
    protected static final int getNumOfDaysInMonth(final int nMonth) {
        try {
            return Game_Calendar.NUM_OF_DAYS_IN_MONTH[nMonth - 1];
        }
        catch (IndexOutOfBoundsException ex) {
            return 28;
        }
    }
    
    protected static final String getCurrentDate() {
        return "" + Game_Calendar.currentDay + " " + getMonthName(Game_Calendar.currentMonth) + " " + CFG.gameAges.getYear(Game_Calendar.currentYear);
    }
    
    protected static final String getCurrentDate_CreateEvent() {
        return "" + CFG.eventsManager.iCreateEvent_Day + " " + getMonthName(CFG.eventsManager.iCreateEvent_Month) + " " + CFG.gameAges.getYear(CFG.eventsManager.iCreateEvent_Year);
    }
    
    protected static final String getCurrentDate_Simple() {
        return "" + Game_Calendar.currentDay + " " + Game_Calendar.currentMonth + " " + CFG.gameAges.getYear(Game_Calendar.currentYear);
    }
    
    protected static final String getMonthName(final int nMonth) {
        switch (nMonth) {
            case 1: {
                return CFG.langManager.get("January");
            }
            case 2: {
                return CFG.langManager.get("February");
            }
            case 3: {
                return CFG.langManager.get("March");
            }
            case 4: {
                return CFG.langManager.get("April");
            }
            case 5: {
                return CFG.langManager.get("May");
            }
            case 6: {
                return CFG.langManager.get("June");
            }
            case 7: {
                return CFG.langManager.get("July");
            }
            case 8: {
                return CFG.langManager.get("September");
            }
            case 9: {
                return CFG.langManager.get("August");
            }
            case 10: {
                return CFG.langManager.get("October");
            }
            case 11: {
                return CFG.langManager.get("November");
            }
            case 12: {
                return CFG.langManager.get("December");
            }
            case 13: {
                return CFG.langManager.get("January");
            }
            default: {
                return CFG.langManager.get("December");
            }
        }
    }
    
    protected static void updateDateNextTurn() {
        nextDays(CFG.gameAges.getAge_TurnDays(Game_Calendar.CURRENT_AGEID));
    }
    
    protected static final String getNumOfDates_ByTurnID(final int nTurnID) {
        if (nTurnID == Game_Calendar.TURN_ID) {
            return CFG.langManager.get("DaysX", 0);
        }
        if (nTurnID > Game_Calendar.TURN_ID) {
            List<Integer> tempDate = new ArrayList<Integer>();
            tempDate.add(Game_Calendar.currentDay);
            tempDate.add(Game_Calendar.currentMonth);
            tempDate.add(Game_Calendar.currentYear);
            tempDate.add(Game_Calendar.CURRENT_AGEID);
            tempDate = forwardDays(tempDate, nTurnID - Game_Calendar.TURN_ID);
            return "" + tempDate.get(0) + " " + getMonthName(tempDate.get(1)) + " " + CFG.gameAges.getYear(tempDate.get(2));
        }
        List<Integer> tempDate = new ArrayList<Integer>();
        tempDate.add(Game_Calendar.currentDay);
        tempDate.add(Game_Calendar.currentMonth);
        tempDate.add(Game_Calendar.currentYear);
        tempDate.add(Game_Calendar.CURRENT_AGEID);
        tempDate = backwardsDays(tempDate, Game_Calendar.TURN_ID - nTurnID);
        final List<Integer> tempDateOut = getNumOfDates_ByTurnID(tempDate);
        return "" + ((tempDateOut.get(2) > 0) ? (CFG.langManager.get("YearsX", tempDateOut.get(2)) + ((tempDateOut.get(1) > 0 || tempDateOut.get(0) > 0) ? " " : "")) : "") + ((tempDateOut.get(1) > 0) ? (CFG.langManager.get("MonthsX", tempDateOut.get(1)) + ((tempDateOut.get(0) > 0) ? " " : "")) : "") + ((tempDateOut.get(0) > 0) ? CFG.langManager.get("DaysX", tempDateOut.get(0)) : "");
    }
    
    private static List<Integer> getNumOfDates_ByTurnID(final List<Integer> tempDate) {
        final List<Integer> out = new ArrayList<Integer>();
        out.add(0);
        out.add(0);
        out.add(0);
        out.set(2, Math.abs(Game_Calendar.currentYear - tempDate.get(2)));
        tempDate.set(2, Game_Calendar.currentYear);
        if (tempDate.get(1) == Game_Calendar.currentMonth) {
            if (tempDate.get(0) > Game_Calendar.currentDay) {
                out.set(1, out.get(1) - 1);
                out.set(0, Game_Calendar.currentDay + (Game_Calendar.NUM_OF_DAYS_IN_MONTH[tempDate.get(1) - 1] - tempDate.get(0)));
                if (out.get(1) < 0) {
                    out.set(1, 11);
                    out.set(2, out.get(2) - 1);
                    if (out.get(2) < 0) {
                        out.set(2, 0);
                    }
                }
            }
            else {
                out.set(0, Game_Calendar.currentDay - tempDate.get(0));
            }
        }
        else if (tempDate.get(1) < Game_Calendar.currentMonth) {
            out.set(1, Game_Calendar.currentMonth - tempDate.get(1));
            if (tempDate.get(0) > Game_Calendar.currentDay) {
                out.set(1, out.get(1) - 1);
                out.set(0, Game_Calendar.currentDay + (Game_Calendar.NUM_OF_DAYS_IN_MONTH[tempDate.get(1) - 1] - tempDate.get(0)));
            }
            else {
                out.set(0, Game_Calendar.currentDay - tempDate.get(0));
            }
        }
        else {
            if (out.get(2) > 0) {
                out.set(2, out.get(2) - 1);
            }
            out.set(1, Game_Calendar.currentMonth + (12 - tempDate.get(1)));
            if (tempDate.get(0) > Game_Calendar.currentDay) {
                out.set(1, out.get(1) - 1);
                out.set(0, Game_Calendar.currentDay + (Game_Calendar.NUM_OF_DAYS_IN_MONTH[tempDate.get(1) - 1] - tempDate.get(0)));
            }
            else {
                out.set(0, Game_Calendar.currentDay - tempDate.get(0));
            }
        }
        return out;
    }
    
    protected static final String getDate_ByTurnID(final int nTurnID) {
        if (nTurnID == Game_Calendar.TURN_ID) {
            return getCurrentDate();
        }
        if (nTurnID > Game_Calendar.TURN_ID) {
            List<Integer> tempDate = new ArrayList<Integer>();
            tempDate.add(Game_Calendar.currentDay);
            tempDate.add(Game_Calendar.currentMonth);
            tempDate.add(Game_Calendar.currentYear);
            tempDate.add(Game_Calendar.CURRENT_AGEID);
            tempDate = forwardDays(tempDate, nTurnID - Game_Calendar.TURN_ID);
            return "" + tempDate.get(0) + " " + getMonthName(tempDate.get(1)) + " " + CFG.gameAges.getYear(tempDate.get(2));
        }
        List<Integer> tempDate = new ArrayList<Integer>();
        tempDate.add(Game_Calendar.currentDay);
        tempDate.add(Game_Calendar.currentMonth);
        tempDate.add(Game_Calendar.currentYear);
        tempDate.add(Game_Calendar.CURRENT_AGEID);
        tempDate = backwardsDays(tempDate, Game_Calendar.TURN_ID - nTurnID);
        return "" + tempDate.get(0) + " " + getMonthName(tempDate.get(1)) + " " + CFG.gameAges.getYear(tempDate.get(2));
    }
    
    private static List<Integer> forwardDays(final List<Integer> tempDate, final int nTurns) {
        try {
            for (int i = 0; i < nTurns; ++i) {
                tempDate.set(0, tempDate.get(0) + CFG.gameAges.getAge_TurnDays(tempDate.get(3)));
                while (tempDate.get(0) > Game_Calendar.NUM_OF_DAYS_IN_MONTH[tempDate.get(1) - 1]) {
                    tempDate.set(0, tempDate.get(0) - Game_Calendar.NUM_OF_DAYS_IN_MONTH[tempDate.get(1) - 1]);
                    tempDate.set(1, tempDate.get(1) + 1);
                    if (tempDate.get(1) > 12) {
                        tempDate.set(1, 1);
                        tempDate.set(2, tempDate.get(2) + 1);
                        tempDate.set(3, CFG.gameAges.getAgeOfYear(tempDate.get(2)));
                    }
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            tempDate.set(1, 1);
        }
        return tempDate;
    }
    
    private static List<Integer> backwardsDays(final List<Integer> tempDate, final int nTurns) {
        try {
            for (int i = 0; i < nTurns; ++i) {
                int nMinDays = CFG.gameAges.getAge_TurnDays(tempDate.get(3));
                while (nMinDays > 0) {
                    if (nMinDays < tempDate.get(0)) {
                        tempDate.set(0, tempDate.get(0) - nMinDays);
                        break;
                    }
                    tempDate.set(1, tempDate.get(1) - 1);
                    if (tempDate.get(1) < 1) {
                        tempDate.set(1, 12);
                        tempDate.set(2, tempDate.get(2) - 1);
                        tempDate.set(3, CFG.gameAges.getAgeOfYear(tempDate.get(2)));
                    }
                    nMinDays -= tempDate.get(0);
                    tempDate.set(0, Game_Calendar.NUM_OF_DAYS_IN_MONTH[tempDate.get(1) - 1]);
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            tempDate.set(1, 1);
        }
        return tempDate;
    }
    
    protected static void nextDays(final int numOfDays) {
        try {
            Game_Calendar.currentDay += numOfDays;
            while (Game_Calendar.currentDay > Game_Calendar.NUM_OF_DAYS_IN_MONTH[Game_Calendar.currentMonth - 1]) {
                Game_Calendar.currentDay -= Game_Calendar.NUM_OF_DAYS_IN_MONTH[Game_Calendar.currentMonth - 1];
                if (++Game_Calendar.currentMonth > 12) {
                    Game_Calendar.currentMonth = 1;
                    ++Game_Calendar.currentYear;
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            Game_Calendar.currentMonth = 1;
        }
        updateAge();
    }
    
    protected static void minusMonth() {
        try {
            --Game_Calendar.currentMonth;
            if (Game_Calendar.currentMonth < 1) {
                Game_Calendar.currentMonth = 12;
            }
            if (Game_Calendar.currentDay > Game_Calendar.NUM_OF_DAYS_IN_MONTH[Game_Calendar.currentMonth - 1]) {
                Game_Calendar.currentDay = Game_Calendar.NUM_OF_DAYS_IN_MONTH[Game_Calendar.currentMonth - 1];
            }
        }
        catch (IndexOutOfBoundsException ex) {
            Game_Calendar.currentMonth = 1;
        }
    }
    
    protected static void minusMonth_CreateEvent() {
        try {
            final EventsManager eventsManager = CFG.eventsManager;
            --eventsManager.iCreateEvent_Month;
            if (CFG.eventsManager.iCreateEvent_Month < 1) {
                CFG.eventsManager.iCreateEvent_Month = 12;
            }
            if (CFG.eventsManager.iCreateEvent_Day > Game_Calendar.NUM_OF_DAYS_IN_MONTH[CFG.eventsManager.iCreateEvent_Month - 1]) {
                CFG.eventsManager.iCreateEvent_Day = Game_Calendar.NUM_OF_DAYS_IN_MONTH[CFG.eventsManager.iCreateEvent_Month - 1];
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.eventsManager.iCreateEvent_Month = 1;
        }
    }
    
    protected static void plusMonth() {
        try {
            ++Game_Calendar.currentMonth;
            if (Game_Calendar.currentMonth > 12) {
                Game_Calendar.currentMonth = 1;
            }
            if (Game_Calendar.currentDay > Game_Calendar.NUM_OF_DAYS_IN_MONTH[Game_Calendar.currentMonth - 1]) {
                Game_Calendar.currentDay = Game_Calendar.NUM_OF_DAYS_IN_MONTH[Game_Calendar.currentMonth - 1];
            }
        }
        catch (IndexOutOfBoundsException ex) {
            Game_Calendar.currentMonth = 1;
        }
    }
    
    protected static void plusMonth_CreateEvent() {
        try {
            final EventsManager eventsManager = CFG.eventsManager;
            ++eventsManager.iCreateEvent_Month;
            if (CFG.eventsManager.iCreateEvent_Month > 12) {
                CFG.eventsManager.iCreateEvent_Month = 1;
            }
            if (CFG.eventsManager.iCreateEvent_Day > Game_Calendar.NUM_OF_DAYS_IN_MONTH[CFG.eventsManager.iCreateEvent_Month - 1]) {
                CFG.eventsManager.iCreateEvent_Day = Game_Calendar.NUM_OF_DAYS_IN_MONTH[CFG.eventsManager.iCreateEvent_Month - 1];
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.eventsManager.iCreateEvent_Month = 1;
        }
    }
    
    protected static void addYears(final int numOfYears) {
        Game_Calendar.currentYear += numOfYears;
        updateAge();
    }
    
    protected static void updateAge() {
        updateAge(true);
    }
    
    protected static void updateAge(final boolean sendMessages) {
        final int nAgeID = CFG.gameAges.getAgeOfYear(Game_Calendar.currentYear);
        if (sendMessages && Game_Calendar.CURRENT_AGEID != nAgeID) {
            for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Age(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
            }
        }
        Game_Calendar.CURRENT_AGEID = nAgeID;
    }
    
    static {
        Game_Calendar.TURN_ID = 1;
        Game_Calendar.TURNS_SINCE_LAST_WAR = 0;
        Game_Calendar.CURRENT_AGEID = 0;
        Game_Calendar.currentDay = 1;
        Game_Calendar.currentMonth = 1;
        Game_Calendar.currentYear = 2014;
        Game_Calendar.GAME_SPEED = 1.0f;
        Game_Calendar.GAME_SPEED_MIN = 0.5f;
        Game_Calendar.GAME_SPEED_MAX = 2.0f;
        Game_Calendar.AI_AGGRESSIVNESS = 1.25f;
        Game_Calendar.ENABLE_COLONIZATION = true;
        Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = false;
        Game_Calendar.COLONIZATION_TECH_LEVEL = 0.8f;
        NUM_OF_DAYS_IN_MONTH = new int[] { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
    }
}
