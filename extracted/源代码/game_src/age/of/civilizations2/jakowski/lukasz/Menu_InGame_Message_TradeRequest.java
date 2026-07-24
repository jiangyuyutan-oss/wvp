// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_Message_TradeRequest extends SliderMenu
{
    protected static final int ANIMATION_TIME = 200;
    protected long lTime;
    private int iOnCivID;
    private int iMessageID;
    
    protected Menu_InGame_Message_TradeRequest() {
        this.lTime = 0L;
        this.iOnCivID = -1;
        this.iMessageID = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
        int tY = CFG.PADDING;
        menuElements.add(new Button_Flag_JustFrame(CFG.PADDING, tY, true));
        tY += menuElements.get(menuElements.size() - 1).getHeight();
        final int tempMenuPosY = ImageManager.getImage(Images.top_left2_sha).getHeight() + CFG.PADDING * 2 + (int)(CFG.BUTTON_HEIGHT * 0.6f) + CFG.BUTTON_HEIGHT * 3 / 5;
        this.initMenu(new SliderMenuTitle(CFG.langManager.get("TradeRequest"), CFG.BUTTON_HEIGHT * 3 / 5, true, true), CFG.CIV_INFO_MENU_WIDTH + CFG.PADDING * 2, tempMenuPosY, tempWidth, (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING + tempMenuPosY > CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) ? Math.max(CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - tempMenuPosY, (CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 6) : (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING), menuElements, false, true);
        this.updateLanguage();
    }
    
    protected Menu_InGame_Message_TradeRequest(final int onCivID, final int nMessageID, final TradeRequest_GameData tradeRequest) {
        this.lTime = 0L;
        this.iOnCivID = -1;
        this.iMessageID = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.iOnCivID = onCivID;
        this.iMessageID = nMessageID;
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
        int tY = 0;
        menuElements.add(new Button_Diplomacy_MessageAlliance_Center(CFG.game.getCiv(this.iOnCivID).getCivName(), this.iOnCivID, 2, tY, CFG.BUTTON_WIDTH * 2) {
            @Override
            protected int getWidth() {
                return Menu_InGame_Message_TradeRequest.this.getElementW();
            }
        });
        menuElements.add(new Button_Diplomacy_MessageAlliance_Center(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), 2, tY, CFG.BUTTON_WIDTH * 2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_Message_TradeRequest.this.getElementW();
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        if (tradeRequest.listLEFT.iGold > 0) {
            menuElements.add(new Button_Statistics_Gold(CFG.langManager.get("Gold") + ": ", "" + tradeRequest.listLEFT.iGold, CFG.PADDING * 2, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listLEFT.lProvinces.size() > 0) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("Provinces") + ": " + tradeRequest.listLEFT.lProvinces.size(), tradeRequest.iCivLEFT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
                
                @Override
                protected void buildElementHover() {
                    try {
                        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                        for (int i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listLEFT.lProvinces.size(); ++i) {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listLEFT.lProvinces.get(i)).getCivID()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listLEFT.lProvinces.get(i)).getName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                        if (nElements.size() == 0) {
                            this.menuElementHover = null;
                            return;
                        }
                        this.menuElementHover = new MenuElement_Hover_v2(nElements);
                    }
                    catch (IndexOutOfBoundsException ex) {
                        this.menuElementHover = null;
                    }
                    catch (NullPointerException ex2) {
                        this.menuElementHover = null;
                    }
                }
                
                @Override
                protected void actionElement(final int iID) {
                    CFG.game.getSelectedProvinces().clearSelectedProvinces();
                    for (int i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listLEFT.lProvinces.size(); ++i) {
                        CFG.game.getSelectedProvinces().addProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listLEFT.lProvinces.get(i));
                    }
                    CFG.game.getPlayer(CFG.PLAYER_TURNID).iACTIVE_VIEW_MODE = CFG.viewsManager.getActiveViewID();
                    CFG.viewsManager.disableAllViews();
                    CFG.game.setActiveProvinceID(-1);
                    CFG.menuManager.setViewID(Menu.eINGAME_SHOW_PROVINCES);
                    Game_Render_Province.updateDrawProvinces();
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listLEFT.iDeclarWarOnCivID > 0) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("DeclareWar") + ": " + CFG.game.getCiv(tradeRequest.listLEFT.iDeclarWarOnCivID).getCivName(), tradeRequest.listLEFT.iDeclarWarOnCivID, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listLEFT.iFormCoalitionAgainst > 0) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("FormACoalitionAgainst") + ": " + CFG.game.getCiv(tradeRequest.listLEFT.iFormCoalitionAgainst).getCivName(), tradeRequest.listLEFT.iFormCoalitionAgainst, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listLEFT.defensivePact) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("DefensivePact"), tradeRequest.iCivLEFT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listLEFT.nonAggressionPact) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("NonAggressionPact"), tradeRequest.iCivLEFT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listLEFT.proclaimIndependence) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("ProclaimIndependence"), tradeRequest.iCivLEFT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listLEFT.militaryAccess) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("MilitaryAccess"), tradeRequest.iCivLEFT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        tY = menuElements.get(0).getHeight() + CFG.PADDING;
        if (tradeRequest.listRight.iGold > 0) {
            menuElements.add(new Button_Statistics_Gold(CFG.langManager.get("Gold") + ": ", "" + tradeRequest.listRight.iGold, CFG.PADDING * 2, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listRight.lProvinces.size() > 0) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("Provinces") + ": " + tradeRequest.listRight.lProvinces.size(), tradeRequest.iCivRIGHT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
                
                @Override
                protected void buildElementHover() {
                    try {
                        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                        for (int i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listRight.lProvinces.size(); ++i) {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listRight.lProvinces.get(i)).getCivID()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listRight.lProvinces.get(i)).getName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                        if (nElements.size() == 0) {
                            this.menuElementHover = null;
                            return;
                        }
                        this.menuElementHover = new MenuElement_Hover_v2(nElements);
                    }
                    catch (IndexOutOfBoundsException ex) {
                        this.menuElementHover = null;
                    }
                    catch (NullPointerException ex2) {
                        this.menuElementHover = null;
                    }
                }
                
                @Override
                protected void actionElement(final int iID) {
                    CFG.game.getSelectedProvinces().clearSelectedProvinces();
                    for (int i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listRight.lProvinces.size(); ++i) {
                        CFG.game.getSelectedProvinces().addProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(Menu_InGame_Message_TradeRequest.this.iMessageID).tradeRequest.listRight.lProvinces.get(i));
                    }
                    CFG.game.getPlayer(CFG.PLAYER_TURNID).iACTIVE_VIEW_MODE = CFG.viewsManager.getActiveViewID();
                    CFG.viewsManager.disableAllViews();
                    CFG.game.setActiveProvinceID(-1);
                    CFG.menuManager.setViewID(Menu.eINGAME_SHOW_PROVINCES);
                    Game_Render_Province.updateDrawProvinces();
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listRight.iDeclarWarOnCivID > 0) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("DeclareWar") + ": " + CFG.game.getCiv(tradeRequest.listRight.iDeclarWarOnCivID).getCivName(), tradeRequest.listRight.iDeclarWarOnCivID, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listRight.iFormCoalitionAgainst > 0) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("FormACoalitionAgainst") + ": " + CFG.game.getCiv(tradeRequest.listRight.iFormCoalitionAgainst).getCivName(), tradeRequest.listRight.iFormCoalitionAgainst, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listRight.defensivePact) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("DefensivePact"), tradeRequest.iCivRIGHT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listRight.nonAggressionPact) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("NonAggressionPact"), tradeRequest.iCivRIGHT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listRight.proclaimIndependence) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("ProclaimIndependence"), tradeRequest.iCivRIGHT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (tradeRequest.listRight.militaryAccess) {
            menuElements.add(new Button_Diplomacy_MessageAlliance(CFG.langManager.get("MilitaryAccess"), tradeRequest.iCivRIGHT, 2, tY, CFG.BUTTON_WIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW() + 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_Message_TradeRequest.this.getElementW();
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS : CFG.COLOR_TEXT_OPTIONS_NS_HOVER) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.get(menuElements.size() - 1).setCurrent(0);
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        for (int i = 0; i < menuElements.size(); ++i) {
            if (menuElements.get(i).getPosY() + menuElements.get(i).getHeight() > tY) {
                tY = menuElements.get(i).getPosY() + menuElements.get(i).getHeight();
            }
        }
        tY += CFG.PADDING;
        menuElements.add(new Button_FlagActionSliderStyle(CFG.langManager.get("Refuse"), -1, 2 + CFG.PADDING, tY, CFG.BUTTON_WIDTH, true) {
            @Override
            protected int getWidth() {
                return Menu_InGame_Message_TradeRequest.this.getElementW() - CFG.PADDING - CFG.PADDING / 2;
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("RefuseProposal"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_FlagActionSliderStyle(CFG.langManager.get("Accept"), -1, 2, tY, CFG.BUTTON_WIDTH, true) {
            @Override
            protected int getPosX() {
                return Menu_InGame_Message_TradeRequest.this.getElementW() + CFG.PADDING / 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_Message_TradeRequest.this.getElementW() - CFG.PADDING - CFG.PADDING / 2;
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AcceptOffer"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected int getSFX() {
                return SoundsManager.getSend();
            }
        });
        final int tempMenuPosY = ImageManager.getImage(Images.top_left2).getHeight() + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 5;
        this.initMenu(new SliderMenuTitle(CFG.langManager.get("TradeRequest"), CFG.BUTTON_HEIGHT * 3 / 5, true, true) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX - 2 + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth + 4 - ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight());
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + nWidth + 2 - ImageManager.getImage(Images.dialog_title).getWidth() + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight(), true, false);
                oSB.setColor(new Color(CFG.COLOR_MESSAGE_TITLE.r, CFG.COLOR_MESSAGE_TITLE.g, CFG.COLOR_MESSAGE_TITLE.b, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(CFG.COLOR_MESSAGE_TITLE.r, CFG.COLOR_MESSAGE_TITLE.g, CFG.COLOR_MESSAGE_TITLE.b, 0.375f));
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
                ImageManager.getImage(Images.diplo_message).draw(oSB, Menu_InGame_Message_TradeRequest.this.getPosX() + CFG.PADDING * 2 + iTranslateX, Menu_InGame_Message_TradeRequest.this.getPosY() - this.getHeight() / 2 - ImageManager.getImage(Images.diplo_message).getHeight() / 2);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + (int)(nWidth - this.getTextWidth() * 0.8f) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)(this.getHeight() - this.getTextHeight() * 0.8f) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING + tempMenuPosY > CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) ? Math.max(CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - tempMenuPosY, (CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 6) : (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING), menuElements, true, true);
        this.updateLanguage();
        this.lTime = System.currentTimeMillis();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (this.lTime + 200L >= System.currentTimeMillis()) {
            final Rectangle clipBounds = new Rectangle((float)(this.getPosX() - 2), (float)(CFG.GAME_HEIGHT - this.getPosY()), (float)(this.getWidth() + 4), (float)(-(int)((this.getHeight() + CFG.PADDING) * ((System.currentTimeMillis() - this.lTime) / 200.0f))));
            oSB.flush();
            ScissorStack.pushScissors(clipBounds);
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + 4, this.getHeight() + CFG.PADDING, false, true);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + 2 + this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + CFG.PADDING, true, true);
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 4, this.getHeight() / 4);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() - 4, 1);
            oSB.setColor(Color.WHITE);
            this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
            oSB.setColor(Color.WHITE);
            CFG.setRender_3(true);
            this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
        else {
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() - 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + 4, this.getHeight() + CFG.PADDING, false, true);
            ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + 2 + this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight() + CFG.PADDING, true, true);
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 4, this.getHeight() / 4);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() - 4, 1);
            oSB.setColor(Color.WHITE);
            this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
            this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
            oSB.setColor(Color.WHITE);
            this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        if (iID == this.getMenuElementsSize() - 1) {
            final int tempID2 = CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(this.iMessageID).iFromCivID;
            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(this.iMessageID).onAccept(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.removeMessage(this.iMessageID);
            CFG.menuManager.rebuildInGame_Messages();
            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            CFG.toast.setInView(CFG.langManager.get("Accepted") + "!", CFG.COLOR_TEXT_MODIFIER_POSITIVE);
            CFG.toast.setTimeInView(4500);
            CFG.game.buildCivilizationRegions(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            CFG.game.buildCivilizationRegions(tempID2);
            if (CFG.viewsManager.getActiveViewID() == ViewsManager.VIEW_DIPLOMACY_MODE && Menu_InGame_Messages.VIEW_BEFORE != CFG.viewsManager.getActiveViewID()) {
                CFG.viewsManager.setActiveViewID(Menu_InGame_Messages.VIEW_BEFORE);
            }
            CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
            this.setVisible(false);
            return;
        }
        if (iID == this.getMenuElementsSize() - 2) {
            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(this.iMessageID).onDecline(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.removeMessage(this.iMessageID);
            CFG.menuManager.rebuildInGame_Messages();
            if (CFG.viewsManager.getActiveViewID() == ViewsManager.VIEW_DIPLOMACY_MODE && Menu_InGame_Messages.VIEW_BEFORE != CFG.viewsManager.getActiveViewID()) {
                CFG.viewsManager.setActiveViewID(Menu_InGame_Messages.VIEW_BEFORE);
            }
            this.setVisible(false);
            return;
        }
        this.getMenuElement(iID).setCheckboxState(!this.getMenuElement(iID).getCheckboxState());
        this.getMenuElement(iID).actionElement(iID);
    }
    
    protected final int getW() {
        return this.getWidth() - 4;
    }
    
    protected final int getElementW() {
        return this.getW() / 2;
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        super.setVisible(visible);
        if (!visible) {
            for (int i = 0; i < this.getMenuElementsSize(); ++i) {
                this.getMenuElement(i).setVisible(false);
            }
        }
    }
}
