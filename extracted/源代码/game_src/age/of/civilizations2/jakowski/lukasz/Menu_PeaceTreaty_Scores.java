// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Menu_PeaceTreaty_Scores extends SliderMenu
{
    protected final float FONT_SCALE = 0.8f;
    
    protected Menu_PeaceTreaty_Scores() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tMenuWidth = CFG.CIV_INFO_MENU_WIDTH * 2 / 5;
        final int tElementH = Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 4, CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4);
        int tPosY = 0;
        boolean playerIsDefender = false;
        for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.size(); ++i) {
            if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).iCivID == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                playerIsDefender = true;
                break;
            }
        }
        final List<Integer> lSortedDefenders = new ArrayList<Integer>();
        final List<Integer> tempDefenders = new ArrayList<Integer>();
        final List<Integer> lSortedAggressors = new ArrayList<Integer>();
        final List<Integer> tempAggressors = new ArrayList<Integer>();
        for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.size(); ++j) {
            tempDefenders.add(j);
        }
        while (tempDefenders.size() > 0) {
            int iBest = 0;
            for (int k = 1; k < tempDefenders.size(); ++k) {
                if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(tempDefenders.get(iBest)).iVictoryPointsLeft < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(tempDefenders.get(k)).iVictoryPointsLeft) {
                    iBest = k;
                }
            }
            lSortedDefenders.add(tempDefenders.get(iBest));
            tempDefenders.remove(iBest);
        }
        for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.size(); ++j) {
            tempAggressors.add(j);
        }
        while (tempAggressors.size() > 0) {
            int iBest = 0;
            for (int k = 1; k < tempAggressors.size(); ++k) {
                if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(tempAggressors.get(iBest)).iVictoryPointsLeft < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(tempAggressors.get(k)).iVictoryPointsLeft) {
                    iBest = k;
                }
            }
            lSortedAggressors.add(tempAggressors.get(iBest));
            tempAggressors.remove(iBest);
        }
        if (playerIsDefender) {
            for (int j = 0; j < lSortedDefenders.size(); ++j) {
                menuElements.add(new Text_PeaceTreaty_Scores(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(lSortedDefenders.get(j)).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(lSortedDefenders.get(j)).iVictoryPointsLeft, 0, tPosY, tMenuWidth - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            for (int j = 0; j < lSortedAggressors.size(); ++j) {
                menuElements.add(new Text_PeaceTreaty_Scores(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(lSortedAggressors.get(j)).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(lSortedAggressors.get(j)).iVictoryPointsLeft, 0, tPosY, tMenuWidth - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        else {
            for (int j = 0; j < lSortedAggressors.size(); ++j) {
                menuElements.add(new Text_PeaceTreaty_Scores(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(lSortedAggressors.get(j)).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(lSortedAggressors.get(j)).iVictoryPointsLeft, 0, tPosY, tMenuWidth - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            for (int j = 0; j < lSortedDefenders.size(); ++j) {
                menuElements.add(new Text_PeaceTreaty_Scores(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(lSortedDefenders.get(j)).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(lSortedDefenders.get(j)).iVictoryPointsLeft, 0, tPosY, tMenuWidth - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        final int tempPosY = Math.max(Math.max(CFG.BUTTON_HEIGHT * 4 / 5, Math.max(CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4, (CFG.TEXT_HEIGHT + CFG.PADDING) * 2 + CFG.PADDING)) + CFG.PADDING * 2, CFG.BUTTON_HEIGHT + CFG.PADDING);
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT / 2, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 1.0f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, this.getHeight(), false, false);
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.4f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, this.getHeight(), false, false);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.35f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, this.getHeight(), false, false);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY + 1 - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, false, false);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.7f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY + 1 - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, false, false);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY + 2 - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, false, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, false, false);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.8f) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)(this.getHeight() - this.getTextHeight() * 0.8f) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, 0, tempPosY + CFG.BUTTON_HEIGHT / 2, tMenuWidth, Math.min(tElementH * 6, menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight()), menuElements, true, false);
        for (int k = 0; k < this.getMenuElementsSize(); ++k) {
            this.getMenuElement(k).setCurrent(k % 2);
        }
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getTitle().setText(CFG.langManager.get("Score"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.draw(oSB, iTranslateX, 1 + iTranslateY, sliderMenuIsActive);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX + CFG.PADDING, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void drawCloseButton(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        this.getCloseButtonImage(sliderMenuIsActive).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btn_close).getWidth() * 3 / 5 + iTranslateX, this.getPosY() - this.getTitle().getHeight() - ImageManager.getImage(Images.btn_close).getHeight() + iTranslateY, ImageManager.getImage(Images.btn_close).getWidth() * 3 / 5, ImageManager.getImage(Images.btn_close).getHeight() * 3 / 5);
    }
    
    @Override
    protected void actionElement(final int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }
}
