// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Menu_MapEditor_ArmySeaBoxes_Add extends SliderMenu
{
    protected static Point_XY oFirstPoint;
    protected static Point_XY oSecondPoint;
    
    protected Menu_MapEditor_ArmySeaBoxes_Add() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Game(null, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.PADDING - CFG.BUTTON_HEIGHT, CFG.BUTTON_WIDTH * 2));
        menuElements.add(new Button_Game(null, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.GAME_HEIGHT - CFG.PADDING - CFG.BUTTON_HEIGHT, CFG.BUTTON_WIDTH * 2) {
            @Override
            protected final Color getColor(final boolean isActive) {
                return isActive ? new Color(0.75f, 0.8f, 0.03f, 1.0f) : (this.getClickable() ? new Color(0.941f, 1.0f, 0.0f, 1.0f) : new Color(0.674f, 0.09f, 0.066f, 0.5f));
            }
        });
        menuElements.add(new Button_Game(null, -1, CFG.PADDING, CFG.PADDING, CFG.GAME_WIDTH / 2 - CFG.PADDING - CFG.PADDING / 2));
        menuElements.add(new Button_Game(null, -1, CFG.GAME_WIDTH / 2 + CFG.PADDING / 2, CFG.PADDING, CFG.GAME_WIDTH / 2 - CFG.PADDING - CFG.PADDING / 2));
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Back"));
        this.getMenuElement(1).setText(CFG.langManager.get("Save"));
        this.getMenuElement(2).setText(CFG.langManager.get("Reset") + " [1]");
        this.getMenuElement(3).setText(CFG.langManager.get("Reset") + " [2]");
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        CFG.drawEditorButtons_Bot_Edge_R(oSB, iTranslateX, this.getMenuElement(0).getPosY() - CFG.PADDING + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
        CFG.drawEditorTitle_Edge_LR(oSB, iTranslateX, this.getMenuElement(2).getPosY() - CFG.PADDING + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                this.onBackPressed();
            }
            case 1: {
                if (Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosY() >= 0 && Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosY() >= 0) {
                    if (Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosX() > Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosX()) {
                        final int tempPoint = Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosX();
                        Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPosX(Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosX());
                        Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPosX(tempPoint);
                    }
                    if (Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosY() > Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosY()) {
                        final int tempPoint = Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosY();
                        Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPosY(Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosY());
                        Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPosY(tempPoint);
                    }
                    if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 < 0) {
                        if (CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getProvinceArmyBoxes() == null) {
                            CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).initProvinceArmyBoxes();
                        }
                        final List<Province_ArmyBox> nSet = new ArrayList<Province_ArmyBox>();
                        nSet.add(new Province_ArmyBox(Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosX(), Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosY(), Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosX(), Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosY()));
                        for (int i = 0; i < CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getProvinceArmyBoxes().size(); ++i) {
                            nSet.add(CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getProvinceArmyBoxes().get(i));
                        }
                        CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).setProvinceArmyBoxes(nSet);
                    }
                    else {
                        CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getProvinceArmyBoxes().set(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2, new Province_ArmyBox(Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosX(), Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.getPosY(), Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosX(), Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.getPosY()));
                    }
                    this.onBackPressed();
                }
                else {
                    CFG.toast.setInView("UPDATE POINTS!");
                }
            }
            case 2: {
                Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPosX(-1);
                Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint.setPosY(-1);
            }
            case 3: {
                Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPosX(-1);
                Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint.setPosY(-1);
            }
            default: {}
        }
    }
    
    @Override
    protected void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eMAP_EDITOR_ARMY_SEA_BOXES_EDIT);
        CFG.menuManager.setBackAnimation(true);
        CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).updateDrawArmy();
    }
    
    static {
        Menu_MapEditor_ArmySeaBoxes_Add.oFirstPoint = null;
        Menu_MapEditor_ArmySeaBoxes_Add.oSecondPoint = null;
    }
}
