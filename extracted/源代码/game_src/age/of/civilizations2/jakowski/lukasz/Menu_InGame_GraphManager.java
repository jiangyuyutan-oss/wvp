// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

class Menu_InGame_GraphManager
{
    protected static int iActiveGraphID;
    
    protected static final void setActiveGraphID(final int nID) {
        if (Menu_InGame_GraphManager.iActiveGraphID != nID) {
            Menu_InGame_GraphManager.iActiveGraphID = nID;
        }
        if (Menu_InGame_GraphManager.iActiveGraphID == 0) {
            final List<Graph_Vertical_Data> tempData = new ArrayList<Graph_Vertical_Data>();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                    tempData.add(new Graph_Vertical_Data(i));
                }
            }
            updateGraph(new Graph_Vertical(Graph_Vertical_Data_Type.NUM_OF_PROVINCES_BY_CONTINENT, CFG.langManager.get("Civilizations"), CFG.langManager.get("Provinces"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempData));
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 1) {
            final List<Graph_Vertical_Data> tempL = new ArrayList<Graph_Vertical_Data>();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                    tempL.add(new Graph_Vertical_Data(i));
                }
            }
            updateGraph(new Graph_Vertical(Graph_Vertical_Data_Type.POPULATION_OF_CIVILIZATIONS, CFG.langManager.get("Civilizations"), CFG.langManager.get("Population"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempL));
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 10) {
            final List<Graph_Vertical_Data> tempL = new ArrayList<Graph_Vertical_Data>();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                    tempL.add(new Graph_Vertical_Data(i));
                }
            }
            updateGraph(new Graph_Vertical(Graph_Vertical_Data_Type.CONQUERED_PROVINCES, CFG.langManager.get("Civilizations"), CFG.langManager.get("ConqueredProvinces"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempL));
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 11) {
            final List<Graph_Vertical_Data> tempL = new ArrayList<Graph_Vertical_Data>();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                    tempL.add(new Graph_Vertical_Data(i));
                }
            }
            updateGraph(new Graph_Vertical(Graph_Vertical_Data_Type.CONSTRUCTED_BUILDINGS, CFG.langManager.get("Civilizations"), CFG.langManager.get("ConstructedBuildings"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempL));
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 13) {
            final List<Graph_Vertical_Data> tempL = new ArrayList<Graph_Vertical_Data>();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                    tempL.add(new Graph_Vertical_Data(i));
                }
            }
            updateGraph(new Graph_Vertical(Graph_Vertical_Data_Type.ECONOMY_OF_CIVILIZATIONS, CFG.langManager.get("Civilizations"), CFG.langManager.get("Economy"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempL));
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 2) {
            final List<Graph_Vertical_Data> tempL = new ArrayList<Graph_Vertical_Data>();
            for (int i = 0; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                    tempL.add(new Graph_Vertical_Data(i));
                }
            }
            updateGraph(new Graph_Vertical(Graph_Vertical_Data_Type.POPULATION_OF_CIVILIZATION_BY_NATIONALITIES, CFG.langManager.get("EthnicGroups"), CFG.langManager.get("EthnicGroups"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempL));
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 3) {
            final List<Graph_Vertical_Data> tempL = new ArrayList<Graph_Vertical_Data>();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i)) {
                    tempL.add(new Graph_Vertical_Data(i));
                }
            }
            updateGraph(new Graph_Vertical(Graph_Vertical_Data_Type.TECHNOLOGY_LEVELS, CFG.langManager.get("Technology"), CFG.langManager.get("Technology"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempL));
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 100) {
            final List<Integer> tempCivs = new ArrayList<Integer>();
            tempCivs.add(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            updateGraph(new Graph(CFG.langManager.get("Turn"), CFG.langManager.get("Income"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempCivs, 1) {
                @Override
                protected void loadData(final int i) {
                    try {
                        if (Menu_InGame_GraphManager.iActiveGraphID == 100) {
                            int nStartTurnID = -1;
                            for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.size(); j < jSize; ++j) {
                                if (CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.get(j).size() > CFG.PLAYER_TURNID) {
                                    nStartTurnID = j;
                                    break;
                                }
                            }
                            final List<Integer> tempPoints = new ArrayList<Integer>();
                            if (nStartTurnID >= 0) {
                                for (int k = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.size(); k < jSize2; ++k) {
                                    tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lPlayers_Income.get(k).get(CFG.PLAYER_TURNID));
                                }
                            }
                            if (tempPoints.size() > 0) {
                                this.lData.set(i, new GraphData(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), tempPoints, nStartTurnID));
                                this.lData.get(i).setDrawData(true);
                                this.updateMoveable();
                                this.buildGraph();
                            }
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(ex);
                        }
                    }
                }
            });
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 111) {
            final List<Integer> tempCivs = new ArrayList<Integer>();
            tempCivs.add(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            updateGraph(new Graph(CFG.langManager.get("Turn"), CFG.langManager.get("Balance"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempCivs, 1) {
                @Override
                protected void loadData(final int i) {
                    try {
                        if (Menu_InGame_GraphManager.iActiveGraphID == 111) {
                            int nStartTurnID = -1;
                            for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.size(); j < jSize; ++j) {
                                if (CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.get(j).size() > CFG.PLAYER_TURNID) {
                                    nStartTurnID = j;
                                    break;
                                }
                            }
                            final List<Integer> tempPoints = new ArrayList<Integer>();
                            if (nStartTurnID >= 0) {
                                for (int k = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.size(); k < jSize2; ++k) {
                                    tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lPlayers_Balance.get(k).get(CFG.PLAYER_TURNID));
                                }
                            }
                            if (tempPoints.size() > 0) {
                                this.lData.set(i, new GraphData(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), tempPoints, nStartTurnID));
                                this.lData.get(i).setDrawData(true);
                                this.updateMoveable();
                                this.buildGraph();
                            }
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(ex);
                        }
                    }
                }
            });
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 102) {
            final List<Integer> tempCivs = new ArrayList<Integer>();
            tempCivs.add(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            updateGraph(new Graph(CFG.langManager.get("Turn"), CFG.langManager.get("MilitaryUpkeep"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempCivs, 1) {
                @Override
                protected void loadData(final int i) {
                    try {
                        if (Menu_InGame_GraphManager.iActiveGraphID == 102) {
                            int nStartTurnID = -1;
                            for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.size(); j < jSize; ++j) {
                                if (CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.get(j).size() > CFG.PLAYER_TURNID) {
                                    nStartTurnID = j;
                                    break;
                                }
                            }
                            final List<Integer> tempPoints = new ArrayList<Integer>();
                            if (nStartTurnID >= 0) {
                                for (int k = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.size(); k < jSize2; ++k) {
                                    tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lPlayers_MilitarySpendings.get(k).get(CFG.PLAYER_TURNID));
                                }
                            }
                            if (tempPoints.size() > 0) {
                                this.lData.set(i, new GraphData(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), tempPoints, nStartTurnID));
                                this.lData.get(i).setDrawData(true);
                                this.updateMoveable();
                                this.buildGraph();
                            }
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {}
                }
            });
        }
        else if (Menu_InGame_GraphManager.iActiveGraphID == 106) {
            final List<Integer> tempCivs = new ArrayList<Integer>();
            tempCivs.add(0);
            tempCivs.add(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            updateGraph(new Graph(CFG.langManager.get("Turn"), CFG.langManager.get("WorldsPopulation"), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosX(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getPosY(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getWidth(), CFG.menuManager.getInGame_FlagActionGraph().getMenuElement(0).getHeight(), true, tempCivs, 2) {
                @Override
                protected void loadData(final int i) {
                    try {
                        if (Menu_InGame_GraphManager.iActiveGraphID == 106) {
                            if (i == 0) {
                                final List<Integer> tempPoints = new ArrayList<Integer>();
                                for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lPopulation.size(); j < jSize; ++j) {
                                    int tempTurnPop = 0;
                                    for (int k = 0; k < CFG.timelapseManager.timelapseStatsGD.lPopulation.get(j).size(); ++k) {
                                        tempTurnPop += CFG.timelapseManager.timelapseStatsGD.lPopulation.get(j).get(k);
                                    }
                                    tempPoints.add(tempTurnPop);
                                }
                                if (tempPoints.size() > 0) {
                                    this.lData.set(i, new GraphData(0, tempPoints, 0));
                                    this.lData.get(i).setDrawData(true);
                                    this.updateMoveable();
                                    this.buildGraph();
                                }
                            }
                            else {
                                int nStartTurnID = -1;
                                for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lPopulation.size(); j < jSize; ++j) {
                                    if (CFG.timelapseManager.timelapseStatsGD.lPopulation.get(j).size() > this.lData.get(i).getCivID()) {
                                        nStartTurnID = j;
                                        break;
                                    }
                                }
                                final List<Integer> tempPoints2 = new ArrayList<Integer>();
                                if (nStartTurnID >= 0) {
                                    for (int l = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lPopulation.size(); l < jSize2; ++l) {
                                        tempPoints2.add(CFG.timelapseManager.timelapseStatsGD.lPopulation.get(l).get(this.lData.get(i).getCivID()));
                                    }
                                }
                                if (tempPoints2.size() > 0) {
                                    this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints2, nStartTurnID));
                                    this.lData.get(i).setDrawData(true);
                                    this.updateMoveable();
                                    this.buildGraph();
                                }
                            }
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {}
                }
            });
        }
    }
    
    private static final void updateGraph(final MenuElement tElem) {
        CFG.menuManager.getInGame_FlagActionGraph().setMenuElement(0, tElem);
        CFG.menuManager.getInGame_FlagActionGraph().updateMenuElements_IsInView();
    }
    
    static {
        Menu_InGame_GraphManager.iActiveGraphID = 0;
    }
}
