// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_CurrentWars_Info extends SliderMenu
{
    protected final float FONT_SCALE = 0.7f;
    protected static final int ANIMATION_TIME = 135;
    protected static long lTime;
    protected static boolean hideAnimation;
    
    protected Menu_InGame_CurrentWars_Info(final int init) {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
        int tY = CFG.PADDING;
        menuElements.add(new Button_Flag_JustFrame(CFG.PADDING, tY, true));
        tY += menuElements.get(menuElements.size() - 1).getHeight();
        final int tempMenuPosY = ImageManager.getImage(Images.top_left2).getHeight() + CFG.PADDING * 2;
        this.initMenu(new SliderMenuTitle(CFG.langManager.get("Wars"), CFG.BUTTON_HEIGHT * 3 / 5, true, true), CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING + tempMenuPosY > CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) ? Math.max(CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - CFG.PADDING * 2 - tempMenuPosY, (CFG.TEXT_HEIGHT + CFG.PADDING * 2) * (CFG.isDesktop() ? 10 : 6)) : (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING), menuElements, false, true);
        this.updateLanguage();
    }
    
    protected Menu_InGame_CurrentWars_Info() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tempMaxTextW = 1;
        try {
            CFG.glyphLayout.setText(CFG.fontMain, "+100% ");
            tempMaxTextW = (int)(CFG.glyphLayout.width * 0.7f);
        }
        catch (NullPointerException ex) {}
        final int tMenuWidth = ImageManager.getImage(Images.diplo_war).getWidth() / 2 + CFG.PADDING + CFG.CIV_FLAG_WIDTH + CFG.PADDING + tempMaxTextW + CFG.PADDING;
        int tPosY = 0;
        if (CFG.historyManager.getHistorySize() > 0) {
            int i;
            for (int iSize = i = CFG.historyManager.getHistorySize() - 1, tTurn = 0; i > iSize - 3 && i >= 0; --i, ++tTurn) {
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.UNION && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA)) {
                        menuElements.add(new Text_Outliner_DiploInfo_Union(CFG.historyManager.getHistory(i, j).iCivA, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.WAR_DECLARAION && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_War(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.TRUCE && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_Truce(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.NEW_COONY && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA)) {
                        menuElements.add(new Text_Outliner_DiploInfo_NewColony(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.ANNEXATION && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_Annexation(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.DISEASE && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA)) {
                        menuElements.add(new Text_Outliner_DiploInfo_Disease(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, CFG.historyManager.getHistory(i, j).getName(), Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.JOINS_ALLIANCE && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA)) {
                        menuElements.add(new Text_Outliner_DiploInfo_Alliance(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.LEAVES_ALLIANCE && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA)) {
                        menuElements.add(new Text_Outliner_DiploInfo_AllianceLeaves(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).getName(), Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.IS_VASSAL && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_IsVassal(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.IS_NOT_VASSAL && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_IsNotVassal(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.FRIENDLY_CIVS && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_FriendlyCivs(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.SIGNED_DEFENSIVE_PACT && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_SignedDefensivePact(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.SIGNED_NON_AGGRESSION_PACT && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_SignedNonAggressionPact(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.GUARANTEE && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_Guarantee(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
                for (int j = 0, jSize = CFG.historyManager.getHistoryTurnSize(i); j < jSize; ++j) {
                    if (CFG.historyManager.getHistory(i, j).historyLog_Type == HistoryLog_Types.HAVE_MILITARY_ACCESS && (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivA) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.historyManager.getHistory(i, j).iCivB))) {
                        menuElements.add(new Text_Outliner_DiploInfo_HaveMilitaryAccess(CFG.historyManager.getHistory(i, j).iCivA, CFG.historyManager.getHistory(i, j).iCivB, Game_Calendar.TURN_ID - tTurn, 2, tPosY, tMenuWidth - 2));
                        tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                    }
                }
            }
        }
        this.initMenu(null, CFG.GAME_WIDTH - tMenuWidth, -1 + (CFG.menuManager.getVisible_Menu_InGame_CurrentWars() ? (CFG.menuManager.getMenu_InGame_CurrentWars().getPosY() + CFG.menuManager.getMenu_InGame_CurrentWars().getHeight()) : (CFG.menuManager.getVisible_Menu_InGame_Outliner() ? (CFG.menuManager.getMenu_InGame_Outliner().getPosY() + CFG.menuManager.getMenu_InGame_Outliner().getHeight()) : (ImageManager.getImage(Images.top_left2).getHeight() + CFG.PADDING * 2))), tMenuWidth, Math.min((CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2) * (CFG.isDesktop() ? 5 : 3), (menuElements.size() > 0) ? (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight()) : 0) + 1, menuElements, false, false);
        for (int k = 0; k < this.getMenuElementsSize(); ++k) {
            this.getMenuElement(k).setCurrent((CFG.menuManager.getMenu_InGame_CurrentWars().getMenuElementsSize() + k) % 2);
        }
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_InGame_CurrentWars_Info.lTime + 135L >= System.currentTimeMillis()) {
            if (Menu_InGame_CurrentWars_Info.hideAnimation) {
                iTranslateX += (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CurrentWars_Info.lTime) / 135.0f));
            }
            else {
                iTranslateX += this.getWidth() - (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CurrentWars_Info.lTime) / 135.0f));
            }
            CFG.setRender_3(true);
        }
        else if (Menu_InGame_CurrentWars_Info.hideAnimation) {
            super.setVisible(false);
            return;
        }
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
    
    protected final void setHideAnimation(final boolean hideAnimation) {
        if (hideAnimation != Menu_InGame_CurrentWars_Info.hideAnimation) {
            if (Menu_InGame_CurrentWars_Info.lTime > System.currentTimeMillis() - 135L) {
                Menu_InGame_CurrentWars_Info.lTime = System.currentTimeMillis() - (135L - (System.currentTimeMillis() - Menu_InGame_CurrentWars_Info.lTime));
            }
            else {
                Menu_InGame_CurrentWars_Info.lTime = System.currentTimeMillis();
            }
            CFG.setRender_3(true);
        }
        Menu_InGame_CurrentWars_Info.hideAnimation = hideAnimation;
    }
    
    static {
        Menu_InGame_CurrentWars_Info.lTime = 0L;
        Menu_InGame_CurrentWars_Info.hideAnimation = true;
    }
}
