// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Menu_InGame_View_ProvinceStability extends SliderMenu
{
    protected static final int ANIMATION_TIME = 175;
    protected static long lTime;
    protected static boolean hideAnimation;
    private int iCivID;
    
    protected Menu_InGame_View_ProvinceStability() {
        this.iCivID = 0;
        final int tempW = CFG.CIV_INFO_MENU_WIDTH;
        int tY = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.iCivID = CFG.getActiveCivInfo_BasedOnActiveProvinceID(CFG.game.getActiveProvinceID());
        final List<Integer> tempProvincesSorted = new ArrayList<Integer>();
        final List<Integer> tempProvs = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getCiv(this.iCivID).getNumOfProvinces(); ++i) {
            if (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(this.iCivID).getProvinceID(i))) {
                tempProvs.add(CFG.game.getCiv(this.iCivID).getProvinceID(i));
            }
        }
        while (tempProvs.size() > 0) {
            int tBest = 0;
            for (int j = 1; j < tempProvs.size(); ++j) {
                if (CFG.game.getProvince(tempProvs.get(tBest)).getProvinceStability() < CFG.game.getProvince(tempProvs.get(j)).getProvinceStability()) {
                    tBest = j;
                }
            }
            tempProvincesSorted.add(tempProvs.get(tBest));
            tempProvs.remove(tBest);
        }
        if (tempProvincesSorted.size() > 0) {
            menuElements.add(new Button_NS_Population(new Color(CFG.game.getCiv(this.iCivID).getR() / 255.0f, CFG.game.getCiv(this.iCivID).getG() / 255.0f, CFG.game.getCiv(this.iCivID).getB() / 255.0f, 1.0f), CFG.game.getCiv(this.iCivID).getCivName(), this.iCivID, CFG.langManager.get("Stability") + ": ", (int)(CFG.game.getCiv(this.iCivID).getStability() * 100.0f) + "%", Images.diplo_popstability, CFG.getColorStep(CFG.COLOR_TEXT_PROVINCE_STABILITY_MIN, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX, (int)(CFG.game.getCiv(this.iCivID).getStability() * 100.0f), 100, 1.0f), 0, tY, tempW) {});
            tY += menuElements.get(menuElements.size() - 1).getHeight();
            for (int i = tempProvincesSorted.size() - 1; i >= 0; --i) {
                menuElements.add(new Button_View_ProvinceStability(i, (CFG.game.getProvince(tempProvincesSorted.get(i)).getName().length() > 0) ? CFG.game.getProvince(tempProvincesSorted.get(i)).getName() : CFG.game.getCiv(this.iCivID).getCivName(), (int)tempProvincesSorted.get(i), 0, tY, CFG.CIV_INFO_MENU_WIDTH, (CFG.SPECTATOR_MODE || CFG.game.isAlly(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), this.iCivID)) && CFG.game.getCiv(CFG.game.getProvince(tempProvincesSorted.get(i)).getCivID()).isAssimilateOrganized(tempProvincesSorted.get(i))) {
                    @Override
                    protected void actionElement(final int iID) {
                        if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS && !CFG.SPECTATOR_MODE && this.getCurrent() == CFG.game.getActiveProvinceID() && CFG.game.getProvince(this.getCurrent()).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && !CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isAssimilateOrganized(this.getCurrent())) {
                            if (this.getCurrent() >= 0) {
                                CFG.menuManager.rebuildInGame_Assimilate(this.getCurrent());
                            }
                        }
                        else {
                            CFG.game.setActiveProvinceID(this.getCurrent());
                            CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
                            if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName().length() > 0) {
                                CFG.toast.setInView(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                            }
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
                ImageManager.getImage(Images.new_game_top_edge_title).draw2(oSB, Menu_InGame_View_ProvinceStability.this.getPosX() + iTranslateX, Menu_InGame_View_ProvinceStability.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_title).getHeight() - this.getHeight(), Menu_InGame_View_ProvinceStability.this.getWidth() + 2, this.getHeight(), true, false);
                oSB.setColor(new Color(CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX.r, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX.g, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX.b, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX.r, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX.g, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX.b, 0.375f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.451f, 0.329f, 0.11f, 1.0f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, Menu_InGame_View_ProvinceStability.this.getPosX() + iTranslateX, Menu_InGame_View_ProvinceStability.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), Menu_InGame_View_ProvinceStability.this.getWidth());
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_InGame_View_ProvinceStability.this.getPosX() + iTranslateX, Menu_InGame_View_ProvinceStability.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight(), Menu_InGame_View_ProvinceStability.this.getWidth(), 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_InGame_View_ProvinceStability.this.getPosX() + iTranslateX, Menu_InGame_View_ProvinceStability.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() - 1, Menu_InGame_View_ProvinceStability.this.getWidth(), 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, Menu_InGame_View_ProvinceStability.this.getPosX() + iTranslateX, Menu_InGame_View_ProvinceStability.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), Menu_InGame_View_ProvinceStability.this.getWidth() / 4, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, Menu_InGame_View_ProvinceStability.this.getPosX() + Menu_InGame_View_ProvinceStability.this.getWidth() - Menu_InGame_View_ProvinceStability.this.getWidth() / 4 + iTranslateX, Menu_InGame_View_ProvinceStability.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), Menu_InGame_View_ProvinceStability.this.getWidth() / 4, 1, true, false);
                oSB.setColor(Color.WHITE);
                ImageManager.getImage(Images.diplo_popstability).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, Menu_InGame_View_ProvinceStability.this.getPosY() - this.getHeight() / 2 - ImageManager.getImage(Images.diplo_popstability).getHeight() / 2);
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
        if (Menu_InGame_View_ProvinceStability.lTime + 175L >= System.currentTimeMillis()) {
            if (Menu_InGame_View_ProvinceStability.hideAnimation) {
                iTranslateX -= (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_View_ProvinceStability.lTime) / 175.0f));
            }
            else {
                iTranslateX += -this.getWidth() + (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_View_ProvinceStability.lTime) / 175.0f));
            }
            CFG.setRender_3(true);
        }
        else if (Menu_InGame_View_ProvinceStability.hideAnimation) {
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
        if (nHideAnimation != Menu_InGame_View_ProvinceStability.hideAnimation) {
            if (Menu_InGame_View_ProvinceStability.lTime > System.currentTimeMillis() - 175L) {
                Menu_InGame_View_ProvinceStability.lTime = System.currentTimeMillis() - (175L - (System.currentTimeMillis() - Menu_InGame_View_ProvinceStability.lTime));
            }
            else {
                Menu_InGame_View_ProvinceStability.lTime = System.currentTimeMillis();
            }
            CFG.setRender_3(true);
        }
        Menu_InGame_View_ProvinceStability.hideAnimation = nHideAnimation;
    }
    
    static {
        Menu_InGame_View_ProvinceStability.lTime = 0L;
        Menu_InGame_View_ProvinceStability.hideAnimation = true;
    }
}
