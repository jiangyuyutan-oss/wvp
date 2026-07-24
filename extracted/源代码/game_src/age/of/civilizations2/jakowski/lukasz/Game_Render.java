// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class Game_Render
{
    protected static boolean DISABLE_CIVS_NAMES;
    protected static boolean DISABLE_CITIES;
    protected static boolean drawCivNamesInCreateNewGame;
    private static Renderer oRenderer;
    protected static DrawMoveUnits oDrawMoveUnits;
    protected static float DISABLE_INNER_BORDERS;
    protected static float DISABLE_SEA_ARMIES;
    protected static float CIV_NAMES_START_DRAWING_NAMES_MAP_SCALE;
    protected static float CIVILIZATION_NAMES_ALPHA;
    private static long CIVILIZATIONS_NAMES_TIME;
    private static Renderer_CivRegionNames oRenderer_CivRegionNames;
    private static List<Integer> lRegions_Civs;
    private static List<List<Integer>> lRegions_Civs_RegionsID;
    
    private static final void updateRegionsInView() {
        if (Game_Render.CIVILIZATIONS_NAMES_TIME == 0L) {
            Game_Render.CIVILIZATIONS_NAMES_TIME = System.currentTimeMillis();
            Game_Render.CIVILIZATION_NAMES_ALPHA = 0.1f;
            CFG.setRender_3(true);
        }
        else if (Game_Render.CIVILIZATION_NAMES_ALPHA < 1.0f) {
            Game_Render.CIVILIZATION_NAMES_ALPHA = 0.1f + 0.9f * (System.currentTimeMillis() - Game_Render.CIVILIZATIONS_NAMES_TIME) / CFG.settingsManager.CIVILIZATIONS_NAMES_INTERVAL;
            if (Game_Render.CIVILIZATION_NAMES_ALPHA > 1.0f) {
                Game_Render.CIVILIZATION_NAMES_ALPHA = 1.0f;
            }
            else {
                CFG.setRender_3(true);
            }
        }
        Game_Render.lRegions_Civs.clear();
        Game_Render.lRegions_Civs_RegionsID.clear();
        try {
            final int[] tempCivs = new int[CFG.game.getCivsSize()];
            for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID() > 0) {
                    if (tempCivs[CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID()] > 0) {
                        boolean tempAdd = true;
                        for (int j = Game_Render.lRegions_Civs_RegionsID.get(tempCivs[CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID()] - 1).size() - 1; j >= 0; --j) {
                            if (Game_Render.lRegions_Civs_RegionsID.get(tempCivs[CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID()] - 1).get(j) == CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivRegionID()) {
                                tempAdd = false;
                                break;
                            }
                        }
                        if (tempAdd) {
                            Game_Render.lRegions_Civs_RegionsID.get(tempCivs[CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID()] - 1).add(CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivRegionID());
                        }
                    }
                    else {
                        Game_Render.lRegions_Civs.add(CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID());
                        tempCivs[CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID()] = Game_Render.lRegions_Civs.size();
                        Game_Render.lRegions_Civs_RegionsID.add(new ArrayList<Integer>());
                        Game_Render.lRegions_Civs_RegionsID.get(tempCivs[CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivID()] - 1).add(CFG.game.getProvince(CFG.game.getProvinceInViewID(i)).getCivRegionID());
                    }
                }
            }
            CFG.NUM_OF_REGIONS_IN_VIEW = Game_Render.lRegions_Civs.size();
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected static final void draw(final SpriteBatch oSB) {
        CFG.map.drawMap(oSB);
        Game_Render.oRenderer.draw(oSB);
        if (CFG.map.getMapScale().getCurrentScale() < Game_Render.CIV_NAMES_START_DRAWING_NAMES_MAP_SCALE) {
            Game_Render.oRenderer_CivRegionNames.update();
            Game_Render.oRenderer_CivRegionNames.draw(oSB);
        }
        else {
            Game_Render.CIVILIZATIONS_NAMES_TIME = 0L;
        }
    }
    
    protected static final void drawWithoutScale(final SpriteBatch oSB) {
        CFG.unionFlagsToGenerate_Manager.generateFlags(oSB);
        CFG.game.updateLoadArmiesWidth_ErrorIDs(oSB);
        Game_Render.oRenderer.drawWithoutScale(oSB);
    }
    
    protected static final void drawMapDetails(final SpriteBatch oSB) {
        Game_Render.oRenderer.drawMapDetails(oSB);
    }
    
    protected static final void drawCivRegions_Names(final SpriteBatch oSB) {
        try {
            if (!Game_Render.DISABLE_CIVS_NAMES) {
                for (int i = 0; i < CFG.NUM_OF_REGIONS_IN_VIEW; ++i) {
                    try {
                        for (int j = Game_Render.lRegions_Civs_RegionsID.get(i).size() - 1; j >= 0; --j) {
                            try {
                                if (CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).drawName && CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getFontScale() > CFG.settingsManager.CIV_NAMES_MIN_SCALE_OF_FONT * (1.0f + (Game_Render.CIV_NAMES_START_DRAWING_NAMES_MAP_SCALE - CFG.map.getMapScale().getCurrentScale()) / 4.0f)) {
                                    if (CFG.map.getMapCoordinates().getSecondSideOfMap()) {
                                        CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).drawCivilizationName(oSB, CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getProvince(CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getShortestPath().get(0)), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getProvince(CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getShortestPath().get(1)), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getFontScale(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getAngle(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getCharMaxWidth(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getCharMaxHeight());
                                        CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).drawCivilizationName_SecondSideOfMap(oSB, CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getProvince(CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getShortestPath().get(0)), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getProvince(CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getShortestPath().get(1)), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getFontScale(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getAngle(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getCharMaxWidth(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getCharMaxHeight());
                                    }
                                    else {
                                        CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).drawCivilizationName(oSB, CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getProvince(CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getShortestPath().get(0)), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getProvince(CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getShortestPath().get(1)), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getFontScale(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getAngle(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getCharMaxWidth(), CFG.game.getCiv(Game_Render.lRegions_Civs.get(i)).getCivRegion(Game_Render.lRegions_Civs_RegionsID.get(i).get(j)).getCharMaxHeight());
                                    }
                                }
                            }
                            catch (IndexOutOfBoundsException ex) {}
                            catch (NullPointerException ex2) {}
                        }
                    }
                    catch (IndexOutOfBoundsException ex4) {}
                    catch (NullPointerException ex5) {}
                }
            }
        }
        catch (IndexOutOfBoundsException ex3) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
        catch (NullPointerException exr) {
            if (CFG.LOGS) {
                exr.printStackTrace();
            }
        }
    }
    
    protected static final void updateDrawCivRegionNames_FogOfWar() {
        for (int i = 0; i < CFG.game.getCivsSize(); ++i) {
            try {
                for (int j = 0; j < CFG.game.getCiv(i).getCivRegionsSize(); ++j) {
                    CFG.game.getCiv(i).getCivRegion(j).updateDrawRegionName();
                }
            }
            catch (IndexOutOfBoundsException ex) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(ex);
                }
            }
            catch (NullPointerException exr) {
                if (CFG.LOGS) {
                    exr.printStackTrace();
                }
            }
        }
    }
    
    protected static final void drawInGame(final SpriteBatch oSB) {
        final long tTime = System.currentTimeMillis();
        final long tTime2 = System.currentTimeMillis();
        Game_Render_Province.drawProvincesInGame(oSB);
        if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
            CFG.game.drawActiveProvince(oSB);
            CFG.game.drawHighlightProvince(oSB);
            CFG.game.updateHighlitghtProvinceBorder(oSB);
            Game_Render_Province.drawProvincesBorder(oSB);
        }
        else {
            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
        }
        CFG.game.drawActiveProvinceBorder(oSB);
    }
    
    protected static final boolean drawInGame_WithoutScale_MapDetails() {
        return CFG.map.getMapScale().getCurrentScale() >= 1.0f && CFG.map.getMapScale().getCurrentScale() < CFG.settingsManager.STOP_SCALING_ARMY;
    }
    
    protected static final boolean drawInGame_MapDetails() {
        return CFG.map.getMapScale().getCurrentScale() >= CFG.settingsManager.STOP_SCALING_ARMY;
    }
    
    protected static final void updateDrawMoveUnits() {
        if (CFG.menuManager.getInGameView()) {
            if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.TURN_ACTIONS) {
                Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                    @Override
                    public void drawMoveUnits(final SpriteBatch oSB) {
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES && CFG.gameAction.getCurrentMoveunits() != null) {
                            for (int i = 0; i < CFG.gameAction.getCurrentMoveunits().getMoveUnitsSize(); ++i) {
                                CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).draw(oSB, 1.0f);
                            }
                        }
                    }
                    
                    @Override
                    public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                        if (CFG.map.getMapScale().getCurrentScale() >= 1.0f && CFG.gameAction.getCurrentMoveunits() != null) {
                            for (int i = 0; i < CFG.gameAction.getCurrentMoveunits().getMoveUnitsSize(); ++i) {
                                CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).draw(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                        }
                    }
                };
            }
            else {
                try {
                    if (CFG.viewsManager.getActiveViewID() == -1 || (CFG.viewsManager.getActiveViewID() >= 0 && CFG.viewsManager.getActiveView().canMoveArmy)) {
                        if (CFG.SPECTATOR_MODE) {
                            Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                                @Override
                                public void drawMoveUnits(final SpriteBatch oSB) {
                                    if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                                        CFG.game.drawMoveUnits_Spectactor(oSB, 1.0f);
                                        CFG.game.drawMoveUnits_CurrentMove(oSB, 1.0f);
                                    }
                                }
                                
                                @Override
                                public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                                    if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                                        CFG.game.drawMoveUnits_Spectactor(oSB, CFG.map.getMapScale().getCurrentScale());
                                        CFG.game.drawMoveUnits_CurrentMove(oSB, CFG.map.getMapScale().getCurrentScale());
                                    }
                                }
                            };
                        }
                        else {
                            Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                                @Override
                                public void drawMoveUnits(final SpriteBatch oSB) {
                                    if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                                        CFG.game.drawMoveUnits(oSB, 1.0f);
                                        CFG.game.drawMoveUnits_CurrentMove(oSB, 1.0f);
                                    }
                                }
                                
                                @Override
                                public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                                    if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                                        CFG.game.drawMoveUnits(oSB, CFG.map.getMapScale().getCurrentScale());
                                        CFG.game.drawMoveUnits_CurrentMove(oSB, CFG.map.getMapScale().getCurrentScale());
                                    }
                                }
                            };
                        }
                    }
                    else {
                        Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                            @Override
                            public void drawMoveUnits(final SpriteBatch oSB) {
                            }
                            
                            @Override
                            public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                            }
                        };
                    }
                }
                catch (NullPointerException e) {
                    if (CFG.SPECTATOR_MODE) {
                        Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                            @Override
                            public void drawMoveUnits(final SpriteBatch oSB) {
                                if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                                    CFG.game.drawMoveUnits_Spectactor(oSB, 1.0f);
                                    CFG.game.drawMoveUnits_CurrentMove(oSB, 1.0f);
                                }
                            }
                            
                            @Override
                            public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                                if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                                    CFG.game.drawMoveUnits_Spectactor(oSB, CFG.map.getMapScale().getCurrentScale());
                                    CFG.game.drawMoveUnits_CurrentMove(oSB, CFG.map.getMapScale().getCurrentScale());
                                }
                            }
                        };
                    }
                    else {
                        Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                            @Override
                            public void drawMoveUnits(final SpriteBatch oSB) {
                                if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                                    CFG.game.drawMoveUnits(oSB, 1.0f);
                                    CFG.game.drawMoveUnits_CurrentMove(oSB, 1.0f);
                                }
                            }
                            
                            @Override
                            public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                                if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                                    CFG.game.drawMoveUnits(oSB, CFG.map.getMapScale().getCurrentScale());
                                    CFG.game.drawMoveUnits_CurrentMove(oSB, CFG.map.getMapScale().getCurrentScale());
                                }
                            }
                        };
                    }
                }
            }
        }
        else if (CFG.SPECTATOR_MODE) {
            Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                @Override
                public void drawMoveUnits(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                        CFG.game.drawMoveUnits_Spectactor(oSB, 1.0f);
                        CFG.game.drawMoveUnits_CurrentMove(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                        CFG.game.drawMoveUnits_Spectactor(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawMoveUnits_CurrentMove(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
            };
        }
        else {
            Game_Render.oDrawMoveUnits = new DrawMoveUnits() {
                @Override
                public void drawMoveUnits(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                        CFG.game.drawMoveUnits(oSB, 1.0f);
                        CFG.game.drawMoveUnits_CurrentMove(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawMoveUnits_WithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                        CFG.game.drawMoveUnits(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawMoveUnits_CurrentMove(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
            };
        }
    }
    
    protected static final void updateRenderer_CivNames() {
        if ((CFG.menuManager.getInGameView() && !CFG.menuManager.getVisible_InGame_FlagAction() && CFG.settingsManager.DRAW_CIVILIZATIONS_NAMES_OVER_PRPOVINCES_IN_GAME && ((CFG.menuManager.getInGameView() && (CFG.viewsManager.getActiveViewID() < 0 || CFG.viewsManager.getActiveView().drawCivNamesOver)) || (RTS.isEnabled() && !RTS.PAUSE))) || CFG.menuManager.getInCreateNewGame() || CFG.menuManager.getInSettingsProvince()) {
            Game_Render.oRenderer_CivRegionNames = new Renderer_CivRegionNames() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render.drawCivRegions_Names(oSB);
                }
                
                @Override
                public void update() {
                    updateRegionsInView();
                }
            };
        }
        else {
            Game_Render.oRenderer_CivRegionNames = new Renderer_CivRegionNames() {
                @Override
                public void draw(final SpriteBatch oSB) {
                }
                
                @Override
                public void update() {
                }
            };
        }
    }
    
    protected static final void updateRenderer() {
        updateRenderer_CivNames();
        if (CFG.menuManager.getInGameView() || CFG.menuManager.getInGame_PeaceTreaty() || CFG.menuManager.getInGame_PeaceTreaty_Response() || (SaveManager.gameCanBeContinued && (CFG.menuManager.getInSettingsProvince() || CFG.menuManager.getInSettings()))) {
            if ((CFG.menuManager.getInGame_PeaceTreaty() && Menu_PeaceTreaty_Response.DRAW_TREATY_PROVINCES) || (CFG.menuManager.getInGame_PeaceTreaty_Response() && Menu_PeaceTreaty_Response.DRAW_TREATY_PROVINCES)) {
                Game_Render.oRenderer = ((CFG.FOG_OF_WAR == 2) ? new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvinces_PeaceTreaty_FogOfWarDiscovery(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder_PeaceTreaty_FogOfWarDiscovery(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_PeaceTreaty_FogOfWarDiscovery_Only_CivilizationBorder(oSB);
                        }
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            CFG.game.drawCities_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            CFG.game.drawProvinces_Army_PeaceTreaty_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            CFG.game.drawCities_FogOfWarDiscovery(oSB, 1.0f);
                            CFG.game.drawProvinces_Army_PeaceTreaty_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                } : new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvinces_PeaceTreaty(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder_PeaceTreaty(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_PeaceTreaty_Only_CivilizationBorder(oSB);
                        }
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                            CFG.game.drawProvinces_Army_PeaceTreaty(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            CFG.game.drawCities(oSB, 1.0f);
                            CFG.game.drawProvinces_Army_PeaceTreaty(oSB, 1.0f);
                        }
                    }
                });
            }
            else if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.LOAD_AI_RTO && CFG.gameAction.showNextPlayerTurnView()) {
                Game_Render.oRenderer = ((CFG.FOG_OF_WAR == 2) ? new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvinces_LoadAI_RTO(oSB);
                        Game_Render_Province.drawProvincesBorder_LoadAI_RTO(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                            CFG.game.drawCities_OnlyCapitals_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                            CFG.game.drawCities_OnlyCapitals_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                    }
                } : new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvinces_LoadAI_RTO(oSB);
                        Game_Render_Province.drawProvincesBorder_LoadAI_RTO(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                            CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                            CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                    }
                });
            }
            else if (CFG.viewsManager.getActiveViewID() >= 0) {
                Game_Render.oRenderer = CFG.viewsManager.getActiveView().oRenderer;
            }
            else if (!CFG.isDesktop() && CFG.menuManager.getVisible_InGame_FlagAction() && !CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render.drawInGame(oSB);
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                    }
                };
            }
            else if (CFG.FOG_OF_WAR == 2) {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render.drawInGame(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            if (CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                                CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery_Sea(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                            }
                        }
                        Game_Render.oDrawMoveUnits.drawMoveUnits(oSB);
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        Game_Render.oDrawMoveUnits.drawMoveUnits_WithoutScale(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                            CFG.game.drawProvincesInfo_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            if (!Game_Render.DISABLE_CITIES) {
                                CFG.game.drawCities_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                                CFG.game.drawCities_ActiveProvince_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            CFG.game.drawProvincesArmy(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            if (!Game_Render.DISABLE_CITIES) {
                                CFG.game.drawCities_FogOfWarDiscovery(oSB, 1.0f);
                                CFG.game.drawCities_ActiveProvince_FogOfWarDiscovery(oSB, 1.0f);
                            }
                            CFG.game.drawProvincesArmy(oSB, 1.0f);
                        }
                    }
                };
            }
            else {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render.drawInGame(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            if (CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_SEA_ARMIES) {
                                CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_Sea(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                            }
                        }
                        Game_Render.oDrawMoveUnits.drawMoveUnits(oSB);
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        Game_Render.oDrawMoveUnits.drawMoveUnits_WithoutScale(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() >= 1.0f) {
                            CFG.game.drawProvincesInfo(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            if (!Game_Render.DISABLE_CITIES) {
                                CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                                CFG.game.drawCities_ActiveProvince(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            CFG.game.drawProvincesArmy(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            if (!Game_Render.DISABLE_CITIES) {
                                CFG.game.drawCities(oSB, 1.0f);
                                CFG.game.drawCities_ActiveProvince(oSB, 1.0f);
                            }
                            CFG.game.drawProvincesArmy(oSB, 1.0f);
                        }
                    }
                };
            }
        }
        else if (CFG.menuManager.getInGame_CreateAVassal()) {
            if (CFG.viewsManager.getActiveViewID() >= 0) {
                Game_Render.oRenderer = CFG.viewsManager.getActiveView().oRenderer;
            }
            else if (CFG.FOG_OF_WAR == 2) {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.getSelectedProvinces().draw_CreateAVassal(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            else {
                                CFG.game.drawCities_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All_FogOfWarDiscovery(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawCities_FogOfWarDiscovery(oSB, 1.0f);
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                };
            }
            else {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.getSelectedProvinces().draw_CreateAVassal(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            else {
                                CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawCities(oSB, 1.0f);
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                };
            }
        }
        else if (CFG.menuManager.getInGame_Timeline() || CFG.menuManager.getInVictory()) {
            Game_Render.oRenderer = ((CFG.FOG_OF_WAR == 2) ? new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_Timeline_FogOfWar(oSB);
                    if (TimelapseManager.PAUSE) {
                        CFG.game.drawActiveProvince(oSB);
                    }
                    if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                        Game_Render_Province.drawProvincesBorder_Timeline(oSB);
                    }
                    else {
                        Game_Render_Province.drawProvincesBorder_Timeline_OnlyCivilizationBorder(oSB);
                    }
                    if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline_FogOfWar(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_Timeline_FogOfWar(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline_FogOfWar(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                    else if (CFG.map.getMapScale().getCurrentScale() < 1.0f) {
                        CFG.game.drawCities_Timeline_FogOfWar_OnlyCapitalsImages(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_Timeline_FogOfWar(oSB, 1.0f);
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline_FogOfWar(oSB, 1.0f);
                    }
                }
            } : new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_Timeline(oSB);
                    if (TimelapseManager.PAUSE) {
                        CFG.game.drawActiveProvince(oSB);
                    }
                    if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                        Game_Render_Province.drawProvincesBorder_Timeline(oSB);
                    }
                    else {
                        Game_Render_Province.drawProvincesBorder_Timeline_OnlyCivilizationBorder(oSB);
                    }
                    if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_Timeline(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                    else if (CFG.map.getMapScale().getCurrentScale() < 1.0f) {
                        CFG.game.drawCities_Timeline_OnlyCapitalsImages(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_Timeline(oSB, 1.0f);
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline(oSB, 1.0f);
                    }
                }
            });
        }
        else if (CFG.menuManager.getInGame_SelectProvinces()) {
            if (CFG.FOG_OF_WAR == 2) {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.getSelectedProvinces().draw(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            else {
                                CFG.game.drawCities_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All_FogOfWarDiscovery(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawCities_FogOfWarDiscovery(oSB, 1.0f);
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                };
            }
            else {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.getSelectedProvinces().draw(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            else {
                                CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            if (CFG.VIEW_SHOW_VALUES) {
                                CFG.game.drawCities_All(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawCities(oSB, 1.0f);
                            }
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                };
            }
        }
        else if (CFG.menuManager.getInGame_ShowProvinces()) {
            if (CFG.FOG_OF_WAR == 2) {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.getSelectedProvinces().draw(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            CFG.game.drawCities_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            CFG.game.drawCities_FogOfWarDiscovery(oSB, 1.0f);
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                };
            }
            else {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.getSelectedProvinces().draw(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            CFG.game.drawCities(oSB, 1.0f);
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                };
            }
        }
        else if (CFG.menuManager.getInGame_TradeSelectCiv()) {
            if (CFG.FOG_OF_WAR == 2) {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            CFG.game.drawCities_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            CFG.game.drawCities_FogOfWarDiscovery(oSB, 1.0f);
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                };
            }
            else {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.VIEW_SHOW_VALUES) {
                            if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                                Game_Render_Province.drawProvincesBorder(oSB);
                            }
                            else {
                                Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                            }
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else if (CFG.map.getMapScale().getCurrentScale() < 1.0f && !Game_Render.DISABLE_CITIES) {
                            CFG.game.drawCities_OnlyCapitals_Images(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            CFG.game.drawCities(oSB, 1.0f);
                            CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        }
                    }
                };
            }
        }
        else if (CFG.menuManager.getInStartGameMenu() || CFG.menuManager.getInEndGameMenu()) {
            if (CFG.FOG_OF_WAR == 2) {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInStartGame_FogOfWarDiscovery(oSB);
                        Game_Render_Province.drawProvincesBorderInStartGame_FogOfWar(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                            CFG.game.drawCities_OnlyCapitals_StartTheGame_FogOfWarDiscovery(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                            CFG.game.drawCities_OnlyCapitals_StartTheGame_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                    }
                };
            }
            else {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvincesInStartGame(oSB);
                        Game_Render_Province.drawProvincesBorderInStartGame(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                            CFG.game.drawCities_OnlyCapitals_StartTheGame(oSB, 1.0f);
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                            CFG.game.drawCities_OnlyCapitals_StartTheGame(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                    }
                };
            }
        }
        else if (CFG.menuManager.getInGame_Formable_Civ_Provinces()) {
            Game_Render.oRenderer = ((CFG.FOG_OF_WAR == 2) ? new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_FormableCiv_FogOfWarDiscovery(oSB);
                    try {
                        if (CFG.getIsInFormableCiv(MenuManager.iHoveredProvinceID)) {
                            CFG.game.drawActiveProvince_HoverJust_WithoutDrawingActiveProvince(oSB);
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {}
                    Game_Render_Province.drawProvincesBorder_NextPlayer(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        try {
                            if (CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getWasteland() < 0) {
                                CFG.game.drawCities_OnlyFormableCivCapital(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        try {
                            if (CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getWasteland() < 0) {
                                CFG.game.drawCities_OnlyFormableCivCapital(oSB, 1.0f);
                            }
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                }
            } : new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_FormableCiv(oSB);
                    try {
                        if (CFG.getIsInFormableCiv(MenuManager.iHoveredProvinceID)) {
                            CFG.game.drawActiveProvince_HoverJust_WithoutDrawingActiveProvince(oSB);
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {}
                    Game_Render_Province.drawProvincesBorder_NextPlayer(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        try {
                            if (CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getWasteland() < 0) {
                                CFG.game.drawCities_OnlyFormableCivCapital(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        try {
                            if (CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getWasteland() < 0) {
                                CFG.game.drawCities_OnlyFormableCivCapital(oSB, 1.0f);
                            }
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                }
            });
        }
        else if (CFG.menuManager.getInGame_FormAnimation()) {
            Game_Render.oRenderer = ((CFG.FOG_OF_WAR == 2) ? new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    Game_Render_Province.drawProvincesBorder_NextPlayer(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {}
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {}
                }
            } : new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    Game_Render_Province.drawProvincesBorder_NextPlayer(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {}
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {}
                }
            });
        }
        else if (CFG.menuManager.getInCreateNewGame()) {
            if (CFG.viewsManager.getActiveViewID() >= 0) {
                Game_Render.oRenderer = CFG.viewsManager.getActiveView().oRenderer;
            }
            else {
                Game_Render.oRenderer = new Renderer() {
                    @Override
                    public void draw(final SpriteBatch oSB) {
                        Game_Render_Province.drawProvinces(oSB);
                        CFG.game.drawActiveProvince(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                            Game_Render_Province.drawProvincesBorder(oSB);
                        }
                        else {
                            Game_Render_Province.drawProvincesBorder_Only_CivilizationBorder_InGame(oSB);
                        }
                        CFG.game.drawActiveProvinceBorder(oSB);
                        if (CFG.map.getMapScale().getCurrentScale() < 1.0f && CFG.map.getMapScale().getCurrentScale() > Game_Render.DISABLE_INNER_BORDERS) {
                            if (CFG.map.getMapScale().getCurrentScale() > 0.65f) {
                                CFG.game.drawCities(oSB, 1.0f);
                                CFG.game.drawCities_ActiveProvince(oSB, 1.0f);
                            }
                            if (Game_Render.drawCivNamesInCreateNewGame) {
                                CFG.game.drawAllCivilizations_Name_Flag_InCapitals_Vassals(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                            }
                        }
                    }
                    
                    @Override
                    public void drawWithoutScale(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                            CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                            CFG.game.drawCities_ActiveProvince(oSB, CFG.map.getMapScale().getCurrentScale());
                            if (Game_Render.drawCivNamesInCreateNewGame) {
                                CFG.game.drawAllCivilizations_Name_Flag_InCapitals_Vassals(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                            else {
                                CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, CFG.map.getMapScale().getCurrentScale());
                            }
                        }
                    }
                    
                    @Override
                    public void drawMapDetails(final SpriteBatch oSB) {
                        if (Game_Render.drawInGame_MapDetails()) {
                            if (!Game_Render.DISABLE_CITIES) {
                                CFG.game.drawCities(oSB, 1.0f);
                                CFG.game.drawCities_ActiveProvince(oSB, 1.0f);
                            }
                            if (Game_Render.drawCivNamesInCreateNewGame) {
                                CFG.game.drawAllCivilizations_Name_Flag_InCapitals_Vassals(oSB, 1.0f);
                            }
                            else {
                                CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                            }
                        }
                    }
                };
            }
        }
        else if (CFG.menuManager.getInRandomGame() || ((CFG.menuManager.getInCreateScenario_Available_Provinces() || CFG.menuManager.getCreateScenario_ScenarioAge()) && CFG.backToMenu == Menu.eCREATE_RANDOM_GAME) || CFG.menuManager.getInRandomGame_Civilizations_Select()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInCreateRandomGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    try {
                        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.8f));
                        for (int i = 0; i < CFG.randomGameManager.getPlayersSize(); ++i) {
                            if (CFG.randomGameManager.getPlayer(i).getCapitalProvinceID() >= 0) {
                                CFG.game.getProvince(CFG.randomGameManager.getPlayer(i).getCapitalProvinceID()).drawProvinceFlag_CreateRandomGame(oSB, i);
                            }
                        }
                    }
                    catch (NullPointerException ex) {}
                    catch (IndexOutOfBoundsException ex2) {}
                    oSB.setColor(Color.WHITE);
                    if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                        Game_Render_Province.drawProvincesBorder_CreateRandomGame(oSB);
                    }
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInManageDiplomacy() || CFG.menuManager.getInCustomizeAlliance()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f) {
                        if (CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                            CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                        }
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                        if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() > 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getIsCapital()) {
                            CFG.game.drawCivilization_Name_Flag(oSB, CFG.game.getActiveProvinceID(), 1.0f);
                        }
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, CFG.map.getMapScale().getCurrentScale());
                        if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() > 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getIsCapital()) {
                            CFG.game.drawCivilization_Name_Flag(oSB, CFG.game.getActiveProvinceID(), CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInNewGamePlayers()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 0.25f) {
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 0.25f) {
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInSelectCiv()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvinceFlag(oSB);
                    oSB.setColor(Color.WHITE);
                    for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                        if (CFG.game.getPlayer(i).getCivID() > 0) {
                            CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getCapitalProvinceID()).drawProvinceFlag(oSB);
                        }
                    }
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 0.25f) {
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 0.25f) {
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Civilizations() || CFG.menuManager.getInCreateScenario_Civilizations_Select()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals_Crowns(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals_Crowns(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Assign()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                        if (!CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawAllProvinces_Name_Flag(oSB, 1.0f);
                        }
                        else {
                            CFG.game.drawAllCivilizations_Flag_InCapitals(oSB, 1.0f);
                        }
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        if (!CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawAllProvinces_Name_Flag(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else {
                            CFG.game.drawAllCivilizations_Flag_InCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Assign_Select()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_WastelandMap()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                        Game_Render_Province.drawLandProvincesBorder(oSB);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_SetUpArmy()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.getSelectedProvinces().draw(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawProvincesInfo(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawProvincesArmy_SetUpArmy(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                        CFG.game.drawProvincesArmy_SetUpArmy(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Events_SelectProvinces()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.getSelectedProvinces().draw(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Cores()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.getSelectedProvinces().draw(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawCores_Flags(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                        CFG.game.drawCores_Flags(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_FormableCivs_Edit() || CFG.menuManager.getInMapEditor_FormableCivs_SelectFormable() || CFG.menuManager.getInMapEditor_FormableCivs_SelectClaimant()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    if (CFG.VIEW_SHOW_VALUES) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                    }
                    else {
                        CFG.game.updateProvincesInView();
                    }
                    CFG.game.getSelectedProvinces().draw(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    if (CFG.VIEW_SHOW_VALUES) {
                        Game_Render_Province.drawProvincesBorder(oSB);
                    }
                    else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                        Game_Render_Province.drawProvincesBorder_DrawJustInnerBorder(oSB);
                    }
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else {
                            CFG.game.drawCities_OnlyFormableCivCapital(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawCities_All(oSB, 1.0f);
                        }
                        else {
                            CFG.game.drawCities_OnlyFormableCivCapital(oSB, 1.0f);
                        }
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_HolyRomanEmpire()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    if (CFG.VIEW_SHOW_VALUES) {
                        Game_Render_Province.drawProvincesInGame(oSB);
                    }
                    else {
                        CFG.game.updateProvincesInView();
                    }
                    CFG.game.getSelectedProvinces().draw_HolyRomanEmpire(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    if (CFG.VIEW_SHOW_VALUES) {
                        Game_Render_Province.drawProvincesBorder(oSB);
                    }
                    else if (CFG.map.getMapScale().getCurrentScale() >= Game_Render.DISABLE_INNER_BORDERS) {
                        Game_Render_Province.drawProvincesBorder_DrawJustInnerBorder(oSB);
                    }
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        else {
                            CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawCities_All(oSB, 1.0f);
                        }
                        else {
                            CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                        }
                        CFG.game.drawAllCivilizations_Flag_InCapitals_WithCrown(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Available_Provinces()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInSelectAvailableCivilizations()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInCreateNewGameSelectAvailableCivs(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawAllProvinces_Name_Flag(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawAllProvinces_Name_Flag(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMainMenu() || CFG.menuManager.getInAboutMenu() || CFG.menuManager.getInInitMenu() || CFG.menuManager.getInLoadMap()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInPalletOfCivsColorsEdit()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals_AvailableCivs(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawAllCivilizations_Name_Flag_InCapitals_AvailableCivs(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInCreateCity()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawEditorCity(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                        CFG.game.drawEditorCity(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_Create_NewContinent() || CFG.menuManager.getInMapEditor_Create_NewRegion() || CFG.menuManager.getInGameEditor_Create_DiplomacyPackage() || CFG.menuManager.getInGameEditor_ReligionAdd() || CFG.menuManager.getInGameEditor_TerrainAdd() || CFG.menuManager.getInEditor_GameCivs() || CFG.menuManager.getInCreateCivilization()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_Terrain() || CFG.menuManager.getInMapEditor_Continents() || CFG.menuManager.getInMapEditor_Regions()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_GrowthRate()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince_HoverJust_WithoutDrawingActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_GrowthRate(oSB, 1.0f);
                        }
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_GrowthRate(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_TechnologyLevels()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_TechnologyLevels(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_TechnologyLevels(oSB, 1.0f);
                        }
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Happiness()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_Happiness(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_Happiness(oSB, 1.0f);
                        }
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_StartingMoney()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_StartingMoney(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                        if (CFG.VIEW_SHOW_VALUES) {
                            CFG.game.drawProvinces_StartingMoney(oSB, 1.0f);
                        }
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_ArmyPosition()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince_HoverJust_WithoutDrawingActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawProvinces_ArmyPosition(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                        CFG.game.drawProvinces_ArmyPosition(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_PortPosition()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawProvinces_Ports(oSB, 1.0f);
                        CFG.game.drawCities_All(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawProvinces_Ports(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_ProvinceBackground()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGame(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    if (CFG.VIEW_SHOW_VALUES) {
                        Game_Render_Province.drawProvincesBorder(oSB);
                        CFG.game.drawActiveProvinceBorder(oSB);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_LoadPreDefinedBorders()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_InLoad_PreDefinedBorders(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_LoadSuggestedOwners()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInSelectLanguage()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_WastelandMaps_Edit()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesIn_MapEditor_WastelandMaps(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_All(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_All(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInGameEditor_Regions()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInGameEditorRegions(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f && Menu_MapEditor_OptimizationRegions.showValues) {
                        CFG.game.drawProvinces_OptimizationRegions(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f && Menu_MapEditor_OptimizationRegions.showValues) {
                        CFG.game.drawProvinces_OptimizationRegions(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_SeaProvinces()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInMapEditor_SeaProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawProvinces_SeaProvincesLevels(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawProvinces_SeaProvincesLevels(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_ArmySeaBoxes()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInMapEditor_ArmySeaBoxes(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawProvinces_SeaArmyBoxes(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawProvinces_SeaArmyBoxes(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_Connections()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInMapEditor_Connections(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawProvinces_ArmyPosition(oSB, 1.0f);
                        if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 >= 0 && CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2).getDrawProvince()) {
                            CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2).drawArmyPosition_Active(oSB, 1.0f);
                        }
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawProvinces_ArmyPosition(oSB, CFG.map.getMapScale().getCurrentScale());
                        if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 >= 0 && CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2).getDrawProvince()) {
                            CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2).drawArmyPosition_Active(oSB, CFG.map.getMapScale().getCurrentScale());
                        }
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInSettingsProvince()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    if (CFG.FOG_OF_WAR == 2) {
                        Game_Render_Province.drawOccupiedProvinces_FogOfWar(oSB);
                    }
                    else {
                        Game_Render_Province.drawOccupiedProvinces(oSB);
                    }
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                        CFG.game.drawProvinces_ArmyPosition_Capitals(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities(oSB, 1.0f);
                        CFG.game.drawProvinces_ArmyPosition_Capitals(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_ArmySeaBoxes_Edit()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInMapEditor_ArmySeaBoxes_Edit(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawProvinces_SeaArmyBoxes_Edit(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawProvinces_SeaArmyBoxes_Edit(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_ArmySeaBoxes_Add()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvincesInMapEditor_ArmySeaBoxes_Add(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else if (CFG.menuManager.getInNextPlayerTurn()) {
            Game_Render.oRenderer = ((CFG.FOG_OF_WAR == 2) ? new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_NextPlayer_Turn(oSB);
                    Game_Render_Province.drawProvincesBorder_NextPlayer(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_OnlyCapitals_FogOfWarDiscovery(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_OnlyCapitals_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            } : new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_NextPlayer_Turn(oSB);
                    Game_Render_Province.drawProvincesBorder_NextPlayer(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            });
        }
        else if (CFG.menuManager.getInGame_CivlizationView()) {
            Game_Render.oRenderer = ((CFG.FOG_OF_WAR == 2) ? new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_CivilizationView_FogOfWar(oSB);
                    Game_Render_Province.drawProvincesBorder_CivilizationView(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_OnlyCapitals_FogOfWarDiscovery(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_OnlyCapitals_FogOfWarDiscovery(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            } : new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces_CivilizationView(oSB);
                    Game_Render_Province.drawProvincesBorder_CivilizationView(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            });
        }
        else if (CFG.menuManager.getInCreateScenario_Preview()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    CFG.game.drawActiveProvince(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    CFG.game.drawActiveProvinceBorder(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_WithoutScale_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                    if (Game_Render.drawInGame_MapDetails()) {
                        CFG.game.drawCities_OnlyCapitals(oSB, 1.0f);
                    }
                }
            };
        }
        else if (CFG.menuManager.getInPrintAMap()) {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    oSB.setColor(new Color(0.06666667f, 0.11764706f, 0.19607843f, 1.0f));
                    ImageManager.getImage(Images.pix255_255_255).draw2(oSB, 0, -ImageManager.getImage(Images.pix255_255_255).getHeight(), CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
                    oSB.setColor(Color.WHITE);
                    Game_Render_Province.drawProvinces_PrintAMap(oSB);
                    Game_Render_Province.drawProvincesBorder_PrintAMap(oSB);
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
        else {
            Game_Render.oRenderer = new Renderer() {
                @Override
                public void draw(final SpriteBatch oSB) {
                    Game_Render_Province.drawProvinces(oSB);
                    Game_Render_Province.drawProvincesBorder(oSB);
                    if (CFG.map.getMapScale().getCurrentScale() <= 1.0f && CFG.map.getMapScale().getCurrentScale() > 0.4f) {
                        CFG.game.drawCities(oSB, 1.0f);
                    }
                }
                
                @Override
                public void drawWithoutScale(final SpriteBatch oSB) {
                    if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                        CFG.game.drawCities(oSB, CFG.map.getMapScale().getCurrentScale());
                    }
                }
                
                @Override
                public void drawMapDetails(final SpriteBatch oSB) {
                }
            };
        }
    }
    
    static {
        Game_Render.DISABLE_CIVS_NAMES = false;
        Game_Render.DISABLE_CITIES = false;
        Game_Render.drawCivNamesInCreateNewGame = false;
        Game_Render.DISABLE_INNER_BORDERS = 0.4f;
        Game_Render.DISABLE_SEA_ARMIES = 0.65f;
        Game_Render.CIV_NAMES_START_DRAWING_NAMES_MAP_SCALE = 1.0f;
        Game_Render.CIVILIZATION_NAMES_ALPHA = 1.0f;
        Game_Render.CIVILIZATIONS_NAMES_TIME = 0L;
        Game_Render.lRegions_Civs = new ArrayList<Integer>();
        Game_Render.lRegions_Civs_RegionsID = new ArrayList<List<Integer>>();
    }
    
    interface Renderer_CivRegionNames
    {
        void draw(final SpriteBatch p0);
        
        void update();
    }
    
    interface DrawMoveUnits
    {
        void drawMoveUnits(final SpriteBatch p0);
        
        void drawMoveUnits_WithoutScale(final SpriteBatch p0);
    }
    
    interface Renderer
    {
        void draw(final SpriteBatch p0);
        
        void drawWithoutScale(final SpriteBatch p0);
        
        void drawMapDetails(final SpriteBatch p0);
    }
}
