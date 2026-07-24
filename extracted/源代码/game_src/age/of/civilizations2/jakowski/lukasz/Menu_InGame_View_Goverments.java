// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Menu_InGame_View_Goverments extends SliderMenu
{
    protected static final int ANIMATION_TIME = 175;
    protected static long lTime;
    protected static boolean hideAnimation;
    
    protected Menu_InGame_View_Goverments() {
        final int tempW = CFG.CIV_INFO_MENU_WIDTH;
        int tY = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final List<Integer> tempGoverments = new ArrayList<Integer>();
        final List<Integer> tempGovermentsIDs = new ArrayList<Integer>();
        final List<Integer> tSorted = new ArrayList<Integer>();
        try {
            for (int i = 0; i < CFG.ideologiesManager.getIdeologiesSize(); ++i) {
                tempGoverments.add(0);
                tempGovermentsIDs.add(i);
            }
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0 && (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i))) {
                    tempGoverments.set(CFG.game.getCiv(i).getIdeologyID(), tempGoverments.get(CFG.game.getCiv(i).getIdeologyID()) + 1);
                }
            }
            while (tempGovermentsIDs.size() > 0) {
                int tBest = 0;
                for (int j = 1; j < tempGovermentsIDs.size(); ++j) {
                    if (tempGoverments.get(tempGovermentsIDs.get(j)) > tempGoverments.get(tempGovermentsIDs.get(tBest))) {
                        tBest = j;
                    }
                }
                tSorted.add(tempGovermentsIDs.get(tBest));
                tempGovermentsIDs.remove(tBest);
            }
            for (int i = tSorted.size() - 1; i >= 0; --i) {
                if (tempGoverments.get(tSorted.get(i)) == 0) {
                    tSorted.remove(i);
                }
            }
            if (tSorted.size() > 0) {
                for (int i = 0; i < tSorted.size(); ++i) {
                    menuElements.add(new Button_NS_Goverments(CFG.ideologiesManager.getIdeology(tSorted.get(i)).getColor(), CFG.ideologiesManager.getIdeology(tSorted.get(i)).getName(), (int)tSorted.get(i), CFG.langManager.get("Civilizations") + ": ", CFG.getNumberWithSpaces("" + tempGoverments.get(tSorted.get(i))), Images.provinces, CFG.COLOR_TEXT_NUM_OF_PROVINCES, 0, tY, tempW) {});
                    tY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
            else {
                menuElements.add(new Text_Scale(CFG.langManager.get("NoData"), -1, 0, tY, tempW, CFG.BUTTON_HEIGHT * 3 / 4, 0.75f));
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
        this.initMenu(new SliderMenuTitle(CFG.langManager.get("Governments"), CFG.BUTTON_HEIGHT * 3 / 5, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.new_game_top_edge_title).draw2(oSB, Menu_InGame_View_Goverments.this.getPosX() + iTranslateX, Menu_InGame_View_Goverments.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_title).getHeight() - this.getHeight(), Menu_InGame_View_Goverments.this.getWidth() + 2, this.getHeight(), true, false);
                oSB.setColor(new Color(0.28235295f, 0.5294118f, 0.37254903f, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(0.28235295f, 0.5294118f, 0.37254903f, 0.375f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.451f, 0.329f, 0.11f, 1.0f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, Menu_InGame_View_Goverments.this.getPosX() + iTranslateX, Menu_InGame_View_Goverments.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), Menu_InGame_View_Goverments.this.getWidth());
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_InGame_View_Goverments.this.getPosX() + iTranslateX, Menu_InGame_View_Goverments.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight(), Menu_InGame_View_Goverments.this.getWidth(), 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_InGame_View_Goverments.this.getPosX() + iTranslateX, Menu_InGame_View_Goverments.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() - 1, Menu_InGame_View_Goverments.this.getWidth(), 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, Menu_InGame_View_Goverments.this.getPosX() + iTranslateX, Menu_InGame_View_Goverments.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), Menu_InGame_View_Goverments.this.getWidth() / 4, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, Menu_InGame_View_Goverments.this.getPosX() + Menu_InGame_View_Goverments.this.getWidth() - Menu_InGame_View_Goverments.this.getWidth() / 4 + iTranslateX, Menu_InGame_View_Goverments.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), Menu_InGame_View_Goverments.this.getWidth() / 4, 1, true, false);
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
        if (Menu_InGame_View_Goverments.lTime + 175L >= System.currentTimeMillis()) {
            if (Menu_InGame_View_Goverments.hideAnimation) {
                iTranslateX -= (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_View_Goverments.lTime) / 175.0f));
            }
            else {
                iTranslateX += -this.getWidth() + (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_View_Goverments.lTime) / 175.0f));
            }
            CFG.setRender_3(true);
        }
        else if (Menu_InGame_View_Goverments.hideAnimation) {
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
        if (nHideAnimation != Menu_InGame_View_Goverments.hideAnimation) {
            if (Menu_InGame_View_Goverments.lTime > System.currentTimeMillis() - 175L) {
                Menu_InGame_View_Goverments.lTime = System.currentTimeMillis() - (175L - (System.currentTimeMillis() - Menu_InGame_View_Goverments.lTime));
            }
            else {
                Menu_InGame_View_Goverments.lTime = System.currentTimeMillis();
            }
            CFG.setRender_3(true);
        }
        Menu_InGame_View_Goverments.hideAnimation = nHideAnimation;
    }
    
    static {
        Menu_InGame_View_Goverments.lTime = 0L;
        Menu_InGame_View_Goverments.hideAnimation = true;
    }
}
