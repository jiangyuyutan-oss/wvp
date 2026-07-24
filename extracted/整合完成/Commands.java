// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.Random;
import com.badlogic.gdx.Gdx;
import java.util.List;

class Commands
{
    protected static final int CONSOLE_LIMIT = 650;
    protected static List<String> sConsole;
    protected static List<Point_XY> lShit;
    protected static long lShitTime;
    
    protected static final void addMessage(final String nMess) {
        Commands.sConsole.add(nMess);
        if (Commands.sConsole.size() > 650) {
            Commands.sConsole.remove(0);
        }
    }
    
    protected static final void execute(final String nCommand) {
        if (nCommand.length() == 0) {
            return;
        }
        addMessage("");
        addMessage("#" + nCommand);
        final String[] tempCommand = nCommand.toLowerCase().split(" ");
        try {
            if (tempCommand.length > 0) {
                if (tempCommand[0].equals("console")) {
                    CFG.menuManager.setVisible_InGame_FlagAction_Console(!CFG.menuManager.getVisible_InGame_FlagAction_Console());
                    if (CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
                        CFG.toast.setInView("Hello");
                    }
                    return;
                }
                if (tempCommand[0].equals("info")) {
                    addMessage("FramesPerSecond: " + Gdx.graphics.getFramesPerSecond());
                    addMessage("Width: " + Gdx.graphics.getWidth());
                    addMessage("Height: " + Gdx.graphics.getHeight());
                    addMessage("PpiX: " + Gdx.graphics.getPpiX());
                    addMessage("PpiY: " + Gdx.graphics.getPpiY());
                    addMessage("Density: " + Gdx.graphics.getDensity());
                    addMessage("XHDPI: " + CFG.XHDPI);
                    addMessage("XXHDPI: " + CFG.XXHDPI);
                    addMessage("XXXHDPI: " + CFG.XXXHDPI);
                    addMessage("XXXXHDPI: " + CFG.XXXXHDPI);
                    return;
                }
                if (tempCommand[0].equals("debug")) {
                    CFG.DEBUG_MODE = !CFG.DEBUG_MODE;
                    addMessage(CFG.langManager.get(CFG.langManager.get("DEBUG") + ": " + (CFG.DEBUG_MODE ? CFG.langManager.get("Enabled") : CFG.langManager.get("Disabled"))));
                    CFG.toast.setInView(CFG.langManager.get(CFG.langManager.get("DEBUG") + ": " + (CFG.DEBUG_MODE ? CFG.langManager.get("Enabled") : CFG.langManager.get("Disabled"))));
                    return;
                }
                if (tempCommand[0].equals("neutral")) {
                    for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                        if (CFG.game.getProvince(i).getWasteland() < 0 && CFG.game.getProvince(i).getCivID() == 0 && !CFG.game.getProvince(i).getSeaProvince()) {
                            CFG.game.setActiveProvinceID(i);
                            CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
                            break;
                        }
                    }
                    return;
                }
                if (tempCommand[0].equals("center")) {
                    if (tempCommand.length > 1) {
                        try {
                            final int tempID = Integer.parseInt(tempCommand[1]);
                            if (tempID < CFG.game.getProvincesSize()) {
                                CFG.map.getMapCoordinates().centerToProvinceID(tempID);
                                CFG.game.setActiveProvinceID(tempID);
                                CFG.toast.setInView(CFG.game.getProvince(tempID).getName());
                            }
                            else {
                                IllegalCommand();
                            }
                            return;
                        }
                        catch (IllegalArgumentException ex) {
                            IllegalCommand();
                            return;
                        }
                        catch (IndexOutOfBoundsException ex2) {
                            IllegalCommand();
                            return;
                        }
                    }
                    CFG.map.getMapScroll().stopScrollingTheMap();
                    CFG.map.getMapScale().setCurrentScale(Map_Scale.MINSCALE);
                    CFG.map.getMapCoordinates().setNewPosX(-(int)(CFG.map.getMapBG().getWidth() / 2 - CFG.GAME_WIDTH / Map_Scale.MINSCALE / 2.0f));
                    CFG.map.getMapCoordinates().setNewPosY(-(int)(CFG.map.getMapBG().getHeight() / 2 - CFG.GAME_HEIGHT / Map_Scale.MINSCALE / 2.0f));
                    return;
                }
                if (tempCommand[0].equals("centerciv")) {
                    if (tempCommand.length > 1) {
                        try {
                            final int tempID = Integer.parseInt(tempCommand[1]);
                            if (tempID < CFG.game.getCivsSize() && tempID > 0) {
                                CFG.map.getMapCoordinates().centerToCivilizationBox(tempID, true);
                                CFG.toast.setInView(CFG.game.getCiv(tempID).getCivName());
                            }
                        }
                        catch (IllegalArgumentException ex) {
                            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                                if (tempCommand[1].equals(CFG.game.getCiv(j).getCivName()) || tempCommand[1].equals(CFG.game.getCiv(j).getCivTag())) {
                                    CFG.map.getMapCoordinates().centerToCivilizationBox(j, true);
                                    CFG.toast.setInView(CFG.game.getCiv(j).getCivName());
                                    return;
                                }
                            }
                            IllegalCommand();
                        }
                        catch (IndexOutOfBoundsException ex2) {
                            IllegalCommand();
                        }
                    }
                    else {
                        IllegalCommand();
                    }
                    return;
                }
                if (tempCommand[0].equals("scale")) {
                    if (tempCommand.length > 1) {
                        try {
                            tempCommand[1] = tempCommand[1].replace(',', '.');
                            final float tempS = Float.parseFloat(tempCommand[1]);
                            CFG.map.getMapScale().setCurrentScale(tempS);
                            return;
                        }
                        catch (IllegalArgumentException ex) {
                            IllegalCommand();
                            return;
                        }
                    }
                    CFG.map.getMapScale().setCurrentScale(1.0f);
                    return;
                }
                if (tempCommand[0].equals("close") || tempCommand[0].equals("bye")) {
                    if (CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
                        CFG.menuManager.setVisible_InGame_FlagAction_Console(false);
                    }
                    CFG.menuManager.getKeyboard().setVisible(false);
                    return;
                }
                if (tempCommand[0].equals("fps")) {
                    AoCGame.drawFPS = !AoCGame.drawFPS;
                    return;
                }
                if (tempCommand[0].equals("hi") || tempCommand[0].equals("hello")) {
                    if (!CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
                        CFG.menuManager.setVisible_InGame_FlagAction_Console(true);
                    }
                    CFG.toast.setInView(CFG.langManager.get("Hello") + "!");
                    addMessage(CFG.langManager.get("Hello") + "!");
                    return;
                }
                if (tempCommand[0].equals("spin") || tempCommand[0].equals("iss") || tempCommand[0].equals("wheee") || tempCommand[0].equals("whee")) {
                    CFG.map.getMapScroll().setScrollPos(125000, 10);
                    CFG.map.getMapScroll().setScrollPos(10, 10);
                    CFG.menuManager.getKeyboard().setVisible(false);
                    CFG.menuManager.setVisible_InGame_FlagAction(false);
                    CFG.map.getMapScroll().startScrollingTheMap();
                    CFG.toast.setInView(CFG.langManager.get("Wheee") + "!");
                    addMessage(CFG.langManager.get("Wheee") + "!");
                    return;
                }
                if (tempCommand[0].equals("help") || tempCommand[0].equals("commands")) {
                    if (!CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
                        CFG.menuManager.setVisible_InGame_FlagAction_Console(true);
                    }
                    CFG.toast.setInView(CFG.langManager.get("Help"));
                    addMessage("#" + CFG.sVERSION + ": " + "1.01415_ELA");
                    addMessage("");
                    addMessage("console");
                    addMessage("close");
                    addMessage("civ");
                    addMessage("civs");
                    addMessage("province");
                    addMessage("center X");
                    addMessage("centerciv X");
                    addMessage("scale X");
                    return;
                }
                if (tempCommand[0].equals("party") || tempCommand[0].equals("fuck") || tempCommand[0].equals("fuk") || tempCommand[0].equals("flags")) {
                    if (!CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
                        CFG.menuManager.setVisible_InGame_FlagAction_Console(true);
                    }
                    final Random oR = new Random();
                    Commands.lShit.clear();
                    for (int j = 0; j < CFG.GAME_WIDTH + CFG.GAME_HEIGHT; ++j) {
                        Commands.lShit.add(new Point_XY(oR.nextInt(CFG.GAME_WIDTH), oR.nextInt(CFG.GAME_HEIGHT)));
                    }
                    Commands.lShitTime = System.currentTimeMillis();
                    CFG.toast.setInView(CFG.langManager.get("clear"));
                    CFG.menuManager.getKeyboard().setVisible(false);
                    return;
                }
                if (CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
                    if (tempCommand[0].equals("clear")) {
                        Commands.sConsole.clear();
                        Commands.lShit.clear();
                        return;
                    }
                    if (tempCommand[0].equals("Drew Durnil") || tempCommand[0].equals("drew durnil") || tempCommand[0].equals("drewdurnil") || tempCommand[0].equals("drew") || tempCommand[0].equals("Drew") || tempCommand[0].equals("Durnil") || tempCommand[0].equals("durnil") || tempCommand[0].equals("observe") || tempCommand[0].equals("noob") || tempCommand[0].equals("Spectator") || tempCommand[0].equals("spectator")) {
                        CFG.toast.setInView("Games -> New Game -> Options -> Spectactor Mode");
                        CFG.toast.setTimeInView(4500);
                        addMessage("Games -> New Game -> Options -> Spectator Mode");
                        return;
                    }
                    if (tempCommand[0].equals("civs") || tempCommand[0].equals("tags")) {
                        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                            addMessage("CIV ID: " + i + ", TAG: " + CFG.game.getCiv(i).getCivTag() + ", " + CFG.game.getCiv(i).getCivName());
                        }
                        return;
                    }
                    if (tempCommand[0].equals("civ")) {
                        if (CFG.game.getActiveProvinceID() >= 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0) {
                            addMessage("CIV ID: " + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() + ", TAG: " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivTag() + ", " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName());
                        }
                        else {
                            IllegalCommand();
                            CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                            addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                            addMessage("");
                        }
                        return;
                    }
                    if (tempCommand[0].equals("province")) {
                        if (CFG.game.getActiveProvinceID() >= 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0) {
                            addMessage("PROVINCE ID: " + CFG.game.getActiveProvinceID() + ", CIV TAG" + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivTag());
                            addMessage("POPULATION: " + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getPopulation() + ", ECONOMY" + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy());
                        }
                        else {
                            IllegalCommand();
                            CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                            addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                            addMessage("");
                        }
                        return;
                    }
                    if (tempCommand[0].equals("showids")) {
                        CFG.game.buildDrawArmy_ShowIDs();
                        CFG.toast.setInView("showarmy");
                        CFG.toast.setTimeInView(4500);
                        addMessage(CFG.langManager.get("Disable") + ": showarmy");
                        return;
                    }
                    if (tempCommand[0].equals("showarmy")) {
                        CFG.game.buildDrawArmy();
                        return;
                    }
                    if (!CFG.SPECTATOR_MODE && tempCommand[0].equals("addplayer")) {
                        if (CFG.game.getActiveProvinceID() >= 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() > 0 && !CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getControlledByPlayer()) {
                            if (CFG.SPECTATOR_MODE) {
                                CFG.SPECTATOR_MODE = false;
                                if (CFG.game.getPlayersSize() == 1) {
                                    CFG.game.removePlayer(0);
                                }
                            }
                            CFG.game.addPlayer(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                            CFG.gameAction.buildFogOfWar(CFG.game.getPlayersSize() - 1);
                            if (CFG.FOG_OF_WAR == 2) {
                                CFG.game.getPlayer(CFG.game.getPlayersSize() - 1).buildMetProvincesAndCivs();
                            }
                            CFG.game.getPlayer(CFG.game.getPlayersSize() - 1).loadPlayersFlag();
                            addMessage(CFG.langManager.get("Added") + ": " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName());
                            return;
                        }
                        IllegalCommand();
                        CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                        addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                        addMessage("");
                    }
                    else {
                        if (tempCommand[0].equals("addciv")) {
                            if (tempCommand.length > 1) {
                                if (CFG.game.getActiveProvinceID() >= 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getIsCapital()) {
                                    for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                                        if (CFG.game.getCiv(i).getCivTag().equals(tempCommand[1])) {
                                            IllegalCommand();
                                            addMessage(CFG.game.getCiv(i).getCivName() + ": IS IN THE GAME");
                                            addMessage("");
                                            return;
                                        }
                                    }
                                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateArmy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(0), 0);
                                    CFG.game.createScenarioAddCivilization(tempCommand[1], CFG.game.getActiveProvinceID(), false, true, true);
                                    if (CFG.FOG_OF_WAR == 2) {
                                        for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                                            CFG.game.getPlayer(i).addMetCivilization(true);
                                        }
                                    }
                                    final int tempPop = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getPopulation();
                                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().clearData();
                                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), tempPop);
                                    CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setMoney(100L);
                                    CFG.gameAction.updateCivsMovementPoints(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                                    CFG.gameAction.updateCivsDiplomacyPoints(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                                    CFG.gameAction.buildRank_Score(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                                    final int tActiveProvince = CFG.game.getActiveProvinceID();
                                    CFG.game.setActiveProvinceID(-1);
                                    CFG.game.setActiveProvinceID(tActiveProvince);
                                    addMessage(CFG.langManager.get("Added") + ": " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName());
                                }
                                else {
                                    IllegalCommand();
                                    CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                    addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                    addMessage("");
                                }
                            }
                            else {
                                IllegalCommand();
                            }
                            return;
                        }
                        if (tempCommand[0].equals("technology")) {
                            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                                if (tempCommand.length > 1) {
                                    try {
                                        int tempTech = Integer.parseInt(tempCommand[1]);
                                        if (tempTech > 100) {
                                            tempTech = 100;
                                        }
                                        else if (tempTech < 1) {
                                            tempTech = 1;
                                        }
                                        CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setTechnologyLevel(tempTech / 100.0f);
                                        addMessage(cheatMess() + CFG.langManager.get("Technology") + ": " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getTechnologyLevel() + ", " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName());
                                        addMessage("");
                                        final int tActiveProvince = CFG.game.getActiveProvinceID();
                                        CFG.game.setActiveProvinceID(-1);
                                        CFG.game.setActiveProvinceID(tActiveProvince);
                                        CFG.toast.setInView(cheatMess() + CFG.langManager.get("Technology"));
                                    }
                                    catch (IllegalArgumentException ex) {
                                        IllegalCommand();
                                    }
                                }
                                else {
                                    IllegalCommand();
                                }
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("population")) {
                            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), 750 + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getPopulationOfCivID(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()));
                                addMessage(cheatMess() + CFG.langManager.get("Population") + ": +" + 750);
                                addMessage("");
                                final int tActiveProvince2 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince2);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Population"));
                                if (CFG.menuManager.getVisibleInGame_CensusOfProvince()) {
                                    CFG.menuManager.rebuildInGame_CensusOfProvince(CFG.game.getActiveProvinceID());
                                }
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("armyset") || tempCommand[0].equals("setarmy")) {
                            final int tArmy = Integer.parseInt(tempCommand[1]);
                            if (tArmy >= 0 && CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                                CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setNumOfUnits(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getNumOfUnits() - CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy(0));
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateArmy(tArmy);
                                CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setNumOfUnits(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getNumOfUnits() + tArmy);
                                addMessage(cheatMess() + CFG.langManager.get("Army") + ": " + tArmy);
                                addMessage("");
                                final int tActiveProvince = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Army"));
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("noliberity")) {
                            CFG.NO_LIBERITY = !CFG.NO_LIBERITY;
                            addMessage(cheatMess() + CFG.langManager.get("Liberation") + ": " + (CFG.NO_LIBERITY ? CFG.langManager.get("Disabled") : CFG.langManager.get("Enabled")));
                            addMessage("");
                            CFG.toast.setInView(cheatMess() + CFG.langManager.get("Liberation") + ": " + (CFG.NO_LIBERITY ? CFG.langManager.get("Disabled") : CFG.langManager.get("Enabled")));
                            return;
                        }
                        if (tempCommand[0].equals("id")) {
                            if (CFG.game.getActiveProvinceID() >= 0) {
                                addMessage(cheatMess() + CFG.langManager.get("Province") + ": " + CFG.game.getActiveProvinceID());
                                addMessage(cheatMess() + CFG.langManager.get("Civilization") + ": " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName() + ": " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivID());
                                addMessage("");
                                final int tActiveProvince2 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince2);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("War"));
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("war")) {
                            final int civA = Integer.parseInt(tempCommand[1]);
                            final int civB = Integer.parseInt(tempCommand[2]);
                            if (civA >= 0 && civB >= 0 && CFG.game.getCiv(civA).getNumOfProvinces() > 0 && CFG.game.getCiv(civB).getNumOfProvinces() > 0) {
                                CFG.game.declareWar(civA, civB, true);
                                addMessage(cheatMess() + CFG.langManager.get("War") + ": " + CFG.game.getCiv(civA).getCivName() + " -> " + CFG.game.getCiv(civB).getCivName());
                                addMessage("");
                                final int tActiveProvince3 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince3);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("War"));
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("Error"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("Error")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("peace")) {
                            final int civA = Integer.parseInt(tempCommand[1]);
                            final int civB = Integer.parseInt(tempCommand[2]);
                            if (civA >= 0 && civB >= 0 && CFG.game.getCivsAtWar(civA, civB)) {
                                CFG.game.getCiv(civB).civGameData.civilization_Diplomacy_GameData.messageBox.addMessage(new Message_WeCanSignPeace(civA));
                                addMessage(cheatMess() + CFG.langManager.get("Added") + ": " + CFG.game.getCiv(civA).getCivName() + " -> " + CFG.game.getCiv(civB).getCivName());
                                addMessage("");
                                final int tActiveProvince3 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince3);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Added"));
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("Error"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("Error")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("buildport")) {
                            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfPort() >= 0) {
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfPort(1);
                                addMessage(cheatMess() + "Port built");
                                addMessage("");
                                final int tActiveProvince2 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince2);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Port built"));
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("buildfort")) {
                            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0) {
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfFort(1);
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateDrawArmy();
                                addMessage(cheatMess() + "Fort built");
                                addMessage("");
                                final int tActiveProvince2 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince2);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Fort built"));
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("buildtower")) {
                            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0) {
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfWatchTower(1);
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateDrawArmy();
                                addMessage(cheatMess() + "Tower built");
                                addMessage("");
                                final int tActiveProvince2 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince2);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Tower built"));
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("economy")) {
                            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).setEconomy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() + 600);
                                addMessage(cheatMess() + CFG.langManager.get("Economy") + ": +" + 600);
                                addMessage("");
                                final int tActiveProvince2 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince2);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Economy"));
                                if (CFG.menuManager.getVisibleInGame_CensusOfProvince()) {
                                    CFG.menuManager.rebuildInGame_CensusOfProvince(CFG.game.getActiveProvinceID());
                                }
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("army")) {
                            if (CFG.game.getActiveProvinceID() >= 0) {
                                CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateArmy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(CFG.activeCivilizationArmyID), CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy(CFG.activeCivilizationArmyID) + 300);
                                addMessage(cheatMess() + CFG.langManager.get("Army") + ": +" + 300);
                                addMessage("");
                                final int tActiveProvince2 = CFG.game.getActiveProvinceID();
                                CFG.game.setActiveProvinceID(-1);
                                CFG.game.setActiveProvinceID(tActiveProvince2);
                                CFG.toast.setInView(cheatMess() + CFG.langManager.get("Army"));
                                if (CFG.menuManager.getVisibleInGame_CensusOfProvince()) {
                                    CFG.menuManager.rebuildInGame_CensusOfProvince(CFG.game.getActiveProvinceID());
                                }
                            }
                            else {
                                IllegalCommand();
                                CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                                addMessage(CFG.langManager.get(CFG.langManager.get("ChooseAProvince")));
                                addMessage("");
                            }
                            return;
                        }
                        if (tempCommand[0].equals("money")) {
                            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setMoney(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() + 450L);
                            addMessage(cheatMess() + CFG.langManager.get("Money") + ": +" + 450);
                            addMessage("");
                            CFG.toast.setInView(cheatMess() + CFG.langManager.get("Money"));
                            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                            return;
                        }
                        if (tempCommand[0].equals("movement")) {
                            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setMovePoints(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).COST_OF_MOVE / 2);
                            addMessage(cheatMess() + CFG.langManager.get("MovementPoints") + ": +" + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).COST_OF_MOVE / 2);
                            addMessage("");
                            CFG.toast.setInView(cheatMess() + CFG.langManager.get("movement"));
                            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                            return;
                        }
                        if (tempCommand[0].equals("diplomacy")) {
                            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setDiplomacyPoints(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getDiplomacyPoints() + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).COST_OF_MOVE * 3 / 4);
                            addMessage(cheatMess() + CFG.langManager.get("DiplomacyPoints") + ": +" + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).COST_OF_MOVE * 3 / 4 / 10.0f);
                            addMessage("");
                            CFG.toast.setInView(cheatMess() + CFG.langManager.get("diplomacy"));
                            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                            return;
                        }
                        if (tempCommand[0].equals("nuclearweapon")) {
                            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setNuclearWeapons(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNuclearWeapons() + 500);
                            Commands.addMessage(Commands.cheatMess() + CFG.langManager.get("NuclearWeapon") + ": +" + 500);
                            Commands.addMessage("");
                            CFG.toast.setInView(Commands.cheatMess() + CFG.langManager.get("nuclearweapon"));
                            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                            return;
                        }
                        if (tempCommand[0].equals("setnuclearweapon")) {
                            CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setNuclearWeapons(Integer.parseInt(tempCommand[1]));
                            Commands.addMessage(Commands.cheatMess() + CFG.langManager.get("NuclearWeapon") + ": " + tempCommand[1]);
                            Commands.addMessage("");
                            CFG.toast.setInView(Commands.cheatMess() + CFG.langManager.get("nuclearweapon"));
                            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                            return;
                        }
                        if (tempCommand[0].equals("nuclearinfo")) {
                            Commands.addMessage(Commands.cheatMess() + "NuclearWeapon: " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getNuclearWeapons() + " Gold: " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getMoney() + " MovePoints: " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getMovePoints());
                            Commands.addMessage("");
                            CFG.toast.setInView(Commands.cheatMess() + CFG.langManager.get("nuclearweapon"));
                            return;
                        }
                        if (tempCommand[0].equals("reloadprovince")) {
                            try {
                                final int tempID = Integer.parseInt(tempCommand[1]);
                                if (tempID < CFG.game.getProvincesSize()) {
                                    Editor_NeighboringProvinces.updateProvince(tempID);
                                    CFG.game.setActiveProvinceID(tempID);
                                    CFG.toast.setInView(CFG.game.getProvince(tempID).getName());
                                }
                                else {
                                    IllegalCommand();
                                }
                            }
                            catch (IllegalArgumentException ex) {
                                IllegalCommand();
                            }
                            catch (IndexOutOfBoundsException ex2) {
                                IllegalCommand();
                            }
                            return;
                        }
                    }
                }
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            CFG.exceptionStack(ex2);
        }
        catch (NumberFormatException ex3) {
            CFG.exceptionStack(ex3);
        }
        catch (IllegalArgumentException ex) {
            CFG.exceptionStack(ex);
        }
        IllegalCommand();
    }
    
    private static final String cheatMess() {
        return "[" + CFG.langManager.get("Cheat") + "] ";
    }
    
    private static final void IllegalCommand() {
        addMessage("# -- " + CFG.langManager.get("UnknownCommand"));
        CFG.toast.setInView("# -- " + CFG.langManager.get("UnknownCommand"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
        addMessage("");
    }
    
    static {
        Commands.sConsole = new ArrayList<String>();
        Commands.lShit = new ArrayList<Point_XY>();
        Commands.lShitTime = 0L;
    }
}
