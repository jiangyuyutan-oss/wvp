// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_CivInfo_Stats_Opinions extends SliderMenu
{
    protected static int iACTIVE_VIEW_ID;
    
    protected Menu_InGame_CivInfo_Stats_Opinions() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int nPosY = 0;
        final int tempElemH = CFG.isAndroid() ? Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 4, (int)(CFG.BUTTON_HEIGHT * 0.6f)) : (CFG.TEXT_HEIGHT + CFG.PADDING * 4);
        menuElements.add(new Button_Diplomacy_Sort(Images.diplo_AZ, 0, CFG.PADDING, nPosY, (CFG.CIV_INFO_MENU_WIDTH - CFG.PADDING * 2) / 2, tempElemH, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SortByName"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_Diplomacy_Sort(Images.diplo_heart, 0, CFG.PADDING + (CFG.CIV_INFO_MENU_WIDTH - CFG.PADDING * 2) / 2, nPosY, CFG.CIV_INFO_MENU_WIDTH - CFG.PADDING * 2 - (CFG.CIV_INFO_MENU_WIDTH - CFG.PADDING * 2) / 2, tempElemH, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SortByOpinions"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        nPosY += tempElemH;
        try {
            if (Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID == -999) {
                Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID = 1;
            }
            else if (Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID == -1) {
                for (int i = CFG.game.getCivsSize() - 1; i > 0; --i) {
                    if (CFG.game.getCiv(CFG.game.getSortedCivsAZ(i - 1)).getNumOfProvinces() > 0 && CFG.getActiveCivInfo() != CFG.game.getSortedCivsAZ(i - 1)) {
                        menuElements.add(new Button_Diplomacy_Opinion2(CFG.game.getSortedCivsAZ(i - 1), (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), CFG.game.getSortedCivsAZ(i - 1)), (int)CFG.game.getCivRelation_OfCivB(CFG.game.getSortedCivsAZ(i - 1), CFG.getActiveCivInfo()), 0, 0, nPosY, CFG.CIV_INFO_MENU_WIDTH - 2, tempElemH, true));
                        nPosY += tempElemH;
                    }
                }
            }
            else if (Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID == 1) {
                for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                    if (CFG.game.getCiv(CFG.game.getSortedCivsAZ(i - 1)).getNumOfProvinces() > 0 && CFG.getActiveCivInfo() != CFG.game.getSortedCivsAZ(i - 1)) {
                        menuElements.add(new Button_Diplomacy_Opinion2(CFG.game.getSortedCivsAZ(i - 1), (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), CFG.game.getSortedCivsAZ(i - 1)), (int)CFG.game.getCivRelation_OfCivB(CFG.game.getSortedCivsAZ(i - 1), CFG.getActiveCivInfo()), 0, 0, nPosY, CFG.CIV_INFO_MENU_WIDTH - 2, tempElemH, true));
                        nPosY += tempElemH;
                    }
                }
            }
            else if (Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID == 2) {
                final List<Integer> tempC = new ArrayList<Integer>();
                for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                    if (CFG.game.getCiv(CFG.game.getSortedCivsAZ(j - 1)).getNumOfProvinces() > 0 && CFG.getActiveCivInfo() != CFG.game.getSortedCivsAZ(j - 1)) {
                        tempC.add(CFG.game.getSortedCivsAZ(j - 1));
                    }
                }
                while (tempC.size() > 0) {
                    int tempAddID = 0;
                    for (int k = 1; k < tempC.size(); ++k) {
                        if (CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempC.get(tempAddID)) < CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempC.get(k))) {
                            tempAddID = k;
                        }
                    }
                    menuElements.add(new Button_Diplomacy_Opinion2(tempC.get(tempAddID), (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempC.get(tempAddID)), (int)CFG.game.getCivRelation_OfCivB(tempC.get(tempAddID), CFG.getActiveCivInfo()), 0, 0, nPosY, CFG.CIV_INFO_MENU_WIDTH - 2, tempElemH, true));
                    nPosY += tempElemH;
                    tempC.remove(tempAddID);
                }
            }
            else {
                final List<Integer> tempC = new ArrayList<Integer>();
                for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                    if (CFG.game.getCiv(CFG.game.getSortedCivsAZ(j - 1)).getNumOfProvinces() > 0 && CFG.getActiveCivInfo() != CFG.game.getSortedCivsAZ(j - 1)) {
                        tempC.add(CFG.game.getSortedCivsAZ(j - 1));
                    }
                }
                while (tempC.size() > 0) {
                    int tempAddID = 0;
                    for (int k = 1; k < tempC.size(); ++k) {
                        if (CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempC.get(tempAddID)) > CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempC.get(k))) {
                            tempAddID = k;
                        }
                    }
                    menuElements.add(new Button_Diplomacy_Opinion2(tempC.get(tempAddID), (int)CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), tempC.get(tempAddID)), (int)CFG.game.getCivRelation_OfCivB(tempC.get(tempAddID), CFG.getActiveCivInfo()), 0, 0, nPosY, CFG.CIV_INFO_MENU_WIDTH - 2, tempElemH, true));
                    nPosY += tempElemH;
                    tempC.remove(tempAddID);
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {}
        this.initMenu(null, 0, ImageManager.getImage(Images.new_game_top).getHeight() + CFG.PADDING * 4 + (int)(CFG.TEXT_HEIGHT * 0.6f) + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4, CFG.CIV_INFO_MENU_WIDTH, tempElemH * 8, menuElements, false, false);
        this.updateLanguage();
        for (int i = 0; i < this.getMenuElementsSize(); ++i) {
            this.getMenuElement(i).setCurrent(i % 2);
        }
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_InGame_CivInfo.lTime + 175L >= System.currentTimeMillis()) {
            if (Menu_InGame_CivInfo.hideAnimation) {
                iTranslateX -= (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CivInfo.lTime) / 175.0f));
            }
            else {
                iTranslateX += -this.getWidth() + (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CivInfo.lTime) / 175.0f));
            }
            CFG.setRender_3(true);
        }
        else if (Menu_InGame_CivInfo.hideAnimation) {
            super.setVisible(false);
            return;
        }
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth(), this.getHeight() + 2, true, false);
        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(Color.WHITE);
        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight() + 1, this.getWidth() - 2, 1);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + 1 + this.getHeight(), this.getWidth() - 2, 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + 2 + this.getHeight(), this.getWidth(), 1);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_InGame_CivInfo();
    }
    
    @Override
    protected void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                if (Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID == 1) {
                    Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID = -1;
                }
                else {
                    Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID = 1;
                }
                CFG.menuManager.rebuildInGame_Civ_Info_Opinions();
            }
            case 1: {
                if (Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID == 2) {
                    Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID = -2;
                }
                else {
                    Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID = 2;
                }
                CFG.menuManager.rebuildInGame_Civ_Info_Opinions();
            }
            default: {
                CFG.setActiveCivInfo(this.getMenuElement(iID).getCurrent());
                CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.getActiveCivInfo()).getCapitalProvinceID());
                CFG.updateActiveCivInfo_InGame();
            }
        }
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        if (visible) {
            super.setVisible(visible);
        }
    }
    
    @Override
    protected void actionClose() {
        super.setVisible(false);
    }
    
    @Override
    protected void setPosY(final int iPosY) {
        super.setPosY(iPosY);
        if (this.getPosY() + this.getHeight() > CFG.GAME_HEIGHT) {
            this.setHeight(Math.max(CFG.GAME_HEIGHT - this.getPosY(), CFG.BUTTON_HEIGHT / 2));
        }
        final int tempElemH = CFG.isAndroid() ? Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 4, (int)(CFG.BUTTON_HEIGHT * 0.6f)) : (CFG.TEXT_HEIGHT + CFG.PADDING * 4);
        this.setHeight(Math.min(this.getHeight(), tempElemH * 6));
        this.updateMenuElements_IsInView();
    }
    
    static {
        Menu_InGame_CivInfo_Stats_Opinions.iACTIVE_VIEW_ID = -999;
    }
}
