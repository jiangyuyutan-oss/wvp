// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_ManageDiplomacy_Vassals_List extends SliderMenu
{
    protected Menu_ManageDiplomacy_Vassals_List() {
        final int tempW = CFG.CIV_INFO_MENU_WIDTH;
        final int tempElemH = (int)(CFG.BUTTON_HEIGHT * 0.6f);
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        if (CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID > 0) {
            int i = 1;
            int multiplePosY = 0;
            while (i < CFG.game.getCivsSize()) {
                if (i != CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID == CFG.game.getCiv(i).getPuppetOfCivID()) {
                    menuElements.add(new Button_New_Game_Players_CivID_LEFT(i, CFG.game.getCiv(i).getCivName(), -1, CFG.PADDING, CFG.PADDING * (multiplePosY + 1) + tempElemH * multiplePosY, tempW - CFG.PADDING * 2 - (int)(CFG.BUTTON_HEIGHT * 0.6f), true));
                    menuElements.add(new Button_New_Game_Players_Players_RIGHT("", -1, tempW - CFG.PADDING - (int)(CFG.BUTTON_HEIGHT * 0.6f), CFG.PADDING * (multiplePosY + 1) + tempElemH * multiplePosY, (int)(CFG.BUTTON_HEIGHT * 0.6f), true) {
                        @Override
                        protected void buildElementHover() {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Delete"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                    });
                    ++multiplePosY;
                }
                ++i;
            }
        }
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.new_game_top_edge_title).draw2(oSB, Menu_ManageDiplomacy_Vassals_List.this.getPosX() + iTranslateX, Menu_ManageDiplomacy_Vassals_List.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_title).getHeight() - this.getHeight(), Menu_ManageDiplomacy_Vassals_List.this.getWidth() + 2, this.getHeight(), true, false);
                oSB.setColor(new Color(0.011f, 0.014f, 0.019f, 0.25f));
                ImageManager.getImage(Images.gradient).draw(oSB, Menu_ManageDiplomacy_Vassals_List.this.getPosX() + iTranslateX, Menu_ManageDiplomacy_Vassals_List.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() - this.getHeight() * 3 / 4, Menu_ManageDiplomacy_Vassals_List.this.getWidth(), this.getHeight() * 3 / 4, false, true);
                oSB.setColor(new Color(0.451f, 0.329f, 0.11f, 1.0f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, Menu_ManageDiplomacy_Vassals_List.this.getPosX() + iTranslateX, Menu_ManageDiplomacy_Vassals_List.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), Menu_ManageDiplomacy_Vassals_List.this.getWidth());
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_ManageDiplomacy_Vassals_List.this.getPosX() + iTranslateX, Menu_ManageDiplomacy_Vassals_List.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight(), Menu_ManageDiplomacy_Vassals_List.this.getWidth(), 1);
                oSB.setColor(Color.WHITE);
                try {
                    CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).getFlag().draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 + 1 - CFG.CIV_FLAG_HEIGHT / 2 - CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).getFlag().getHeight(), CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    ImageManager.getImage(Images.flag_rect).draw(oSB, nPosX + CFG.PADDING * 2 + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 + 1 - CFG.CIV_FLAG_HEIGHT / 2);
                }
                catch (IndexOutOfBoundsException ex) {}
                CFG.fontMain.getData().setScale(0.75f);
                CFG.drawText(oSB, this.getText(), nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.75f / 2.0f) + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 + 1 - (int)(this.getTextHeight() * 0.75f / 2.0f), CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, 0, CFG.BUTTON_HEIGHT * 2 + CFG.PADDING * 4 + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 4, tempW, Math.min((tempElemH + CFG.PADDING) * (menuElements.size() / 2) + CFG.PADDING, CFG.GAME_HEIGHT - (CFG.BUTTON_HEIGHT * 2 + CFG.PADDING * 4 + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 4) - CFG.BUTTON_HEIGHT - CFG.PADDING * 2), menuElements, false, true);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getTitle().setText(CFG.langManager.get("Vassals"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth() + 2, this.getHeight(), true, true);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight(), this.getWidth());
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getHeight(), this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight(), this.getWidth() + 2);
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
        if (iID % 2 == 0) {
            this.centerVassal(iID / 2);
        }
        else if (iID % 2 == 1) {
            this.removeVassal(iID / 2);
            CFG.menuManager.rebuildManageDiplomacy_Vassals_List();
        }
    }
    
    private final void removeVassal(final int vassalID) {
        if (CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID > 0) {
            int i = 1;
            int foundVassals = 0;
            while (i < CFG.game.getCivsSize()) {
                if (i != CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID == CFG.game.getCiv(i).getPuppetOfCivID()) {
                    if (foundVassals == vassalID) {
                        CFG.game.ressetVassal_CivID(i);
                        return;
                    }
                    ++foundVassals;
                }
                ++i;
            }
        }
    }
    
    private final void centerVassal(final int vassalID) {
        if (CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID > 0) {
            int i = 1;
            int foundVassals = 0;
            while (i < CFG.game.getCivsSize()) {
                if (i != CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID && CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID == CFG.game.getCiv(i).getPuppetOfCivID()) {
                    if (foundVassals == vassalID) {
                        CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getCiv(i).getCapitalProvinceID());
                        return;
                    }
                    ++foundVassals;
                }
                ++i;
            }
        }
    }
}
