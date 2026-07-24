// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Menu_Civilization_Info_Diplomacy extends SliderMenu
{
    protected Menu_Civilization_Info_Diplomacy() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tPosY = 0;
        final List<Integer> tData = new ArrayList<Integer>();
        if (CFG.getActiveCivInfo() > 0) {
            menuElements.add(new Button_Diplomacy_Wiki_Civ(CFG.getActiveCivInfo(), (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()), 0, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, true) {});
            tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && (int)CFG.game.getCivRelation_OfCivB(i, CFG.getActiveCivInfo()) == -100 && CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_war, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID() > 0) {
                tData.clear();
                for (int i = 0; i < CFG.game.getAlliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()).getCivilizationsSize(); ++i) {
                    if (CFG.game.getAlliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()).getCivilization(i) != CFG.getActiveCivInfo()) {
                        tData.add(CFG.game.getAlliance(CFG.game.getCiv(CFG.getActiveCivInfo()).getAllianceID()).getCivilization(i));
                    }
                }
                if (tData.size() > 0) {
                    menuElements.add(new Button_Diplomacy(Images.diplo_alliance, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                    tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                }
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getCiv(i).getPuppetOfCivID() == CFG.getActiveCivInfo()) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_vassal, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getCivTruce(i, CFG.getActiveCivInfo()) > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_truce, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getDefensivePact(i, CFG.getActiveCivInfo()) > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_defensive_pact, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getCivNonAggressionPact(i, CFG.getActiveCivInfo()) > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_non_aggression, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getGuarantee(i, CFG.getActiveCivInfo()) > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_guarantee_has, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getGuarantee(CFG.getActiveCivInfo(), i) > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_guarantee_gives, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getMilitaryAccess(i, CFG.getActiveCivInfo()) > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_access_has, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (i != CFG.getActiveCivInfo() && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getMilitaryAccess(CFG.getActiveCivInfo(), i) > 0) {
                    tData.add(i);
                }
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_guarantee_gives, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            final List<Integer> tempOpinions = new ArrayList<Integer>();
            final List<Integer> tempSortedIDs = new ArrayList<Integer>();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                if (CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.getActiveCivInfo() != j) {
                    tempOpinions.add(j);
                }
            }
            while (tempOpinions.size() > 0) {
                int highestID = 0;
                for (int k = 1; k < tempOpinions.size(); ++k) {
                    if (CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempOpinions.get(highestID)) > CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempOpinions.get(k))) {
                        highestID = k;
                    }
                }
                tempSortedIDs.add(tempOpinions.get(highestID));
                tempOpinions.remove(highestID);
            }
            tData.clear();
            for (int j = tempSortedIDs.size() - 1, l = 0; j >= 0 && l < 4 && CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempSortedIDs.get(j)) >= 25.0f; --j, ++l) {
                tData.add(tempSortedIDs.get(j));
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy(Images.diplo_heart, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            tData.clear();
            for (int j = 0; j < CFG.game.getCiv(CFG.getActiveCivInfo()).getHatedCivsSize(); ++j) {
                tData.add(CFG.game.getCiv(CFG.getActiveCivInfo()).getHatedCiv(j).iCivID);
            }
            if (tData.size() > 0) {
                menuElements.add(new Button_Diplomacy_InGame(Images.diplo_rivals, tData, 2, tPosY, CFG.CIV_INFO_MENU_WIDTH - 2));
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        this.initMenu(new SliderMenuTitle(null, CFG.TEXT_HEIGHT + CFG.PADDING * 2, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, Menu_Civilization_Info_Diplomacy.this.getPosX() + iTranslateX, Menu_Civilization_Info_Diplomacy.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() - this.getHeight(), Menu_Civilization_Info_Diplomacy.this.getWidth(), this.getHeight());
                CFG.drawRect_InfoBox_Right_Title(oSB, Menu_Civilization_Info_Diplomacy.this.getPosX() + 2 + iTranslateX, Menu_Civilization_Info_Diplomacy.this.getPosY() - this.getHeight(), Menu_Civilization_Info_Diplomacy.this.getWidth(), this.getHeight());
                CFG.fontMain.getData().setScale(0.7f);
                CFG.drawTextWithShadow(oSB, this.getText(), nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.7f) / 2 + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f) / 2, CFG.COLOR_TEXT_CIV_INFO_TITLE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, CFG.GAME_WIDTH - CFG.CIV_INFO_MENU_WIDTH, ImageManager.getImage(Images.new_game_top).getHeight() + CFG.PADDING * 4 + (int)(CFG.TEXT_HEIGHT * 0.6f) + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4, CFG.CIV_INFO_MENU_WIDTH, (CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2) * 3, menuElements, false, false);
        this.updateLanguage();
        for (int i = 0; i < this.getMenuElementsSize(); ++i) {
            this.getMenuElement(i).setMax(i % 2);
        }
    }
    
    @Override
    protected void updateLanguage() {
        this.getTitle().setText(CFG.langManager.get("Diplomacy"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_Civilization_Info.lTime + 250L >= System.currentTimeMillis()) {
            iTranslateX += this.getWidth() - (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_Civilization_Info.lTime) / 250.0f));
            CFG.setRender_3(true);
        }
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth(), this.getHeight() + 2);
        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(Color.WHITE);
        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_CreateNewGame_CivInfo();
    }
    
    @Override
    protected void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                this.getMenuElement(iID).actionElement(iID);
                break;
            }
        }
    }
}
