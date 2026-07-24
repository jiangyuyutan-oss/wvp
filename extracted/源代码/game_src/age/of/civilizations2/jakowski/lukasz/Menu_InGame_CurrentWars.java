// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_CurrentWars extends SliderMenu
{
    protected final float FONT_SCALE = 0.7f;
    protected static final int ANIMATION_TIME = 135;
    protected static long lTime;
    protected static boolean hideAnimation;
    
    protected Menu_InGame_CurrentWars(final int init) {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 2;
        int tY = CFG.PADDING;
        menuElements.add(new Button_Flag_JustFrame(CFG.PADDING, tY, true));
        tY += menuElements.get(menuElements.size() - 1).getHeight();
        final int tempMenuPosY = ImageManager.getImage(Images.top_left2).getHeight() + CFG.PADDING * 2;
        this.initMenu(new SliderMenuTitle(CFG.langManager.get("Wars"), CFG.BUTTON_HEIGHT * 3 / 5, true, true), CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING + tempMenuPosY > CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) ? Math.max(CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - tempMenuPosY, (CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 6) : (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING), menuElements, false, true);
        this.updateLanguage();
    }
    
    protected Menu_InGame_CurrentWars() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tempMaxTextW = 1;
        try {
            CFG.glyphLayout.setText(CFG.fontMain, "+100% ");
            tempMaxTextW = (int)(CFG.glyphLayout.width * 0.7f);
        }
        catch (NullPointerException ex) {}
        final int tMenuWidth = ImageManager.getImage(Images.diplo_war).getWidth() / 2 + CFG.PADDING + CFG.CIV_FLAG_WIDTH + CFG.PADDING + tempMaxTextW + CFG.PADDING;
        int tPosY = 0;
        final List<Integer> tempWars = new ArrayList<Integer>();
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (i != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && CFG.game.getCivsAtWar(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), i)) {
                final int tWarID = CFG.game.getWarID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), i);
                if (tWarID >= 0) {
                    boolean added = false;
                    for (int j = 0; j < tempWars.size(); ++j) {
                        if (tempWars.get(j) == tWarID) {
                            added = true;
                            break;
                        }
                    }
                    if (!added) {
                        tempWars.add(tWarID);
                    }
                }
            }
        }
        final List<Integer> tempSorted = new ArrayList<Integer>();
        while (tempWars.size() > 0) {
            int tBest = 0;
            for (int k = 1; k < tempWars.size(); ++k) {
                if (CFG.game.getWar(tempWars.get(k)).getCasualties_Aggressors() + CFG.game.getWar(tempWars.get(k)).getCasualties_Defenders() > CFG.game.getWar(tempWars.get(tBest)).getCasualties_Aggressors() + CFG.game.getWar(tempWars.get(tBest)).getCasualties_Defenders()) {
                    tBest = k;
                }
            }
            tempSorted.add(tempWars.get(tBest));
            tempWars.remove(tBest);
        }
        if (SaveManager.gameWillBeSavedInNextTurn()) {
            menuElements.add(new Text_Outliner_SaveGame(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), 2, tPosY, tMenuWidth - 2) {});
            tPosY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        final boolean research = true;
        for (int k = 0; k < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessagesSize(); ++k) {
            if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(k).messageType == Message_Type.TECHNOLOGY_RESEARCHED) {
                menuElements.add(new Text_Outliner_TechLevel(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), "" + (int)(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getTechnologyLevel() * 100.0f) / 100.0f, 2, tPosY, tMenuWidth - 2) {});
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
                break;
            }
        }
        if (research) {
            menuElements.add(new Text_Outliner_ResearchProgress(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), "" + CFG.getPercentage_Max100((int)CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getResearchProgress(), TechnologyManager.getResearch_NextLevel(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()), 4) + "%", 2, tPosY, tMenuWidth - 2) {});
            tPosY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        if (research || tempSorted.size() > 0 || CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.civPlans.warPreparations.size() > 0 || CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            for (int k = 0; k < tempSorted.size(); ++k) {
                menuElements.add(new Text_Outliner_CurrentWar((int)tempSorted.get(k), 2, tPosY, tMenuWidth - 2) {});
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            for (int k = 0; k < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.civPlans.iWarPreparationsSize; ++k) {
                menuElements.add(new Text_Outliner_WarPreparations(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.civPlans.warPreparations.get(k).onCivID, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.civPlans.warPreparations.get(k).iNumOfTurnsLeft, 2, tPosY, tMenuWidth - 2) {});
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
            if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIsPartOfHolyRomanEmpire()) {
                menuElements.add(new Text_Outliner_PartOfHRE(CFG.holyRomanEmpire_Manager.getHRE().getEmperor(), 2, tPosY, tMenuWidth - 2) {});
                tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        else {
            menuElements.add(new Text_Outliner("NoWars", CFG.PADDING * 2, 2, tPosY, tMenuWidth - 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {});
            tPosY += menuElements.get(menuElements.size() - 1).getHeight();
            menuElements.get(menuElements.size() - 1).setVisible(false);
        }
        this.initMenu(null, CFG.GAME_WIDTH - tMenuWidth, CFG.menuManager.getVisible_Menu_InGame_Outliner() ? (CFG.menuManager.getMenu_InGame_Outliner().getPosY() + CFG.menuManager.getMenu_InGame_Outliner().getHeight()) : (ImageManager.getImage(Images.top_left2).getHeight() + CFG.PADDING * 2), tMenuWidth, Math.min(Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 4, CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4) * (CFG.isDesktop() ? 6 : 5), (menuElements.size() > 0) ? (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight()) : 0) + 1, menuElements, false, false);
        for (int k = 0; k < this.getMenuElementsSize(); ++k) {
            this.getMenuElement(k).setCurrent(k % 2);
        }
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_InGame_CurrentWars.lTime + 135L >= System.currentTimeMillis()) {
            if (Menu_InGame_CurrentWars.hideAnimation) {
                iTranslateX += (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CurrentWars.lTime) / 135.0f));
            }
            else {
                iTranslateX += this.getWidth() - (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_InGame_CurrentWars.lTime) / 135.0f));
            }
            CFG.setRender_3(true);
        }
        else if (Menu_InGame_CurrentWars.hideAnimation) {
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
        if (hideAnimation != Menu_InGame_CurrentWars.hideAnimation) {
            if (Menu_InGame_CurrentWars.lTime > System.currentTimeMillis() - 135L) {
                Menu_InGame_CurrentWars.lTime = System.currentTimeMillis() - (135L - (System.currentTimeMillis() - Menu_InGame_CurrentWars.lTime));
            }
            else {
                Menu_InGame_CurrentWars.lTime = System.currentTimeMillis();
            }
            CFG.setRender_3(true);
        }
        Menu_InGame_CurrentWars.hideAnimation = hideAnimation;
    }
    
    static {
        Menu_InGame_CurrentWars.lTime = 0L;
        Menu_InGame_CurrentWars.hideAnimation = true;
    }
}
