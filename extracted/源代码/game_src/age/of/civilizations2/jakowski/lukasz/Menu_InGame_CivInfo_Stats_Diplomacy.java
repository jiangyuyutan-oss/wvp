// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_CivInfo_Stats_Diplomacy extends SliderMenu
{
    protected Menu_InGame_CivInfo_Stats_Diplomacy() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tPosY = 0;
        final List<Integer> tData = new ArrayList<Integer>();
        if (CFG.getActiveCivInfo() > 0) {
            if (CFG.getActiveCivInfo() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                menuElements.add(new Button_Diplomacy_Opinion(CFG.getActiveCivInfo(), (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()), 0, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2 - (Button_Diplomacy.iDiploWidth + CFG.PADDING * 2), CFG.TEXT_HEIGHT + CFG.PADDING * 4, true) {
                    @Override
                    protected void actionElement(final int iID) {
                        if ((int)CFG.game.getCivRelation_OfCivB(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.getActiveCivInfo()) == -100) {
                            final int nWarID = CFG.game.getWarID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.getActiveCivInfo());
                            if (nWarID >= 0 && nWarID < CFG.game.getWarsSize()) {
                                Menu_InGame_WarDetails.WAR_ID = nWarID;
                                CFG.menuManager.rebuildInGame_WarDetails();
                            }
                        }
                    }
                });
                menuElements.add(new Button_Diplomacy_Wiki(CFG.getActiveCivInfo(), CFG.CIV_INFO_MENU_WIDTH - 2 - (Button_Diplomacy.iDiploWidth + CFG.PADDING * 2), tPosY, Button_Diplomacy.iDiploWidth + CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true) {});
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            else {
                menuElements.add(new Button_Diplomacy_Wiki_Civ(CFG.getActiveCivInfo(), (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()), 0, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true) {});
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.getActiveCivInfo() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && !CFG.SPECTATOR_MODE) {
                for (int i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().getImproveRelationsSize(); ++i) {
                    menuElements.add(new Button_Diplomacy_ImprovingRelations(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().getImproveRelation(i).iWithCivID, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().getImproveRelation(i).iNumOfTurns, 0, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true) {
                        @Override
                        protected void actionElement(final int iID) {
                            if (!CFG.SPECTATOR_MODE) {
                                CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Relations_Increase_Ended(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().getImproveRelation(iID - 1).iWithCivID));
                                CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().removeImproveRelations(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), iID - 1);
                                CFG.updateActiveCivInfo_InGame();
                                CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                                CFG.toast.setInView(CFG.langManager.get("Removed"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
                                CFG.menuManager.rebuildInGame_Messages();
                            }
                        }
                    });
                    tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
            if (!CFG.game.getCiv(CFG.getActiveCivInfo()).getControlledByPlayer() && CFG.game.getCiv(CFG.getActiveCivInfo()).getPuppetOfCivID() != CFG.getActiveCivInfo()) {
                menuElements.add(new Button_Diplomacy_LiberityDesire(CFG.game.getCiv(CFG.getActiveCivInfo()).getPuppetOfCivID(), (int)CFG.game.getCiv(CFG.getActiveCivInfo()).getVassalLiberityDesire(), 0, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true) {
                    @Override
                    protected void actionElement(final int iID) {
                        if (CFG.game.getCiv(this.getCurrent()).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                            if (CFG.menuManager.getVisibleInGame_Tribute()) {
                                CFG.menuManager.setVisibleInGame_Tribute(false);
                            }
                            else {
                                CFG.menuManager.rebuildInGame_Tribute();
                            }
                        }
                        else {
                            CFG.toast.setInView(CFG.langManager.get("Lord") + ": " + CFG.game.getCiv(CFG.game.getCiv(this.getCurrent()).getPuppetOfCivID()).getCivName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                        }
                    }
                });
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), i) == -100 && CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                        tData.add(i);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGameWar(Images.diplo_war, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2) {
                    @Override
                    protected void actionElement(final int iID) {
                        final List<Integer> tWars = new ArrayList<Integer>();
                        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                            if (i != CFG.getActiveCivInfo() && (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), i) == -100 && CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                                final int tWarID = CFG.game.getWarID(i, CFG.getActiveCivInfo());
                                boolean added = false;
                                for (int j = 0; j < tWars.size(); ++j) {
                                    if (tWars.get(j) == tWarID) {
                                        added = true;
                                        break;
                                    }
                                }
                                if (!added) {
                                    tWars.add(tWarID);
                                }
                            }
                        }
                        if (tWars.size() > 0) {
                            if (CFG.menuManager.getVisibleInGame_WarDetails()) {
                                int nWarID = 0;
                                for (int k = 0; k < tWars.size(); ++k) {
                                    if (Menu_InGame_WarDetails.WAR_ID == tWars.get(k)) {
                                        nWarID = k + 1;
                                        break;
                                    }
                                }
                                if (nWarID >= tWars.size()) {
                                    CFG.menuManager.setVisibleInGame_WarDetails(false);
                                }
                                else {
                                    Menu_InGame_WarDetails.WAR_ID = tWars.get(nWarID);
                                    CFG.menuManager.rebuildInGame_WarDetails();
                                }
                            }
                            else {
                                Menu_InGame_WarDetails.WAR_ID = tWars.get(0);
                                CFG.menuManager.rebuildInGame_WarDetails();
                            }
                        }
                        else {
                            CFG.menuManager.setVisibleInGame_WarDetails(false);
                        }
                    }
                });
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID() > 0) {
                tData.clear();
                for (int i = 0; i < CFG.game.getAlliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()).getCivilizationsSize(); ++i) {
                    if (CFG.game.getAlliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()).getCivilization(i) != CFG.getActiveCivInfo()) {
                        if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.game.getAlliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()).getCivilization(i))) {
                            tData.add(CFG.game.getAlliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()).getCivilization(i));
                        }
                        else {
                            tData.add(-1);
                        }
                    }
                }
                if (tData.size() > 0) {
                    menuElements.add(new Button_Diplomacy_InGame(Images.diplo_alliance, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2) {
                        @Override
                        protected void actionElement(final int iID) {
                            try {
                                if (CFG.menuManager.getVisible_InGame_Alliance() && Menu_InGame_Alliance.ALLIANCE_ID == CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()) {
                                    CFG.menuManager.setVisible_InGame_Alliance(false);
                                }
                                else {
                                    CFG.menuManager.rebuildInGame_Alliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID());
                                }
                            }
                            catch (IndexOutOfBoundsException ex) {}
                        }
                    });
                    tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getCiv(i).getPuppetOfCivID() == CFG.getActiveCivInfo()) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                        tData.add(i);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_vassal, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getCivTruce(i, CFG.getActiveCivInfo()) > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                        tData.add(i);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_truce, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            final List<Integer> tempOpinions = new ArrayList<Integer>();
            final List<Integer> tempSortedIDs = new ArrayList<Integer>();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.getActiveCivInfo() != j) {
                    tempOpinions.add(j);
                }
            }
            while (tempOpinions.size() > 0) {
                int highestID = 0;
                for (int k = 1; k < tempOpinions.size(); ++k) {
                    if (CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempOpinions.get(highestID)) > CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempOpinions.get(k))) {
                        highestID = k;
                    }
                }
                tempSortedIDs.add(tempOpinions.get(highestID));
                tempOpinions.remove(highestID);
            }
            tData.clear();
            for (int j = tempSortedIDs.size() - 1, l = 0; j >= 0 && l < 6 && CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempSortedIDs.get(j)) >= 25.0f; --j, ++l) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tempSortedIDs.get(j))) {
                    tData.add(tempSortedIDs.get(j));
                }
                else {
                    tData.add(-1);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_heart, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 0; j < CFG.game.getCiv(CFG.getActiveCivInfo()).getHatedCivsSize(); ++j) {
                tData.add(CFG.game.getCiv(CFG.getActiveCivInfo()).getHatedCiv(j).iCivID);
            }
            for (int j = 0; j < 10 && j < tempSortedIDs.size() && CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempSortedIDs.get(j)) <= -25.0f; ++j) {
                boolean addCiv = true;
                for (int z = tData.size() - 1; z >= 0; --z) {
                    if (tData.get(z).equals(tempSortedIDs.get(j))) {
                        addCiv = false;
                        break;
                    }
                }
                if (addCiv) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tempSortedIDs.get(j))) {
                        tData.add(tempSortedIDs.get(j));
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_rivals, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            try {
                tData.clear();
                if (CFG.game.getCiv(CFG.getActiveCivInfo()).getNumOfProvinces() > 0) {
                    for (int m = 0; m < CFG.game.getCiv(CFG.getActiveCivInfo()).getWarReparationsPaysSize(); ++m) {
                        if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.game.getCiv(CFG.getActiveCivInfo()).getWarReparationsPays(m).iFromCivID)) {
                            tData.add(CFG.game.getCiv(CFG.getActiveCivInfo()).getWarReparationsPays(m).iFromCivID);
                        }
                        else {
                            tData.add(-1);
                        }
                    }
                }
                if (tData.size() > 0) {
                    menuElements.add(new Button_Diplomacy_InGame(Images.top_gold2, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                    tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
            catch (IndexOutOfBoundsException ex) {}
            tData.clear();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (j != CFG.getActiveCivInfo() && CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.game.getDefensivePact(j, CFG.getActiveCivInfo()) > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(j)) {
                        tData.add(j);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_defensive_pact, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (j != CFG.getActiveCivInfo() && CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.game.getCivNonAggressionPact(j, CFG.getActiveCivInfo()) > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(j)) {
                        tData.add(j);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_non_aggression, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (j != CFG.getActiveCivInfo() && CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.game.getGuarantee(j, CFG.getActiveCivInfo()) > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(j)) {
                        tData.add(j);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_guarantee_has, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (j != CFG.getActiveCivInfo() && CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.game.getGuarantee(CFG.getActiveCivInfo(), j) > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(j)) {
                        tData.add(j);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_guarantee_gives, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (j != CFG.getActiveCivInfo() && CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.game.getMilitaryAccess(j, CFG.getActiveCivInfo()) > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(j)) {
                        tData.add(j);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_access_has, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (j != CFG.getActiveCivInfo() && CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.game.getMilitaryAccess(CFG.getActiveCivInfo(), j) > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(j)) {
                        tData.add(j);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_access_gives, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 0; j < CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getEmbassyClosedSize(); ++j) {
                if (j != CFG.getActiveCivInfo() && CFG.game.getCiv(CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getEmbassyClosed(j).iCivID).getNumOfProvinces() > 0 && CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getEmbassyClosed(j).iNumOfTurns > 0) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getEmbassyClosed(j).iCivID)) {
                        tData.add(CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getEmbassyClosed(j).iCivID);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_relations_dec, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.getActiveCivInfo() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.SPECTATOR_MODE) {
                tData.clear();
                for (int j = 0; j < CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getImproveRelationsSize(); ++j) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getImproveRelation(j).iWithCivID)) {
                        tData.add(CFG.game.getCiv(CFG.getActiveCivInfo()).getCivilization_Diplomacy_GameData().getImproveRelation(j).iWithCivID);
                    }
                    else {
                        tData.add(-1);
                    }
                }
                if (tData.size() > 0) {
                    menuElements.add(new Button_Diplomacy_InGame(Images.diplo_relations_inc, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                    tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
            tData.clear();
            for (int k2 = 1; k2 < CFG.game.getCivsSize(); ++k2) {
                if (CFG.game.getCiv(k2).getNumOfProvinces() > 0) {
                    int k = 0;
                    while (k < CFG.game.getCiv(k2).getCivilization_Diplomacy_GameData().getImproveRelationsSize()) {
                        if (CFG.getActiveCivInfo() == CFG.game.getCiv(k2).getCivilization_Diplomacy_GameData().getImproveRelation(k).iWithCivID) {
                            if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(k2)) {
                                tData.add(k2);
                                break;
                            }
                            tData.add(-1);
                            break;
                        }
                        else {
                            ++k;
                        }
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_relations, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.game.getCiv(CFG.getActiveCivInfo()).getIsPartOfHolyRomanEmpire()) {
                tData.clear();
                for (int j = 0; j < CFG.game.getCivsSize(); ++j) {
                    if (CFG.game.getCiv(j).getNumOfProvinces() > 0 && j != CFG.getActiveCivInfo() && CFG.game.getCiv(j).getIsPartOfHolyRomanEmpire()) {
                        if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(j)) {
                            tData.add(j);
                        }
                        else {
                            tData.add(-1);
                        }
                    }
                }
                if (tData.size() > 0) {
                    menuElements.add(new Button_Diplomacy_InGame(Images.hre_icon, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2) {
                        @Override
                        protected void actionElement(final int iID) {
                            if (CFG.menuManager.getVisibleInGame_HRE()) {
                                CFG.menuManager.setVisible_InGame_HRE(false);
                            }
                            else {
                                CFG.menuManager.rebuildInGame_HRE();
                            }
                        }
                    });
                    tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
            tData.clear();
            for (int j = CFG.game.getCiv(CFG.getActiveCivInfo()).civGameData.lGifts_Received.size() - 1; j >= 0; --j) {
                if (j != CFG.getActiveCivInfo()) {
                    if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.game.getCiv(CFG.getActiveCivInfo()).civGameData.lGifts_Received.get(j).iFromCivID)) {
                        tData.add(CFG.game.getCiv(CFG.getActiveCivInfo()).civGameData.lGifts_Received.get(j).iFromCivID);
                    }
                    else {
                        tData.add(-1);
                    }
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_gift, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = CFG.game.getCiv(CFG.getActiveCivInfo()).civGameData.lLoansTaken.size() - 1; j >= 0; --j) {
                tData.add(CFG.getActiveCivInfo());
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_loan, tData, 0, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        menuElements.add(new Button_Transparent(0, 0, CFG.CIV_INFO_MENU_WIDTH, (CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2) * 3, true));
        this.initMenu(new SliderMenuTitle(null, CFG.TEXT_HEIGHT + CFG.PADDING * 2, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, Menu_InGame_CivInfo_Stats_Diplomacy.this.getPosX() + iTranslateX, Menu_InGame_CivInfo_Stats_Diplomacy.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() - this.getHeight(), Menu_InGame_CivInfo_Stats_Diplomacy.this.getWidth(), this.getHeight(), true, false);
                CFG.drawRect_InfoBox_Left_Title(oSB, Menu_InGame_CivInfo_Stats_Diplomacy.this.getPosX() + iTranslateX, Menu_InGame_CivInfo_Stats_Diplomacy.this.getPosY() - this.getHeight(), Menu_InGame_CivInfo_Stats_Diplomacy.this.getWidth() - 2, this.getHeight());
                CFG.fontMain.getData().setScale(0.7f);
                CFG.drawTextWithShadow(oSB, this.getText(), nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.7f) / 2 + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f) / 2, CFG.COLOR_TEXT_CIV_INFO_TITLE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, 0, ImageManager.getImage(Images.new_game_top).getHeight() + CFG.PADDING * 4 + (int)(CFG.TEXT_HEIGHT * 0.6f) + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4, CFG.CIV_INFO_MENU_WIDTH, (CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2) * (CFG.isDesktop() ? 4 : 3), menuElements, false, false);
        this.updateLanguage();
        for (int i = 0; i < this.getMenuElementsSize(); ++i) {
            this.getMenuElement(i).setMax(i % 2);
        }
    }
    
    @Override
    protected void updateLanguage() {
        this.getTitle().setText(CFG.langManager.get("Diplomacy"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_InGame_CivInfo.lTime + 175L >= System.currentTimeMillis()) {
            if (Menu_InGame_CivInfo.hideAnimation) {
                iTranslateX -= (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CivInfo.lTime) / 175.0f));
            }
            else {
                iTranslateX += -this.getWidth() + (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CivInfo.lTime) / 175.0f));
            }
            CFG.setRender_3(true);
        }
        else if (Menu_InGame_CivInfo.hideAnimation) {
            super.setVisible(false);
            return;
        }
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth(), this.getHeight() + 2, true, false);
        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(Color.WHITE);
        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_InGame_CivInfo();
    }
    
    @Override
    protected void actionElement(final int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        if (visible) {
            super.setVisible(visible);
        }
    }
}
