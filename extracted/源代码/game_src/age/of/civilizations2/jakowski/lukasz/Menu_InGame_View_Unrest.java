// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Menu_InGame_View_Unrest extends SliderMenu
{
    protected static final int ANIMATION_TIME = 175;
    protected static long lTime;
    protected static boolean hideAnimation;
    private int iCivID;
    
    protected Menu_InGame_View_Unrest() {
        this.iCivID = 0;
        final int tempW = CFG.CIV_INFO_MENU_WIDTH;
        int tY = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.iCivID = CFG.getActiveCivInfo_BasedOnActiveProvinceID(CFG.game.getActiveProvinceID());
        final List<Integer> tempProvincesSorted = new ArrayList<Integer>();
        final List<Integer> tempProvs = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getCiv(this.iCivID).getNumOfProvinces(); ++i) {
            if (CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(i)).getRevolutionaryRisk() >= 0.01f && (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(this.iCivID).getProvinceID(i)))) {
                tempProvs.add(CFG.game.getCiv(this.iCivID).getProvinceID(i));
            }
        }
        while (tempProvs.size() > 0) {
            int tBest = 0;
            for (int j = 1; j < tempProvs.size(); ++j) {
                if (CFG.game.getProvince(tempProvs.get(tBest)).getRevolutionaryRisk() < CFG.game.getProvince(tempProvs.get(j)).getRevolutionaryRisk()) {
                    tBest = j;
                }
            }
            tempProvincesSorted.add(tempProvs.get(tBest));
            tempProvs.remove(tBest);
        }
        final SupportRebels_Data supportData = DiplomacyManager.supportRebels(this.iCivID);
        if (supportData.lMovements.size() > 0) {
            menuElements.add(new Text_AlliesNotInWar(CFG.langManager.get("RevolutionaryMovements"), -1, 0, tY, CFG.CIV_INFO_MENU_WIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 3) {
                @Override
                protected void drawTopLine(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                }
            });
            tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
            for (int j = 0; j < supportData.lMovements.size(); ++j) {
                menuElements.add(new Button_Diplomacy_SupportRebelsWithoutProvinces(j, (int)supportData.lMovements.get(j), (int)supportData.lPopulation.get(j), (int)(supportData.lUnrest.get(j) / (float)supportData.lProvinces.get(j)), (int)supportData.lProvinces.get(j), 0, tY, CFG.CIV_INFO_MENU_WIDTH) {
                    @Override
                    protected void actionElement(final int iID) {
                        boolean canCenter = true;
                        if (this.getCheckboxState() && CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS) {
                            canCenter = false;
                            CFG.menuManager.rebuildInGame_SupportRebels(Menu_InGame_View_Unrest.this.iCivID, this.getCurrent());
                        }
                        else {
                            for (int i = 0; i < Menu_InGame_View_Unrest.this.getMenuElementsSize(); ++i) {
                                Menu_InGame_View_Unrest.this.getMenuElement(i).setCheckboxState(false);
                            }
                            this.setCheckboxState(true);
                        }
                        if (canCenter) {
                            final List<Integer> rebelsProvinces = DiplomacyManager.supportRebels_Provinces(Menu_InGame_View_Unrest.this.iCivID, this.getCurrent());
                            if (rebelsProvinces.size() > 0) {
                                int tBest = 0;
                                for (int j = 1; j < rebelsProvinces.size(); ++j) {
                                    if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(rebelsProvinces.get(j)) && CFG.game.getProvince(rebelsProvinces.get(tBest)).getPopulationData().getPopulationOfCivID(this.getCurrent()) < CFG.game.getProvince(rebelsProvinces.get(j)).getPopulationData().getPopulationOfCivID(this.getCurrent())) {
                                        tBest = j;
                                    }
                                }
                                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(rebelsProvinces.get(tBest))) {
                                    CFG.game.setActiveProvinceID(rebelsProvinces.get(tBest));
                                    CFG.map.getMapCoordinates().centerToProvinceID(rebelsProvinces.get(tBest));
                                    CFG.toast.setInView(CFG.game.getProvince(rebelsProvinces.get(tBest)).getName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                                }
                            }
                        }
                    }
                });
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        if (tempProvincesSorted.size() > 0) {
            for (int j = 0; j < tempProvincesSorted.size(); ++j) {
                menuElements.add(new Button_View_Unrest(j, ((CFG.game.getProvince(tempProvincesSorted.get(j)).getName().length() > 0) ? CFG.game.getProvince(tempProvincesSorted.get(j)).getName() : CFG.game.getCiv(this.iCivID).getCivName()) + ": ", (int)tempProvincesSorted.get(j), 0, tY, CFG.CIV_INFO_MENU_WIDTH) {
                    @Override
                    protected void actionElement(final int iID) {
                        CFG.game.setActiveProvinceID(this.getCurrent());
                        CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName().length() > 0) {
                            CFG.toast.setInView(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                        }
                    }
                });
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        else {
            menuElements.add(new Text_Scale(CFG.langManager.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_HEIGHT * 3 / 4, 0.75f));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        this.initMenu(new SliderMenuTitle(CFG.game.getCiv(this.iCivID).getCivName(), CFG.BUTTON_HEIGHT * 3 / 5, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.new_game_top_edge_title).draw2(oSB, Menu_InGame_View_Unrest.this.getPosX() + iTranslateX, Menu_InGame_View_Unrest.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_title).getHeight() - this.getHeight(), Menu_InGame_View_Unrest.this.getWidth() + 2, this.getHeight(), true, false);
                oSB.setColor(new Color(CFG.game.getCiv(Menu_InGame_View_Unrest.this.iCivID).getR() / 255.0f, CFG.game.getCiv(Menu_InGame_View_Unrest.this.iCivID).getG() / 255.0f, CFG.game.getCiv(Menu_InGame_View_Unrest.this.iCivID).getB() / 255.0f, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(CFG.game.getCiv(Menu_InGame_View_Unrest.this.iCivID).getR() / 255.0f, CFG.game.getCiv(Menu_InGame_View_Unrest.this.iCivID).getG() / 255.0f, CFG.game.getCiv(Menu_InGame_View_Unrest.this.iCivID).getB() / 255.0f, 0.375f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.451f, 0.329f, 0.11f, 1.0f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, Menu_InGame_View_Unrest.this.getPosX() + iTranslateX, Menu_InGame_View_Unrest.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), Menu_InGame_View_Unrest.this.getWidth());
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_InGame_View_Unrest.this.getPosX() + iTranslateX, Menu_InGame_View_Unrest.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight(), Menu_InGame_View_Unrest.this.getWidth(), 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_InGame_View_Unrest.this.getPosX() + iTranslateX, Menu_InGame_View_Unrest.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() - 1, Menu_InGame_View_Unrest.this.getWidth(), 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, Menu_InGame_View_Unrest.this.getPosX() + iTranslateX, Menu_InGame_View_Unrest.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), Menu_InGame_View_Unrest.this.getWidth() / 4, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, Menu_InGame_View_Unrest.this.getPosX() + Menu_InGame_View_Unrest.this.getWidth() - Menu_InGame_View_Unrest.this.getWidth() / 4 + iTranslateX, Menu_InGame_View_Unrest.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), Menu_InGame_View_Unrest.this.getWidth() / 4, 1, true, false);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 + 1 - (int)(this.getTextHeight() * 0.8f / 2.0f), Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, 0, ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 3 + CFG.BUTTON_HEIGHT * 3 / 5, tempW, Math.min(tY + 1, (CFG.isAndroid() && !CFG.LANDSCAPE) ? ((CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 3 + CFG.BUTTON_HEIGHT * 3 / 4 + (CFG.PADDING * 2 + CFG.BUTTON_HEIGHT) * 2)) / 2) : (CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 3 + CFG.BUTTON_HEIGHT * 3 / 4 + (CFG.PADDING * 2 + CFG.BUTTON_HEIGHT) * 2))), menuElements, false, true);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_InGame_View_Unrest.lTime + 175L >= System.currentTimeMillis()) {
            if (Menu_InGame_View_Unrest.hideAnimation) {
                iTranslateX -= (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_View_Unrest.lTime) / 175.0f));
            }
            else {
                iTranslateX += -this.getWidth() + (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_View_Unrest.lTime) / 175.0f));
            }
            CFG.setRender_3(true);
        }
        else if (Menu_InGame_View_Unrest.hideAnimation) {
            super.setVisible(false);
            return;
        }
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth() + 2, this.getHeight() + CFG.PADDING, true, true);
        oSB.setColor(new Color(0.09803922f, 0.05882353f, 0.37254903f, 0.25f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING * 4);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING * 2);
        oSB.setColor(Color.WHITE);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight() + CFG.PADDING, this.getWidth());
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + this.getHeight() + CFG.PADDING, this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() + CFG.PADDING, this.getWidth() + 2);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void actionElement(final int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        if (visible) {
            super.setVisible(visible);
            this.setHideAnimation(false);
        }
        else {
            this.setHideAnimation(true);
        }
    }
    
    protected final void setHideAnimation(final boolean nHideAnimation) {
        if (nHideAnimation != Menu_InGame_View_Unrest.hideAnimation) {
            if (Menu_InGame_View_Unrest.lTime > System.currentTimeMillis() - 175L) {
                Menu_InGame_View_Unrest.lTime = System.currentTimeMillis() - (175L - (System.currentTimeMillis() - Menu_InGame_View_Unrest.lTime));
            }
            else {
                Menu_InGame_View_Unrest.lTime = System.currentTimeMillis();
            }
            CFG.setRender_3(true);
        }
        Menu_InGame_View_Unrest.hideAnimation = nHideAnimation;
    }
    
    static {
        Menu_InGame_View_Unrest.lTime = 0L;
        Menu_InGame_View_Unrest.hideAnimation = true;
    }
}
