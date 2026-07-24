// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Menu_PeaceTreaty_Provinces extends SliderMenu
{
    protected Menu_PeaceTreaty_Provinces() {
        final int tempW = CFG.CIV_INFO_MENU_WIDTH;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tY = 0;
        menuElements.add(new Slider_FlagAction_Date(CFG.langManager.get("Truce"), CFG.PADDING, tY, tempW - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2 + CFG.PADDING * 4, 30, 75, CFG.peaceTreatyData.peaceTreatyGameData.TRUCE_LENGTH, 0.65f) {
            @Override
            protected String getDrawText() {
                return CFG.langManager.get("TurnsX", this.getCurrent());
            }
            
            @Override
            protected int getSliderHeight() {
                return CFG.PADDING * 2;
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.peaceTreatyData.peaceTreatyGameData.TRUCE_LENGTH = this.getCurrent();
            }
            
            @Override
            protected Color getColorLEFT() {
                return new Color(0.06666667f, 0.24705882f, 0.5058824f, 0.75f);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.size(); ++i) {
            menuElements.add(new Button_PeaceTreaty_Demands_TakeAll(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).iCivID, 0, tY, tempW - CFG.BUTTON_WIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
            menuElements.add(new Button_PeaceTreaty_Demands_TakeAll_VicPoints(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).getVictoryPointsTotal(), tempW - CFG.BUTTON_WIDTH, tY, CFG.BUTTON_WIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
            menuElements.add(new Button_PeaceTreaty_Demands_Vassalize(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).iWillBecomeVassalOfCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).iCivID, 0, tY, tempW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, true));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
            menuElements.add(new Button_PeaceTreaty_Demands_WarReparations(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).iPaysWarReparationsToCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).iCivID, 0, tY, tempW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, true));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
            for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.size(); ++j) {
                menuElements.add(new Button_PeaceTreaty_Demands_ReleaseVassal(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.get(j).iReleasesToCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.get(j).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.get(j).getScoreValue(), 0, tY, tempW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, true));
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).showProvinces) {
                for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).lProvincesLost.size(); ++j) {
                    menuElements.add(new Button_PeaceTreaty_Demands_Province(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).lProvincesLost.get(j), 0, tY, tempW - CFG.BUTTON_HEIGHT, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
                    menuElements.add(new Button_PeaceTreaty_Demands_Localize(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(i).lProvincesLost.get(j), tempW - CFG.BUTTON_HEIGHT, tY, CFG.BUTTON_HEIGHT, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
                    tY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
        }
        for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.size(); ++i) {
            menuElements.add(new Button_PeaceTreaty_Demands_TakeAll(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).iCivID, 0, tY, tempW - CFG.BUTTON_WIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
            menuElements.add(new Button_PeaceTreaty_Demands_TakeAll_VicPoints(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).getVictoryPointsTotal(), tempW - CFG.BUTTON_WIDTH, tY, CFG.BUTTON_WIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
            menuElements.add(new Button_PeaceTreaty_Demands_Vassalize(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).iWillBecomeVassalOfCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).iCivID, 0, tY, tempW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, true));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
            menuElements.add(new Button_PeaceTreaty_Demands_WarReparations(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).iPaysWarReparationsToCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).iCivID, 0, tY, tempW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, true));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
            for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.size(); ++j) {
                menuElements.add(new Button_PeaceTreaty_Demands_ReleaseVassal(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.get(j).iReleasesToCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.get(j).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).iCivID, CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.get(j).getScoreValue(), 0, tY, tempW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, true));
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).showProvinces) {
                for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).lProvincesLost.size(); ++j) {
                    menuElements.add(new Button_PeaceTreaty_Demands_Province(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).lProvincesLost.get(j), 0, tY, tempW - CFG.BUTTON_HEIGHT, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
                    menuElements.add(new Button_PeaceTreaty_Demands_Localize(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(i).lProvincesLost.get(j), tempW - CFG.BUTTON_HEIGHT, tY, CFG.BUTTON_HEIGHT, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true));
                    tY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
        }
        for (int i = 0; i < menuElements.size(); ++i) {
            menuElements.get(i).setCurrent(i % 4 / 2);
        }
        final int tempPosY = Math.max(Math.max(CFG.BUTTON_HEIGHT * 4 / 5, Math.max(CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4, (CFG.TEXT_HEIGHT + CFG.PADDING) * 2 + CFG.PADDING)) + CFG.PADDING * 2, CFG.BUTTON_HEIGHT + CFG.PADDING);
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX - 2 + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth + 2, this.getHeight());
                oSB.setColor(new Color(0.23529412f, 0.3137255f, 0.4117647f, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(0.23529412f, 0.3137255f, 0.4117647f, 0.375f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + iTranslateX, nPosY - CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight(), nWidth, CFG.PADDING, false, true);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.55f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, 1, true, false);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + (int)(nWidth - this.getTextWidth() * 0.8f) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)(this.getHeight() - this.getTextHeight() * 0.8f) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, CFG.GAME_WIDTH - tempW, tempPosY + CFG.BUTTON_HEIGHT * 3 / 4, tempW, Math.min((menuElements.size() > 0) ? (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING) : CFG.PADDING, CFG.GAME_HEIGHT - (tempPosY + CFG.BUTTON_HEIGHT * 3 / 4) - CFG.BUTTON_HEIGHT), menuElements, true, true);
        this.updateLanguage();
        this.getMenuElement(0).setCurrent(CFG.peaceTreatyData.peaceTreatyGameData.TRUCE_LENGTH);
    }
    
    @Override
    protected void updateLanguage() {
        this.getTitle().setText(CFG.langManager.get("MakeDemands"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_Civilization_Info.lTime + 250L >= System.currentTimeMillis()) {
            iTranslateX += this.getWidth() - (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_Civilization_Info.lTime) / 250.0f));
            CFG.setRender_3(true);
        }
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth() + 4, this.getHeight(), false, true);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight(), this.getWidth() + 2);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getHeight(), this.getWidth() + 2, 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() + this.getHeight(), this.getWidth() + 2);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void actionElement(final int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }
    
    @Override
    protected void actionClose() {
        this.setVisible(false);
        CFG.menuManager.hidePeaceTreatyProvinces();
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        if (visible && !this.getVisible()) {
            Menu_Civilization_Info.lTime = System.currentTimeMillis();
        }
        super.setVisible(visible);
    }
}
