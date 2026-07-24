// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Menu_InGame_FormableCiv_Provinces_TodayPartOf extends SliderMenu
{
    protected Menu_InGame_FormableCiv_Provinces_TodayPartOf() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tMenuWidth = CFG.CIV_INFO_MENU_WIDTH * 3 / 4;
        final int tElementH = Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 4, CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2);
        int tPosY = 0;
        final List<Integer> tempPartOf = new ArrayList<Integer>();
        final List<Integer> tempProvinces = new ArrayList<Integer>();
        int nFormableCivMapProvinces = 0;
        if (CFG.FOG_OF_WAR == 2) {
            int i = 0;
            int iPartOfSize = 0;
            while (i < CFG.formableCivs_GameData.getProvincesSize()) {
                if (!CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getSeaProvince() && CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getWasteland() < 0 && CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getCivID() > 0) {
                    boolean tAdd = true;
                    final int tempCivID = CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.formableCivs_GameData.getProvinceID(i)) ? CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getCivID() : -1;
                    for (int j = 0; j < iPartOfSize; ++j) {
                        if (tempPartOf.get(j) == tempCivID) {
                            tAdd = false;
                            tempProvinces.set(j, tempProvinces.get(j) + 1);
                            break;
                        }
                    }
                    if (tAdd) {
                        tempPartOf.add(tempCivID);
                        tempProvinces.add(1);
                        ++iPartOfSize;
                    }
                    ++nFormableCivMapProvinces;
                }
                ++i;
            }
        }
        else {
            int i = 0;
            int iPartOfSize = 0;
            while (i < CFG.formableCivs_GameData.getProvincesSize()) {
                if (!CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getSeaProvince() && CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getWasteland() < 0 && CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getCivID() > 0) {
                    boolean tAdd = true;
                    for (int k = 0; k < iPartOfSize; ++k) {
                        if (tempPartOf.get(k) == CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getCivID()) {
                            tAdd = false;
                            tempProvinces.set(k, tempProvinces.get(k) + 1);
                            break;
                        }
                    }
                    if (tAdd) {
                        tempPartOf.add(CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getCivID());
                        tempProvinces.add(1);
                        ++iPartOfSize;
                    }
                    ++nFormableCivMapProvinces;
                }
                ++i;
            }
        }
        int i = 0;
        for (int iSize = tempPartOf.size(); i < iSize; ++i) {
            for (int l = i + 1; l < iSize; ++l) {
                if (tempProvinces.get(i) < tempProvinces.get(l)) {
                    int tRev = tempPartOf.get(i);
                    tempPartOf.set(i, tempPartOf.get(l));
                    tempPartOf.set(l, tRev);
                    tRev = tempProvinces.get(i);
                    tempProvinces.set(i, tempProvinces.get(l));
                    tempProvinces.set(l, tRev);
                }
            }
        }
        for (i = 0; i < tempPartOf.size(); ++i) {
            menuElements.add(new Button_TodayPartOf(tempPartOf.get(i), CFG.getPercentage(tempProvinces.get(i), nFormableCivMapProvinces, 4), 0, tPosY, tMenuWidth, tElementH, true));
            tPosY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT / 2, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                oSB.setColor(CFG.COLOR_GRADIENT_DARK_BLUE);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, this.getHeight(), true, false);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.35f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 2 + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, this.getHeight(), true, false);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY + 2 - this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, true, false);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.8f) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)(this.getHeight() - this.getTextHeight() * 0.8f) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, CFG.GAME_WIDTH - tMenuWidth, Math.max(CFG.BUTTON_HEIGHT * 4 / 5, Math.max(CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4, (CFG.TEXT_HEIGHT + CFG.PADDING) * 2 + CFG.PADDING)) + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT / 2, tMenuWidth, Math.min(CFG.GAME_HEIGHT - (Math.max(CFG.BUTTON_HEIGHT * 4 / 5, Math.max(CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4, (CFG.TEXT_HEIGHT + CFG.PADDING) * 2 + CFG.PADDING)) + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT / 2), menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING), menuElements, true, false);
        for (i = 0; i < this.getMenuElementsSize(); ++i) {
            this.getMenuElement(i).setCurrent(i % 2);
        }
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getTitle().setText(CFG.langManager.get("TodayPartOf"));
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void actionElement(final int iID) {
        try {
            if (CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID == this.getMenuElement(iID).getCurrent()) {
                CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
            }
            else {
                CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = this.getMenuElement(iID).getCurrent();
            }
            for (int i = 0; i < CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID).getNumOfProvinces(); ++i) {
                CFG.game.getProvince(CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID).getProvinceID(i)).setFromCivID(0);
            }
            CFG.toast.setInView(CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID).getCivName());
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
            CFG.toast.setInView(CFG.langManager.get("Undiscovered"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
        }
    }
}
