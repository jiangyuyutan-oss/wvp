// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class Menu_CreateScenario_SetUpArmy_Civs extends SliderMenu
{
    private List<Integer> lCivs;
    
    private final void addCiv(final int nCivID) {
        for (int i = 0; i < this.lCivs.size(); ++i) {
            if (this.lCivs.get(i) == nCivID) {
                return;
            }
        }
        this.lCivs.add(nCivID);
    }
    
    protected Menu_CreateScenario_SetUpArmy_Civs() {
        this.lCivs = new ArrayList<Integer>();
        final int tempW = CFG.CIV_INFO_MENU_WIDTH * 4 / 5;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        if (CFG.game.getSelectedProvinces().getProvincesSize() == 0 && CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                this.lCivs.add(CFG.game.getSortedCivsAZ(i - 1));
            }
        }
        else {
            for (int i = 0; i < CFG.game.getSelectedProvinces().getProvincesSize(); ++i) {
                if (CFG.game.getCiv(CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getCivID()).getAllianceID() > 0) {
                    for (int j = 0; j < CFG.game.getAlliance(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getCivID()).getAllianceID()).getCivilizationsSize(); ++j) {
                        this.addCiv(CFG.game.getAlliance(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getCivID()).getAllianceID()).getCivilization(j));
                    }
                }
                if (CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getCivID() != CFG.game.getCiv(CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getCivID()).getPuppetOfCivID()) {
                    this.addCiv(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getCivID()).getPuppetOfCivID());
                }
                for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                    if (CFG.game.getCiv(j).getPuppetOfCivID() == CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getCivID()) {}
                }
            }
        }
        for (int i = 0; i < this.lCivs.size(); ++i) {
            menuElements.add(new Button_New_Game_Players_CivID(this.lCivs.get(i), CFG.game.getCiv(this.lCivs.get(i)).getCivName(), CFG.PADDING, CFG.PADDING, (i > 0) ? (menuElements.get(i - 1).getPosY() + menuElements.get(i - 1).getHeight() + CFG.PADDING) : CFG.PADDING, tempW - CFG.PADDING * 2, true));
        }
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
        }, CFG.GAME_WIDTH - tempW, CFG.BUTTON_HEIGHT * 2 + CFG.PADDING * 4 + CFG.PADDING + CFG.BUTTON_HEIGHT * 3 / 4, tempW, Math.min((menuElements.size() > 0) ? (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING) : CFG.PADDING, CFG.GAME_HEIGHT - (CFG.BUTTON_HEIGHT * 2 + CFG.PADDING * 4 + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT / 2) - CFG.BUTTON_HEIGHT * 2 - CFG.PADDING * 4 - CFG.BUTTON_HEIGHT - CFG.PADDING * 2), menuElements, true, true);
        if (this.lCivs.size() == 0) {
            this.setVisible(false);
        }
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getTitle().setText(CFG.langManager.get("Civilizations"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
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
        boolean rebuildSliders = false;
        if (CFG.game.getSelectedProvinces().getProvincesSize() == 0 && CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
            if (this.tryAddArmy(CFG.game.getActiveProvinceID(), this.getMenuElement(iID).getCurrent())) {
                rebuildSliders = true;
            }
        }
        else {
            for (int i = 0; i < CFG.game.getSelectedProvinces().getProvincesSize(); ++i) {
                if (this.tryAddArmy(CFG.game.getSelectedProvinces().getProvince(i), this.getMenuElement(iID).getCurrent())) {
                    rebuildSliders = true;
                }
            }
        }
        if (rebuildSliders) {
            CFG.menuManager.rebuildCreateScenario_SetUpArmies_Sliders();
        }
    }
    
    private final boolean tryAddArmy(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince()) {
            if (CFG.game.getProvince(nProvinceID).getArmyCivID(nCivID) == 0) {
                CFG.game.getProvince(nProvinceID).updateArmy(nCivID, 500);
                return true;
            }
        }
        else {
            boolean addArmy = false;
            if (CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getAllianceID() == CFG.game.getCiv(nCivID).getAllianceID()) {
                addArmy = true;
            }
            if (CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID() == nCivID) {
                addArmy = true;
            }
            if (addArmy && CFG.game.getProvince(nProvinceID).getArmyCivID(nCivID) == 0) {
                CFG.game.getProvince(nProvinceID).updateArmy(nCivID, 500);
                return true;
            }
        }
        return false;
    }
}
