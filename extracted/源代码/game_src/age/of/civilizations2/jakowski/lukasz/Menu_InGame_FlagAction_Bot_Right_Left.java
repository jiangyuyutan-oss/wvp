// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_FlagAction_Bot_Right_Left extends SliderMenu
{
    protected static long lTime;
    
    protected Menu_InGame_FlagAction_Bot_Right_Left() {
        int tempHeight = 0;
        int tempWidth = 0;
        if (CFG.isAndroid() && CFG.LANDSCAPE) {
            tempHeight = CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.TEXT_HEIGHT + CFG.PADDING * 4) - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT / 2;
            tempWidth = CFG.GAME_WIDTH - CFG.GAME_WIDTH * 2 / 5 - CFG.PADDING * 2;
        }
        else {
            tempHeight = CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.TEXT_HEIGHT + CFG.PADDING * 4) - CFG.map.getMapBG().getMinimapHeight() - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT / 2;
            tempWidth = CFG.GAME_WIDTH - CFG.GAME_WIDTH * 2 / 5 - CFG.PADDING * 2;
        }
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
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
        menuElements.add(new Graph(CFG.langManager.get("Turn"), Menu_InGame_FlagAction_Bot_Right_Right.getViewName(), CFG.PADDING * 2, CFG.PADDING * 2, tempWidth * 7 / 10 - CFG.PADDING * 4, tempHeight - tempHeight / 2 - CFG.PADDING * 3, true, tempCivs, Math.min(nLoad, 5)) {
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
        });
        menuElements.add(new Button_Transparent(0, 0, tempWidth * 7 / 10, tempHeight - tempHeight / 2, true));
        this.initMenu(null, CFG.GAME_WIDTH - CFG.GAME_WIDTH * 3 / 5, tempHeight / 2 + ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.TEXT_HEIGHT + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT / 2, tempWidth * 7 / 10, tempHeight - tempHeight / 2, menuElements, false, false);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_InGame_FlagAction_Bot_Right_Left.lTime + 225L >= System.currentTimeMillis()) {
            final Rectangle clipBounds = new Rectangle((float)this.getPosX(), (float)(CFG.GAME_HEIGHT - this.getPosY()), (float)this.getWidth(), (float)(-(int)(this.getHeight() * ((System.currentTimeMillis() - Menu_InGame_FlagAction_Bot_Right_Left.lTime) / 225.0f))));
            oSB.flush();
            ScissorStack.pushScissors(clipBounds);
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.new_game_top_edge_line_horizontal).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line_horizontal).getHeight() + iTranslateY, this.getWidth(), this.getHeight(), true, true);
            oSB.setColor(new Color(0.025f, 0.025f, 0.025f, 0.25f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
            oSB.setColor(new Color(0.025f, 0.025f, 0.025f, 0.75f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 2, CFG.BUTTON_HEIGHT / 4);
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, CFG.BUTTON_HEIGHT / 4, this.getHeight() - 2);
            oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getHeight() - 2);
            oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.375f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, 1, this.getHeight() - 2);
            oSB.setColor(Color.WHITE);
            super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
            CFG.setRender_3(true);
            try {
                oSB.flush();
                ScissorStack.popScissors();
            }
            catch (IllegalStateException ex) {}
        }
        else {
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.new_game_top_edge_line_horizontal).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line_horizontal).getHeight() + iTranslateY, this.getWidth(), this.getHeight(), true, true);
            oSB.setColor(new Color(0.025f, 0.025f, 0.025f, 0.25f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
            oSB.setColor(new Color(0.025f, 0.025f, 0.025f, 0.75f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 2, CFG.BUTTON_HEIGHT / 4);
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, CFG.BUTTON_HEIGHT / 4, this.getHeight() - 2);
            oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getHeight() - 2);
            oSB.setColor(Color.WHITE);
            super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_InGame_FlagAction();
    }
    
    @Override
    protected void actionElement(final int iID) {
        switch (iID) {
            default: {}
        }
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        super.setVisible(visible);
        Menu_InGame_FlagAction_Bot_Right_Left.lTime = System.currentTimeMillis();
    }
    
    @Override
    protected boolean getVisible() {
        return (!CFG.isAndroid() || CFG.LANDSCAPE) && super.getVisible();
    }
    
    static {
        Menu_InGame_FlagAction_Bot_Right_Left.lTime = 0L;
    }
}
