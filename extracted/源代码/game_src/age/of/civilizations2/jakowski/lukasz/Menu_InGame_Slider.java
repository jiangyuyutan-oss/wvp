// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_Slider extends SliderMenu
{
    protected Menu_InGame_Slider() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Game_Decline(CFG.PADDING, CFG.PADDING, true));
        menuElements.add(new Button_Game_Accept(CFG.GAME_WIDTH - CFG.PADDING - CFG.BUTTON_WIDTH, CFG.PADDING, true) {
            @Override
            protected int getSFX() {
                return CFG.soundsManager.playMoveArmy();
            }
        });
        menuElements.add(new Slider_LR_Perc(CFG.BUTTON_WIDTH + CFG.PADDING * 2, CFG.PADDING, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 4, CFG.BUTTON_HEIGHT, 0, 200, 100));
        this.initMenu(null, 0, CFG.GAME_HEIGHT - CFG.map.getMapBG().getMinimapHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, menuElements, false, false);
        this.updateLanguage();
        CFG.fMOVE_MENU_PERCENTAGE = 5.0f;
        CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        CFG.fMOVE_MENU_PERCENTAGE += (System.currentTimeMillis() - CFG.lMOVE_MENU_TIME) / 250.0f * 95.0f;
        if (CFG.fMOVE_MENU_PERCENTAGE > 100.0f) {
            CFG.fMOVE_MENU_PERCENTAGE = 100.0f;
        }
        else {
            CFG.setRender_3(true);
        }
        CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)this.getWidth(), (float)(-this.getHeight()));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        ImageManager.getImage(Images.bg_game_menu).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.bg_game_menu).getHeight() + (int)(this.getHeight() * (100.0f - CFG.fMOVE_MENU_PERCENTAGE) / 100.0f) + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(CFG.COLOR_BG_GAME_MENU_SHADOW);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(Color.WHITE);
        super.draw(oSB, iTranslateX, (int)(this.getHeight() * (100.0f - CFG.fMOVE_MENU_PERCENTAGE) / 100.0f) + iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void beginClip(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
    }
    
    @Override
    protected void extraAction() {
        try {
            if (CFG.game.getActiveProvinceID() >= 0 && CFG.chosenProvinceID >= 0) {
                CFG.gameAction.moveArmy(CFG.game.getActiveProvinceID(), CFG.chosenProvinceID, this.getMenuElement(2).getCurrent(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), false, true);
                try {
                    if (this.getMenuElement(2).getCurrent() < 10 && CFG.game.getProvince(CFG.chosenProvinceID).getCivID() > 0 && CFG.game.getCivsAtWar(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getProvince(CFG.chosenProvinceID).getCivID())) {
                        CFG.toast.setInView(CFG.langManager.get("MinArmyRequiredToAttack") + ": " + 10 + " " + CFG.langManager.get("Units"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                        CFG.toast.setTimeInView(4500);
                    }
                }
                catch (IndexOutOfBoundsException ex2) {}
                CFG.game.resetChooseProvinceData();
                CFG.game.checkProvinceActionMenu();
                CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                CFG.game.getPlayer(CFG.PLAYER_TURNID).setNoOrders(false);
                if (RTS.isEnabled() && !RTS.PAUSE) {
                    RTS.updateTimePast_AfterAction(0.75f);
                }
            }
            else {
                this.setVisible(false);
            }
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                CFG.game.resetChooseProvinceData();
                CFG.game.checkProvinceActionMenu();
                if (RTS.isEnabled() && !RTS.PAUSE) {
                    RTS.updateTimePast_AfterAction(0.5f);
                    break;
                }
                break;
            }
            case 1: {
                this.extraAction();
                break;
            }
            case 2: {
                CFG.menuManager.updateInGame_ActionInfo_Move();
                break;
            }
        }
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        super.setVisible(visible);
        if (visible) {
            CFG.fMOVE_MENU_PERCENTAGE = 5.0f;
            CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
        }
    }
}
