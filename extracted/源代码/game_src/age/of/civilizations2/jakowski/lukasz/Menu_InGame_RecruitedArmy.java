// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_RecruitedArmy extends SliderMenu
{
    protected static int iSort;
    
    protected final int getRecruitedArmy(final int nCivID) {
        return (CFG.SPECTATOR_MODE || CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == CFG.game.getSortedCivsAZ(nCivID - 1) || (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getSortedCivsAZ(nCivID - 1)).getAllianceID()) || CFG.game.getCiv(CFG.game.getSortedCivsAZ(nCivID - 1)).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) ? CFG.game.getCiv(CFG.game.getSortedCivsAZ(nCivID - 1)).civGameData.iRecruitedArmy : -1;
    }
    
    protected final int getRecruitedArmy_2(final int nCivID) {
        return (CFG.SPECTATOR_MODE || CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == nCivID || (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() == CFG.game.getCiv(nCivID).getAllianceID()) || CFG.game.getCiv(nCivID).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) ? CFG.game.getCiv(nCivID).civGameData.iRecruitedArmy : -1;
    }
    
    protected Menu_InGame_RecruitedArmy(final int tInit) {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tempWidth = (int)(CFG.CIV_INFO_MENU_WIDTH * 1.5f);
        final int tempMenuPosY = ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3 / 5 + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 4 + CFG.PADDING * 2;
        if (tempWidth > CFG.GAME_WIDTH) {
            tempWidth = CFG.GAME_WIDTH - CFG.PADDING * 2;
        }
        this.initMenu(null, CFG.GAME_WIDTH * 3 / 4 - tempWidth / 2 + CFG.PADDING * 2, tempMenuPosY, tempWidth, CFG.GAME_HEIGHT * 3 / 5, menuElements, false, false);
    }
    
    protected Menu_InGame_RecruitedArmy() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tPosY = CFG.PADDING + CFG.TEXT_HEIGHT + CFG.PADDING * 4;
        int tempWidth = (int)(CFG.CIV_INFO_MENU_WIDTH * 1.5f);
        if (tempWidth > CFG.GAME_WIDTH) {
            tempWidth = CFG.GAME_WIDTH - CFG.PADDING * 2;
        }
        final int tElemHeight = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
        final int tElemHeight2 = CFG.isAndroid() ? (CFG.TEXT_HEIGHT + CFG.PADDING * 2) : (CFG.TEXT_HEIGHT + CFG.PADDING * 2);
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Civilizations"), CFG.PADDING * 2, 2, 0, CFG.BUTTON_WIDTH * 2, tElemHeight) {
            @Override
            protected int getWidth() {
                return Menu_InGame_RecruitedArmy.this.getElementW() * 2 + CFG.PADDING * 2 - 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_RecruitedArmy.iSort == 0) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SortBy") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("RecruitedArmy"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, 0, CFG.BUTTON_WIDTH, tElemHeight) {
            @Override
            protected int getPosX() {
                return Menu_InGame_RecruitedArmy.this.getElementW() * 2 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_RecruitedArmy.this.getW() - Menu_InGame_RecruitedArmy.this.getElementW() * 2 + CFG.PADDING * 2 - 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_RecruitedArmy.iSort == 1) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SortBy") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        final List<Integer> tSorted = new ArrayList<Integer>();
        if (Menu_InGame_RecruitedArmy.iSort == 0) {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                tSorted.add(CFG.game.getSortedCivsAZ(i));
            }
        }
        else if (Menu_InGame_RecruitedArmy.iSort == 1) {
            final List<Integer> tempIDS = new ArrayList<Integer>();
            final List<Integer> tempScore = new ArrayList<Integer>();
            for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                tempIDS.add(CFG.game.getSortedCivsAZ(j - 1));
                tempScore.add(this.getRecruitedArmy(j));
            }
            int tAddID = 0;
            while (tempIDS.size() > 0) {
                tAddID = 0;
                for (int k = 1; k < tempIDS.size(); ++k) {
                    if (tempScore.get(tAddID) < tempScore.get(k)) {
                        tAddID = k;
                    }
                }
                tSorted.add(tempIDS.get(tAddID));
                tempIDS.remove(tAddID);
                tempScore.remove(tAddID);
            }
        }
        for (int i = 0, iSize = tSorted.size(); i < iSize; ++i) {
            if (CFG.FOG_OF_WAR == 2) {
                if (CFG.getMetCiv(tSorted.get(i))) {
                    menuElements.add(new Button_Statistics_Flag_Clip((int)tSorted.get(i), "" + (i + 1) + ". " + CFG.game.getCiv(tSorted.get(i)).getCivName(), CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
                        @Override
                        protected int getWidth() {
                            return Menu_InGame_RecruitedArmy.this.getElementW() * 2;
                        }
                        
                        @Override
                        protected Color getColor(final boolean isActive) {
                            return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                        }
                    });
                }
                else {
                    menuElements.add(new Button_Statistics_Flag_Clip(-1, "" + (i + 1) + ". " + CFG.langManager.get("Undiscovered"), CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
                        @Override
                        protected int getWidth() {
                            return Menu_InGame_RecruitedArmy.this.getElementW() * 2;
                        }
                        
                        @Override
                        protected Color getColor(final boolean isActive) {
                            return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                        }
                    });
                }
            }
            else {
                menuElements.add(new Button_Statistics_Flag_Clip((int)tSorted.get(i), "" + (i + 1) + ". " + CFG.game.getCiv(tSorted.get(i)).getCivName(), CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
                    @Override
                    protected int getWidth() {
                        return Menu_InGame_RecruitedArmy.this.getElementW() * 2;
                    }
                    
                    @Override
                    protected Color getColor(final boolean isActive) {
                        return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                    }
                });
            }
            menuElements.add(new Button_Statistics((this.getRecruitedArmy_2(tSorted.get(i)) >= 0) ? CFG.getNumberWithSpaces("" + this.getRecruitedArmy_2(tSorted.get(i))) : CFG.langManager.get("NoData"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_RecruitedArmy.this.getElementW() * 2 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_RecruitedArmy.this.getW() - Menu_InGame_RecruitedArmy.this.getElementW() * 2;
                }
            });
            tPosY += tElemHeight2;
        }
        final int tempMenuPosY = ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3 / 5 + CFG.PADDING * 2;
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 5, true, true) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth - ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight());
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.dialog_title).getWidth() + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight(), true, false);
                oSB.setColor(new Color(0.38039216f, 0.43137255f, 0.6627451f, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth - 4, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(0.38039216f, 0.43137255f, 0.6627451f, 0.375f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, CFG.PADDING, false, true);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth - 4, 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + (nWidth - 4) - (nWidth - 4) / 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1, true, false);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.425f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY + 1 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth / 2 + CFG.PADDING + (int)(this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, nPosY + 1 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.325f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY + 2 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth / 2 + CFG.PADDING + (int)(this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, nPosY + 2 - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1, true, false);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth / 2 + CFG.PADDING + (int)(this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, nPosY - this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)((nWidth - CFG.PADDING * 6 - this.getTextWidth() * 0.8f) / 2.0f), 1);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + (int)(nWidth - this.getTextWidth() * 0.8f) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)(this.getHeight() - this.getTextHeight() * 0.8f) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING + tempMenuPosY > CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) ? (CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - tempMenuPosY) : (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING), menuElements, true, true);
        this.updateLanguage();
        for (int l = 0; l < this.getMenuElementsSize(); ++l) {
            this.getMenuElement(l).setCurrent(l / 2 % 2);
        }
    }
    
    @Override
    protected void updateLanguage() {
        try {
            this.getTitle().setText(CFG.langManager.get("RecruitedArmy"));
        }
        catch (NullPointerException ex) {}
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + 2, false, true);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + 2, true, true);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 4, this.getHeight() / 4);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(Color.WHITE);
        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + this.getMenuElement(0).getPosX() + iTranslateX, this.getMenuPosY() - 1 + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getMenuElement(0).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getMenuElement(0).getPosX() + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getMenuElement(0).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(Color.WHITE);
        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                if (Menu_InGame_RecruitedArmy.iSort != iID) {
                    Menu_InGame_RecruitedArmy.iSort = iID;
                    CFG.menuManager.rebuildInGame_RecruitedArmy();
                }
            }
            case 1: {
                if (Menu_InGame_RecruitedArmy.iSort != iID) {
                    Menu_InGame_RecruitedArmy.iSort = iID;
                    CFG.menuManager.rebuildInGame_RecruitedArmy();
                }
            }
            default: {
                if (iID % 2 == 0) {
                    if (this.getMenuElement(iID).getCurrent() > 0) {
                        CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getCiv(this.getMenuElement(iID).getCurrent()).getCapitalProvinceID());
                    }
                    else {
                        CFG.toast.setInView(CFG.langManager.get("UndiscoveredCivilization"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
                    }
                }
            }
        }
    }
    
    protected final int getW() {
        return this.getWidth() - CFG.PADDING * 4;
    }
    
    protected final int getElementW() {
        return this.getW() / 3;
    }
    
    static {
        Menu_InGame_RecruitedArmy.iSort = 1;
    }
}
