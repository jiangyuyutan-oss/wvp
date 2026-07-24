// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_Graph extends SliderMenu
{
    protected Menu_InGame_Graph() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tMenuWidth = CFG.GAME_WIDTH / 2;
        final int tMenuHeight = CFG.GAME_WIDTH / 4;
        try {
            final List<Boolean> tAdded = new ArrayList<Boolean>();
            for (int i = 0; i < CFG.game.getCivsSize(); ++i) {
                tAdded.add(CFG.FOG_OF_WAR >= 2 && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i));
            }
            final List<Integer> tempCivs = new ArrayList<Integer>();
            int nLoad = 1;
            tAdded.set(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), true);
            tempCivs.add(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (!tAdded.get(j) && CFG.game.getCivsAtWar(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), j)) {
                    tAdded.set(j, true);
                    tempCivs.add(j);
                    ++nLoad;
                }
            }
            for (int j = 0; j < CFG.game.getPlayersSize(); ++j) {
                if (j != CFG.PLAYER_TURNID && CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getNumOfProvinces() > 0 && (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.game.getPlayer(j).getCivID()))) {
                    tAdded.set(CFG.game.getPlayer(j).getCivID(), true);
                    tempCivs.add(CFG.game.getPlayer(j).getCivID());
                    ++nLoad;
                }
            }
            final List<Integer> tempNeighboors = new ArrayList<Integer>();
            for (int k = 0; k < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNumOfProvinces(); ++k) {
                for (int l = 0; l < CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getProvinceID(k)).getNeighboringProvincesSize(); ++l) {
                    if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getProvinceID(k)).getNeighboringProvinces(l)).getCivID() > 0 && !tAdded.get(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getProvinceID(k)).getNeighboringProvinces(l)).getCivID())) {
                        tempNeighboors.add(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getProvinceID(k)).getNeighboringProvinces(l)).getCivID());
                        tAdded.set(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getProvinceID(k)).getNeighboringProvinces(l)).getCivID(), true);
                        ++nLoad;
                    }
                }
            }
            while (tempNeighboors.size() > 0) {
                int tBest = 0;
                for (int m = 1; m < tempNeighboors.size(); ++m) {
                    if (CFG.game.getCiv(tempNeighboors.get(tBest)).getNumOfProvinces() < CFG.game.getCiv(tempNeighboors.get(m)).getNumOfProvinces()) {
                        tBest = m;
                    }
                }
                tempCivs.add(tempNeighboors.get(tBest));
                tempNeighboors.remove(tBest);
            }
            tempNeighboors.clear();
            for (int k = 1; k < CFG.game.getCivsSize(); ++k) {
                if (!tAdded.get(k)) {
                    tempNeighboors.add(k);
                }
            }
            if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 0) {
                while (tempNeighboors.size() > 0) {
                    int tBest = 0;
                    for (int m = 1; m < tempNeighboors.size(); ++m) {
                        if (CFG.game.getCiv(tempNeighboors.get(tBest)).getNumOfProvinces() < CFG.game.getCiv(tempNeighboors.get(m)).getNumOfProvinces()) {
                            tBest = m;
                        }
                    }
                    tempCivs.add(tempNeighboors.get(tBest));
                    tempNeighboors.remove(tBest);
                }
            }
            else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 1) {
                final List<Integer> tempPop = new ArrayList<Integer>();
                for (int m = 0; m < tempNeighboors.size(); ++m) {
                    tempPop.add(CFG.game.getCiv(tempNeighboors.get(m)).countPopulation());
                }
                while (tempNeighboors.size() > 0) {
                    int tBest2 = 0;
                    for (int i2 = 1; i2 < tempNeighboors.size(); ++i2) {
                        if (tempPop.get(tBest2) < tempPop.get(i2)) {
                            tBest2 = i2;
                        }
                    }
                    tempCivs.add(tempNeighboors.get(tBest2));
                    tempNeighboors.remove(tBest2);
                    tempPop.remove(tBest2);
                }
            }
            else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 2) {
                while (tempNeighboors.size() > 0) {
                    int tBest = 0;
                    for (int m = 1; m < tempNeighboors.size(); ++m) {
                        if (CFG.game.getCiv(tempNeighboors.get(tBest)).getTechnologyLevel() < CFG.game.getCiv(tempNeighboors.get(m)).getTechnologyLevel()) {
                            tBest = m;
                        }
                    }
                    tempCivs.add(tempNeighboors.get(tBest));
                    tempNeighboors.remove(tBest);
                }
            }
            else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 3) {
                while (tempNeighboors.size() > 0) {
                    int tBest = 0;
                    for (int m = 1; m < tempNeighboors.size(); ++m) {
                        if (CFG.game.getCiv(tempNeighboors.get(tBest)).getRankScore() < CFG.game.getCiv(tempNeighboors.get(m)).getRankScore()) {
                            tBest = m;
                        }
                    }
                    tempCivs.add(tempNeighboors.get(tBest));
                    tempNeighboors.remove(tBest);
                }
            }
            menuElements.add(new Graph(CFG.langManager.get("Turn"), Menu_InGame_FlagAction_Bot_Right_Right.getViewName(), CFG.PADDING, CFG.PADDING * 2, 150, 225, true, tempCivs, Math.min(nLoad, 1)) {
                @Override
                protected void loadData(final int i) {
                    if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 0) {
                        super.loadData(i);
                    }
                    else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 1) {
                        int nStartTurnID = -1;
                        for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lPopulation.size(); j < jSize; ++j) {
                            if (CFG.timelapseManager.timelapseStatsGD.lPopulation.get(j).size() > this.lData.get(i).getCivID()) {
                                nStartTurnID = j;
                                break;
                            }
                        }
                        final List<Integer> tempPoints = new ArrayList<Integer>();
                        if (nStartTurnID >= 0) {
                            for (int k = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lPopulation.size(); k < jSize2; ++k) {
                                tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lPopulation.get(k).get(this.lData.get(i).getCivID()));
                            }
                        }
                        if (tempPoints.size() > 0) {
                            this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
                            this.lData.get(i).setDrawData(true);
                            this.updateMoveable();
                            this.buildGraph();
                        }
                    }
                    else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 2) {
                        int nStartTurnID = -1;
                        for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lTechnologyLevel.size(); j < jSize; ++j) {
                            if (CFG.timelapseManager.timelapseStatsGD.lTechnologyLevel.get(j).size() > this.lData.get(i).getCivID()) {
                                nStartTurnID = j;
                                break;
                            }
                        }
                        final List<Integer> tempPoints = new ArrayList<Integer>();
                        if (nStartTurnID >= 0) {
                            for (int k = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lTechnologyLevel.size(); k < jSize2; ++k) {
                                tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lTechnologyLevel.get(k).get(this.lData.get(i).getCivID()));
                            }
                        }
                        if (tempPoints.size() > 0) {
                            this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
                            this.lData.get(i).setDrawData(true);
                            this.updateMoveable();
                            this.buildGraph();
                        }
                    }
                    else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 3) {
                        int nStartTurnID = -1;
                        for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lRank.size(); j < jSize; ++j) {
                            if (CFG.timelapseManager.timelapseStatsGD.lRank.get(j).size() > this.lData.get(i).getCivID()) {
                                nStartTurnID = j;
                                break;
                            }
                        }
                        final List<Integer> tempPoints = new ArrayList<Integer>();
                        if (nStartTurnID >= 0) {
                            for (int k = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lRank.size(); k < jSize2; ++k) {
                                tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lRank.get(k).get(this.lData.get(i).getCivID()));
                            }
                        }
                        if (tempPoints.size() > 0) {
                            this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
                            this.lData.get(i).setDrawData(true);
                            this.updateMoveable();
                            this.buildGraph();
                        }
                    }
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Graph.this.getW() - CFG.PADDING * 2;
                }
                
                @Override
                protected int getHeight() {
                    return Menu_InGame_Graph.this.getH() - CFG.PADDING * 4;
                }
            });
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
        this.initMenu(new SliderMenuTitle(Menu_InGame_FlagAction_Bot_Right_Right.getViewName(), CFG.BUTTON_HEIGHT / 2, true, true) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth - ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight());
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.dialog_title).getWidth() + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight(), true, false);
                oSB.setColor(new Color(0.22745098f, 0.4509804f, 0.4509804f, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(0.22745098f, 0.4509804f, 0.4509804f, 0.375f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, CFG.PADDING, false, true);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + (nWidth - 4) - (nWidth - 4) / 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1, true, false);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.425f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY + 1 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth / 2 + CFG.PADDING + (int)(this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, nPosY + 1 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + (int)(nWidth - this.getTextWidth() * 0.8f) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)(this.getHeight() - this.getTextHeight() * 0.8f) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, CFG.GAME_WIDTH / 2 - tMenuWidth / 2, ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 4, tMenuWidth, tMenuHeight, menuElements, false, true);
        this.updateLanguage();
        this.getMenuElement(0).setCheckboxState(true);
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() + iTranslateX, -ImageManager.getImage(Images.new_game_box).getHeight() + this.getMenuPosY() + iTranslateY, this.getW() - ImageManager.getImage(Images.new_game_box).getWidth(), this.getH(), false, true);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() + this.getW() - ImageManager.getImage(Images.new_game_box).getWidth() + iTranslateX, -ImageManager.getImage(Images.new_game_box).getHeight() + this.getMenuPosY() + iTranslateY, ImageManager.getImage(Images.new_game_box).getWidth(), this.getH(), true, true);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            default: {}
        }
    }
    
    protected final int getW() {
        return this.getWidth();
    }
    
    protected final int getH() {
        return this.getHeight();
    }
    
    @Override
    protected boolean setWidth(final int iWidth) {
        final boolean out = super.setWidth(iWidth);
        this.getMenuElement(0).setCheckboxState(true);
        return out;
    }
}
