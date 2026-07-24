// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.utils.JsonWriter;
import com.badlogic.gdx.utils.Json;
import java.util.ArrayList;
import java.io.OutputStream;
import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;

class SaveManager
{
    protected static boolean saveRequest;
    protected static String saveTag;
    protected static boolean gameCanBeContinued;
    protected static int iTurnsSinceLastSave;
    protected static boolean gameSaved;
    protected static boolean forceShowNextPlayerTurnView;
    
    protected static final void newGame() {
        SaveManager.saveTag = null;
        SaveManager.iTurnsSinceLastSave = 0;
    }
    
    protected static final void trySaveGame() {
        ++SaveManager.iTurnsSinceLastSave;
        if (gameWillBeSavedInThisTurn()) {
            SaveManager.forceShowNextPlayerTurnView = true;
            saveGame();
        }
        else {
            SaveManager.forceShowNextPlayerTurnView = false;
        }
    }
    
    protected static boolean gameWillBeSavedInNextTurn() {
        return (CFG.settingsManager.TURNS_BETWEEN_AUTOSAVE > 0 && CFG.settingsManager.TURNS_BETWEEN_AUTOSAVE <= SaveManager.iTurnsSinceLastSave + 1) || SaveManager.saveRequest;
    }
    
    protected static boolean gameWillBeSavedInThisTurn() {
        return (CFG.settingsManager.TURNS_BETWEEN_AUTOSAVE > 0 && CFG.settingsManager.TURNS_BETWEEN_AUTOSAVE <= SaveManager.iTurnsSinceLastSave) || SaveManager.saveRequest;
    }
    
    protected static final void saveGame() {
        try {
            Gdx.app.log("AoC", "saveGame: BEGIN");
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            boolean firstSaveOfTheGame = false;
            if (!CFG.SPECTATOR_MODE) {
                for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                    if (CFG.game.getPlayer(i).getCivID() > 0) {
                        CFG.serviceRibbon_Manager.saveStatistics_Civ(CFG.game.getPlayer(i).statistics_Civ_GameData);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            if (SaveManager.saveTag == null) {
                SaveManager.saveTag = "" + System.currentTimeMillis() + CFG.extraRandomTag();
                firstSaveOfTheGame = true;
            }
            try {
                FileHandle file;
                if (CFG.readLocalFiles()) {
                    file = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                }
                else {
                    file = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                }
                final String tempTags = file.readString();
                if (tempTags.indexOf(SaveManager.saveTag) < 0) {
                    final FileHandle fileSave = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                    fileSave.writeString(tempTags + SaveManager.saveTag + ";", false);
                }
            }
            catch (GdxRuntimeException ex) {
                final FileHandle fileSave2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                fileSave2.writeString(SaveManager.saveTag + ";", false);
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            try {
                if (CFG.isDesktop()) {
                    final FileHandle fileReadData = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag);
                    if (fileReadData.exists()) {
                        fileReadData.copyTo(Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_BACKUP"));
                    }
                    final FileHandle fileReadData2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + ".json");
                    if (fileReadData2.exists()) {
                        fileReadData2.copyTo(Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + ".json_BACKUP"));
                    }
                }
            }
            catch (NullPointerException ex2) {
                CFG.exceptionStack(ex2);
            }
            catch (GdxRuntimeException ex) {
                CFG.exceptionStack(ex);
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            OutputStream os_1 = null;
            try {
                Save_GameData_1 nSaveData = new Save_GameData_1();
                nSaveData.buildData();
                final FileHandle file2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_1");
                file2.writeBytes(CFG.serialize(nSaveData), false);
                nSaveData = null;
            }
            catch (IOException ex3) {
                CFG.exceptionStack(ex3);
                if (os_1 != null) {
                    try {
                        os_1.close();
                    }
                    catch (Exception ex4) {
                        CFG.exceptionStack(ex4);
                    }
                }
            }
            finally {
                if (os_1 != null) {
                    try {
                        os_1.close();
                    }
                    catch (Exception ex5) {
                        CFG.exceptionStack(ex5);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_1 = null;
            OutputStream os_2 = null;
            try {
                Save_GameData_2 nSaveData2 = new Save_GameData_2();
                nSaveData2.buildData();
                final FileHandle file3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_2X");
                file3.writeBytes(CFG.serialize(nSaveData2), false);
                nSaveData2 = null;
            }
            catch (IOException ex6) {
                CFG.exceptionStack(ex6);
                if (os_2 != null) {
                    try {
                        os_2.close();
                    }
                    catch (Exception ex7) {
                        CFG.exceptionStack(ex7);
                    }
                }
            }
            finally {
                if (os_2 != null) {
                    try {
                        os_2.close();
                    }
                    catch (Exception ex8) {
                        CFG.exceptionStack(ex8);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_2 = null;
            OutputStream os_3 = null;
            try {
                Save_GameData_3 nSaveData3 = new Save_GameData_3();
                nSaveData3.buildData();
                final FileHandle file4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_3");
                file4.writeBytes(CFG.serialize(nSaveData3), false);
                nSaveData3 = null;
            }
            catch (IOException ex9) {
                CFG.exceptionStack(ex9);
                if (os_3 != null) {
                    try {
                        os_3.close();
                    }
                    catch (Exception ex10) {
                        CFG.exceptionStack(ex10);
                    }
                }
            }
            finally {
                if (os_3 != null) {
                    try {
                        os_3.close();
                    }
                    catch (Exception ex11) {
                        CFG.exceptionStack(ex11);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_3 = null;
            OutputStream os_4 = null;
            try {
                Save_GameData_4 nSaveData4 = new Save_GameData_4();
                nSaveData4.buildData();
                final FileHandle file5 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_4");
                file5.writeBytes(CFG.serialize(nSaveData4), false);
                nSaveData4 = null;
            }
            catch (IOException ex12) {
                CFG.exceptionStack(ex12);
                if (os_4 != null) {
                    try {
                        os_4.close();
                    }
                    catch (Exception ex5) {
                        CFG.exceptionStack(ex5);
                    }
                }
            }
            finally {
                if (os_4 != null) {
                    try {
                        os_4.close();
                    }
                    catch (Exception ex13) {
                        CFG.exceptionStack(ex13);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_4 = null;
            OutputStream os_5 = null;
            try {
                Save_GameData_5 nSaveData5 = new Save_GameData_5();
                nSaveData5.buildData();
                final FileHandle file6 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_5");
                file6.writeBytes(CFG.serialize(nSaveData5), false);
                nSaveData5 = null;
            }
            catch (IOException ex14) {
                CFG.exceptionStack(ex14);
                if (os_5 != null) {
                    try {
                        os_5.close();
                    }
                    catch (Exception ex15) {
                        CFG.exceptionStack(ex15);
                    }
                }
            }
            finally {
                if (os_5 != null) {
                    try {
                        os_5.close();
                    }
                    catch (Exception ex16) {
                        CFG.exceptionStack(ex16);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_5 = null;
            OutputStream os_6 = null;
            try {
                Save_GameData_6 nSaveData6 = new Save_GameData_6();
                nSaveData6.buildData();
                final FileHandle file7 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_6");
                file7.writeBytes(CFG.serialize(nSaveData6), false);
                nSaveData6 = null;
            }
            catch (IOException ex17) {
                CFG.exceptionStack(ex17);
                if (os_6 != null) {
                    try {
                        os_6.close();
                    }
                    catch (Exception ex8) {
                        CFG.exceptionStack(ex8);
                    }
                }
            }
            finally {
                if (os_6 != null) {
                    try {
                        os_6.close();
                    }
                    catch (Exception ex18) {
                        CFG.exceptionStack(ex18);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_6 = null;
            OutputStream os_7 = null;
            try {
                Save_GameData_7 nSaveData7 = new Save_GameData_7();
                nSaveData7.buildData();
                final FileHandle file8 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_7");
                file8.writeBytes(CFG.serialize(nSaveData7), false);
                nSaveData7 = null;
            }
            catch (IOException ex19) {
                CFG.exceptionStack(ex19);
                if (os_7 != null) {
                    try {
                        os_7.close();
                    }
                    catch (Exception ex20) {
                        CFG.exceptionStack(ex20);
                    }
                }
            }
            finally {
                if (os_7 != null) {
                    try {
                        os_7.close();
                    }
                    catch (Exception ex21) {
                        CFG.exceptionStack(ex21);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_7 = null;
            OutputStream os_8 = null;
            try {
                Save_GameData_8 nSaveData8 = new Save_GameData_8();
                nSaveData8.buildData();
                final FileHandle file9 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_8");
                file9.writeBytes(CFG.serialize(nSaveData8), false);
                nSaveData8 = null;
            }
            catch (IOException ex22) {
                CFG.exceptionStack(ex22);
                if (os_8 != null) {
                    try {
                        os_8.close();
                    }
                    catch (Exception ex11) {
                        CFG.exceptionStack(ex11);
                    }
                }
            }
            finally {
                if (os_8 != null) {
                    try {
                        os_8.close();
                    }
                    catch (Exception ex23) {
                        CFG.exceptionStack(ex23);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_8 = null;
            OutputStream os_9 = null;
            try {
                Save_GameData_9 nSaveData9 = new Save_GameData_9();
                nSaveData9.buildData();
                final FileHandle file10 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_9");
                file10.writeBytes(CFG.serialize(nSaveData9), false);
                nSaveData9 = null;
            }
            catch (IOException ex24) {
                CFG.exceptionStack(ex24);
                if (os_9 != null) {
                    try {
                        os_9.close();
                    }
                    catch (Exception ex25) {
                        CFG.exceptionStack(ex25);
                    }
                }
            }
            finally {
                if (os_9 != null) {
                    try {
                        os_9.close();
                    }
                    catch (Exception ex26) {
                        CFG.exceptionStack(ex26);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_9 = null;
            OutputStream os_10 = null;
            try {
                Save_GameData_10 nSaveData10 = new Save_GameData_10();
                nSaveData10.buildData();
                final FileHandle file11 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_10");
                file11.writeBytes(CFG.serialize(nSaveData10), false);
                nSaveData10 = null;
            }
            catch (IOException ex27) {
                CFG.exceptionStack(ex27);
                if (os_10 != null) {
                    try {
                        os_10.close();
                    }
                    catch (Exception ex13) {
                        CFG.exceptionStack(ex13);
                    }
                }
            }
            finally {
                if (os_10 != null) {
                    try {
                        os_10.close();
                    }
                    catch (Exception ex28) {
                        CFG.exceptionStack(ex28);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            os_10 = null;
            OutputStream os_11 = null;
            try {
                Save_GameData_11 nSaveData11 = new Save_GameData_11();
                nSaveData11.buildData();
                final FileHandle file12 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_11");
                file12.writeBytes(CFG.serialize(nSaveData11), false);
                nSaveData11 = null;
            }
            catch (IOException ex29) {
                CFG.exceptionStack(ex29);
                if (os_11 != null) {
                    try {
                        os_11.close();
                    }
                    catch (Exception ex30) {
                        CFG.exceptionStack(ex30);
                    }
                }
            }
            finally {
                if (os_11 != null) {
                    try {
                        os_11.close();
                    }
                    catch (Exception ex31) {
                        CFG.exceptionStack(ex31);
                    }
                }
            }
            os_11 = null;
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os8 = null;
            try {
                final Save_GameData2 nSaveData12 = new Save_GameData2();
                nSaveData12.buildData();
                final FileHandle file13 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_2");
                file13.writeBytes(CFG.serialize(nSaveData12), false);
            }
            catch (IOException ex32) {
                CFG.exceptionStack(ex32);
                if (os8 != null) {
                    try {
                        os8.close();
                    }
                    catch (Exception ex16) {
                        CFG.exceptionStack(ex16);
                    }
                }
            }
            finally {
                if (os8 != null) {
                    try {
                        os8.close();
                    }
                    catch (Exception ex33) {
                        CFG.exceptionStack(ex33);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            saveSave_Info();
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            if (firstSaveOfTheGame) {
                final OutputStream os9 = null;
                try {
                    final FileHandle file14 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + SaveManager.saveTag + "_O");
                    file14.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseOwnersGameData), false);
                }
                catch (IOException ex34) {
                    CFG.exceptionStack(ex34);
                    if (os9 != null) {
                        try {
                            os9.close();
                        }
                        catch (Exception ex35) {
                            CFG.exceptionStack(ex35);
                        }
                    }
                }
                finally {
                    if (os9 != null) {
                        try {
                            os9.close();
                        }
                        catch (Exception ex36) {
                            CFG.exceptionStack(ex36);
                        }
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os10 = null;
            try {
                final FileHandle file15 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + SaveManager.saveTag + "_T");
                file15.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseGameData), false);
            }
            catch (IOException ex34) {
                CFG.exceptionStack(ex34);
                if (os10 != null) {
                    try {
                        os10.close();
                    }
                    catch (Exception ex35) {
                        CFG.exceptionStack(ex35);
                    }
                }
            }
            finally {
                if (os10 != null) {
                    try {
                        os10.close();
                    }
                    catch (Exception ex37) {
                        CFG.exceptionStack(ex37);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os11 = null;
            try {
                final FileHandle file16 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + SaveManager.saveTag + "_S");
                file16.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseStatsGD), false);
            }
            catch (IOException ex38) {
                CFG.exceptionStack(ex38);
                if (os11 != null) {
                    try {
                        os11.close();
                    }
                    catch (Exception ex18) {
                        CFG.exceptionStack(ex18);
                    }
                }
            }
            finally {
                if (os11 != null) {
                    try {
                        os11.close();
                    }
                    catch (Exception ex39) {
                        CFG.exceptionStack(ex39);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            int turnSavesID = 0;
            try {
                FileHandle fileReadData3 = null;
                if (CFG.readLocalFiles()) {
                    fileReadData3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                else {
                    fileReadData3 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                final String tRead = fileReadData3.readString();
                turnSavesID = Integer.parseInt(tRead) + 1;
                final FileHandle fileSave3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                fileSave3.writeString("" + turnSavesID, false);
            }
            catch (GdxRuntimeException ex40) {
                final FileHandle fileSave4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                fileSave4.writeString("" + turnSavesID, false);
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os12 = null;
            try {
                final FileHandle file17 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + SaveManager.saveTag + "_C" + "_" + turnSavesID);
                file17.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseTurnChanges), false);
                CFG.timelapseManager.timelapseTurnChanges.lTurnChanges.clear();
            }
            catch (IOException ex41) {
                CFG.exceptionStack(ex41);
                if (os12 != null) {
                    try {
                        os12.close();
                    }
                    catch (Exception ex21) {
                        CFG.exceptionStack(ex21);
                    }
                }
            }
            finally {
                if (os12 != null) {
                    try {
                        os12.close();
                    }
                    catch (Exception ex42) {
                        CFG.exceptionStack(ex42);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            SaveManager.saveRequest = false;
            SaveManager.iTurnsSinceLastSave = 0;
            SaveManager.gameSaved = true;
            Gdx.app.log("AoC", "saveGame: END");
            CFG.toast.setInView(CFG.langManager.get("Saved"), CFG.COLOR_TEXT_MODIFIER_POSITIVE);
            CFG.toast.setTimeInView(3000);
            if (CFG.isDesktop() && AoCGame.steamGame != null) {
                AoCGame.steamGame.uploadScore_OnSave();
            }
        }
        catch (OutOfMemoryError ex43) {
            CFG.toast.setInView(CFG.langManager.get("Device is out of RAM memory - Game not saved"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            CFG.toast.setTimeInView(3000);
        }
    }
    
    protected static final void saveGame_OLD() {
        try {
            Gdx.app.log("AoC", "saveGame: BEGIN");
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            boolean firstSaveOfTheGame = false;
            if (!CFG.SPECTATOR_MODE) {
                for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                    if (CFG.game.getPlayer(i).getCivID() > 0) {
                        CFG.serviceRibbon_Manager.saveStatistics_Civ(CFG.game.getPlayer(i).statistics_Civ_GameData);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            if (SaveManager.saveTag == null) {
                SaveManager.saveTag = "" + System.currentTimeMillis() + CFG.extraRandomTag();
                firstSaveOfTheGame = true;
            }
            try {
                FileHandle file;
                if (CFG.readLocalFiles()) {
                    file = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                }
                else {
                    file = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                }
                final String tempTags = file.readString();
                if (tempTags.indexOf(SaveManager.saveTag) < 0) {
                    final FileHandle fileSave = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                    fileSave.writeString(tempTags + SaveManager.saveTag + ";", false);
                }
            }
            catch (GdxRuntimeException ex) {
                final FileHandle fileSave2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                fileSave2.writeString(SaveManager.saveTag + ";", false);
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os = null;
            try {
                final Save_GameData nSaveData = new Save_GameData();
                nSaveData.buildData();
                final FileHandle file2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag);
                file2.writeBytes(CFG.serialize(nSaveData), false);
            }
            catch (IOException ex2) {
                CFG.exceptionStack(ex2);
                if (os != null) {
                    try {
                        os.close();
                    }
                    catch (Exception ex3) {
                        CFG.exceptionStack(ex3);
                    }
                }
            }
            finally {
                if (os != null) {
                    try {
                        os.close();
                    }
                    catch (Exception ex4) {
                        CFG.exceptionStack(ex4);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os2 = null;
            try {
                final Save_GameData2 nSaveData2 = new Save_GameData2();
                nSaveData2.buildData();
                final FileHandle file3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + "_2");
                file3.writeBytes(CFG.serialize(nSaveData2), false);
            }
            catch (IOException ex5) {
                CFG.exceptionStack(ex5);
                if (os2 != null) {
                    try {
                        os2.close();
                    }
                    catch (Exception ex6) {
                        CFG.exceptionStack(ex6);
                    }
                }
            }
            finally {
                if (os2 != null) {
                    try {
                        os2.close();
                    }
                    catch (Exception ex7) {
                        CFG.exceptionStack(ex7);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            saveSave_Info();
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            if (firstSaveOfTheGame) {
                final OutputStream os3 = null;
                try {
                    final FileHandle file4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + SaveManager.saveTag + "_O");
                    file4.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseOwnersGameData), false);
                }
                catch (IOException ex8) {
                    CFG.exceptionStack(ex8);
                    if (os3 != null) {
                        try {
                            os3.close();
                        }
                        catch (Exception ex9) {
                            CFG.exceptionStack(ex9);
                        }
                    }
                }
                finally {
                    if (os3 != null) {
                        try {
                            os3.close();
                        }
                        catch (Exception ex10) {
                            CFG.exceptionStack(ex10);
                        }
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os4 = null;
            try {
                final FileHandle file5 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + SaveManager.saveTag + "_T");
                file5.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseGameData), false);
            }
            catch (IOException ex8) {
                CFG.exceptionStack(ex8);
                if (os4 != null) {
                    try {
                        os4.close();
                    }
                    catch (Exception ex9) {
                        CFG.exceptionStack(ex9);
                    }
                }
            }
            finally {
                if (os4 != null) {
                    try {
                        os4.close();
                    }
                    catch (Exception ex11) {
                        CFG.exceptionStack(ex11);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os5 = null;
            try {
                final FileHandle file6 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + SaveManager.saveTag + "_S");
                file6.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseStatsGD), false);
            }
            catch (IOException ex12) {
                CFG.exceptionStack(ex12);
                if (os5 != null) {
                    try {
                        os5.close();
                    }
                    catch (Exception ex4) {
                        CFG.exceptionStack(ex4);
                    }
                }
            }
            finally {
                if (os5 != null) {
                    try {
                        os5.close();
                    }
                    catch (Exception ex13) {
                        CFG.exceptionStack(ex13);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "...", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            int turnSavesID = 0;
            try {
                FileHandle fileReadData3 = null;
                if (CFG.readLocalFiles()) {
                    fileReadData3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                else {
                    fileReadData3 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                final String tRead = fileReadData3.readString();
                turnSavesID = Integer.parseInt(tRead) + 1;
                final FileHandle fileSave3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                fileSave3.writeString("" + turnSavesID, false);
            }
            catch (GdxRuntimeException ex14) {
                final FileHandle fileSave4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                fileSave4.writeString("" + turnSavesID, false);
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + ".", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            final OutputStream os6 = null;
            try {
                final FileHandle file7 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + SaveManager.saveTag + "_C" + "_" + turnSavesID);
                file7.writeBytes(CFG.serialize(CFG.timelapseManager.timelapseTurnChanges), false);
                CFG.timelapseManager.timelapseTurnChanges.lTurnChanges.clear();
            }
            catch (IOException ex15) {
                CFG.exceptionStack(ex15);
                if (os6 != null) {
                    try {
                        os6.close();
                    }
                    catch (Exception ex7) {
                        CFG.exceptionStack(ex7);
                    }
                }
            }
            finally {
                if (os6 != null) {
                    try {
                        os6.close();
                    }
                    catch (Exception ex16) {
                        CFG.exceptionStack(ex16);
                    }
                }
            }
            CFG.toast.setInView(CFG.langManager.get("Saving") + "..", CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(6000);
            SaveManager.saveRequest = false;
            SaveManager.iTurnsSinceLastSave = 0;
            SaveManager.gameSaved = true;
            Gdx.app.log("AoC", "saveGame: END");
            CFG.toast.setInView(CFG.langManager.get("Saved"), CFG.COLOR_TEXT_MODIFIER_POSITIVE);
            CFG.toast.setTimeInView(3000);
            if (CFG.isDesktop() && AoCGame.steamGame != null) {
                AoCGame.steamGame.uploadScore_OnSave();
            }
        }
        catch (OutOfMemoryError ex17) {
            CFG.toast.setInView(CFG.langManager.get("Device is out of RAM memory - Game not saved"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            CFG.toast.setTimeInView(3000);
        }
    }
    
    private static final void saveSave_Info() {
        final ConfigSaveInfo configData = new ConfigSaveInfo();
        configData.Age_of_Civilizations = "Data";
        ArrayList dataList = new ArrayList();
        dataList = new ArrayList();
        int tNumOfCivs = 0;
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                ++tNumOfCivs;
            }
        }
        final Data_Save_Info nDataTag = new Data_Save_Info();
        nDataTag.Civs = tNumOfCivs;
        nDataTag.GameDate = Game_Calendar.getCurrentDate();
        nDataTag.Turn = Game_Calendar.TURN_ID;
        nDataTag.PLAYER_TAG = CFG.game.getCiv(CFG.game.getPlayer(0).getCivID()).getCivTag();
        dataList.add(nDataTag);
        configData.Data_Save_Info = dataList;
        final Json jsonSave = new Json();
        jsonSave.setOutputType(JsonWriter.OutputType.json);
        jsonSave.setElementType(ConfigSaveInfo.class, "Data_Save_Info", Data_Save_Info.class);
        final FileHandle fileSave = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + SaveManager.saveTag + ".json");
        fileSave.writeString(jsonSave.prettyPrint(configData), false);
    }
    
    protected static final void deleteSavedGame(final int i) {
        FileHandle file2;
        if (CFG.readLocalFiles()) {
            file2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
        }
        else {
            file2 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
        }
        final String tempTags = file2.readString();
        final String[] tSplted = tempTags.split(";");
        if (i < tSplted.length) {
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + tSplted[i]).delete();
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + tSplted[i] + ".json").delete();
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + tSplted[i] + "_S").delete();
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + tSplted[i] + "_O").delete();
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + tSplted[i] + "_T").delete();
            int turnSavesID = 0;
            try {
                FileHandle fileReadData3 = null;
                if (CFG.readLocalFiles()) {
                    fileReadData3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                else {
                    fileReadData3 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                final String tRead = fileReadData3.readString();
                turnSavesID = Integer.parseInt(tRead) + 1;
                for (int j = 0; j < turnSavesID; ++j) {
                    try {
                        Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + "TURN/" + tSplted[i] + "_C" + "_" + j).delete();
                    }
                    catch (GdxRuntimeException ex) {}
                }
            }
            catch (GdxRuntimeException ex2) {}
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + "TURN/" + "Age_of_Civilizations").delete();
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/" + "TURN/").delete();
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i] + "/" + "TS/").delete();
            Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[i]).delete();
            String tempTagsNew = "";
            for (int k = 0; k < tSplted.length; ++k) {
                if (i != k) {
                    tempTagsNew = tempTagsNew + tSplted[k] + ";";
                }
            }
            if (tempTagsNew.length() > 0) {
                final FileHandle fileSave = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
                fileSave.writeString(tempTagsNew, false);
            }
            else {
                Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations").delete();
            }
        }
    }
    
    static {
        SaveManager.saveRequest = false;
        SaveManager.gameCanBeContinued = false;
        SaveManager.iTurnsSinceLastSave = 0;
        SaveManager.gameSaved = false;
        SaveManager.forceShowNextPlayerTurnView = false;
    }
    
    protected static class ConfigSaveInfo
    {
        protected String Age_of_Civilizations;
        protected ArrayList Data_Save_Info;
    }
    
    protected static class Data_Save_Info
    {
        protected String PLAYER_TAG;
        protected String GameDate;
        protected int Turn;
        protected int Civs;
    }
}
