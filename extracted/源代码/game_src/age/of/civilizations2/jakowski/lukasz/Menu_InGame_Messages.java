// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_Messages extends SliderMenu
{
    protected static int VIEW_BEFORE;
    protected static long ANIMATION_TIME;
    protected static long ANIMATION_TIMER;
    protected static boolean START_ANIMATION;
    protected static boolean IN_ANIMATION;
    
    protected Menu_InGame_Messages() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tY = 0;
        int tX = 0;
        for (int i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize(); ++i) {
            if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(i).messageType == Message_Type.PEACE_TREATY_LIST_OF_DEMANDS && CFG.game.getPeaceTreaty_GameDataID(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(i).TAG) < 0) {
                CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.removeMessage(i);
            }
        }
        for (int i = CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1; i >= 0; --i) {
            menuElements.add(new Button_Message(tX, tY, i, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(i).iFromCivID, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(i).getImageID(), CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(i).getBGImageID()));
            tX += menuElements.get(menuElements.size() - 1).getWidth() + CFG.PADDING;
        }
        this.initMenu(null, CFG.topBox.iFlagX * 2 + ImageManager.getImage(Images.top_flag_frame).getWidth() + CFG.PADDING, ImageManager.getImage(Images.top_left2_sha).getHeight() + CFG.PADDING, CFG.GAME_WIDTH - (CFG.topBox.iFlagX * 2 + ImageManager.getImage(Images.top_flag_frame).getWidth() + CFG.PADDING), (int)(CFG.BUTTON_HEIGHT * 0.6f) + 1, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, int iTranslateY, final boolean sliderMenuIsActive) {
        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        if (Menu_InGame_Messages.START_ANIMATION) {
            Menu_InGame_Messages.ANIMATION_TIME = System.currentTimeMillis() - Menu_InGame_Messages.ANIMATION_TIMER * 2L / 5L;
            Menu_InGame_Messages.IN_ANIMATION = true;
            Menu_InGame_Messages.START_ANIMATION = false;
        }
        if (Menu_InGame_Messages.IN_ANIMATION) {
            if (Menu_InGame_Messages.ANIMATION_TIME + Menu_InGame_Messages.ANIMATION_TIMER >= System.currentTimeMillis()) {
                iTranslateY += -this.getHeight() + (int)(this.getHeight() * ((System.currentTimeMillis() - Menu_InGame_Messages.ANIMATION_TIME) / (float)Menu_InGame_Messages.ANIMATION_TIMER));
                CFG.setRender_3(true);
            }
            else {
                Menu_InGame_Messages.IN_ANIMATION = false;
            }
        }
        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS && !CFG.SPECTATOR_MODE) {
            final Message_Type tempMessageType = CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).messageType;
            if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && tempMessageType != Message_Type.HIGH_INFLATION) {
                try {
                    if (CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getNumOfProvinces() > 0) {
                        if (CFG.FOG_OF_WAR == 2) {
                            if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getCapitalProvinceID()).getCivID() == CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID) {
                                CFG.game.getPlayer(CFG.PLAYER_TURNID).setMetProvince(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getCapitalProvinceID(), true);
                                CFG.game.getPlayer(CFG.PLAYER_TURNID).setMetCivilization(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID, true);
                                CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getCapitalProvinceID());
                            }
                            else {
                                CFG.game.getPlayer(CFG.PLAYER_TURNID).setMetProvince(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getProvinceID(0), true);
                                CFG.game.getPlayer(CFG.PLAYER_TURNID).setMetCivilization(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID, true);
                                CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getProvinceID(0));
                            }
                        }
                        else if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getCapitalProvinceID()).getCivID() == CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID) {
                            CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getCapitalProvinceID());
                        }
                        else {
                            CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID).getProvinceID(0));
                        }
                        Menu_InGame_Messages.VIEW_BEFORE = CFG.viewsManager.getActiveViewID();
                        if (CFG.viewsManager.getActiveViewID() != ViewsManager.VIEW_DIPLOMACY_MODE) {
                            CFG.viewsManager.setActiveViewID(ViewsManager.VIEW_DIPLOMACY_MODE);
                        }
                    }
                }
                catch (IndexOutOfBoundsException ex) {}
            }
            if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && tempMessageType != Message_Type.HIGH_INFLATION) {
                try {
                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() == CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).iFromCivID) {
                        CFG.setActiveCivInfo(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                        CFG.updateActiveCivInfo_InGame();
                        CFG.game.disableDrawCivilizationRegions_Active();
                        if (CFG.FOG_OF_WAR == 2) {
                            CFG.game.enableDrawCivilizationRegions_FogOfWar(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), 0);
                        }
                        else {
                            CFG.game.enableDrawCivilizationRegions(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), 0);
                        }
                    }
                }
                catch (IndexOutOfBoundsException ex2) {}
            }
            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID).onAction(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize() - 1 - iID);
        }
    }
    
    static {
        Menu_InGame_Messages.VIEW_BEFORE = -1;
        Menu_InGame_Messages.ANIMATION_TIME = 0L;
        Menu_InGame_Messages.ANIMATION_TIMER = 325L;
        Menu_InGame_Messages.START_ANIMATION = false;
        Menu_InGame_Messages.IN_ANIMATION = false;
    }
}
