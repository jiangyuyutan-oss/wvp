/**
 * ============================================================
 * [核弹系统新增] 核攻击执行菜单 — 核弹系统核心
 * ============================================================
 * 分A/B两分支：无碉堡(~83%毁灭) / 有碉堡(~60%毁灭)
 * 效果: 经济减半、人口大量减少、建筑清零(含核反应堆)、军队减少、
 *       核武器-1、自动宣战、核战争标记、核爆音效、事件弹窗
 * ============================================================
 */
package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Button_Game_NuclearAttack;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Civilization;
import age.of.civilizations2.jakowski.lukasz.DiplomacyManager;
import age.of.civilizations2.jakowski.lukasz.Event_Decision;
import age.of.civilizations2.jakowski.lukasz.Event_GameData;
import age.of.civilizations2.jakowski.lukasz.Game_Calendar;
import age.of.civilizations2.jakowski.lukasz.Game_Render_Province;
import age.of.civilizations2.jakowski.lukasz.ImageManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.MenuElement;
import age.of.civilizations2.jakowski.lukasz.SliderMenu;
import age.of.civilizations2.jakowski.lukasz.SoundsManager;
import age.of.civilizations2.jakowski.lukasz.Touch;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

class Menu_InGame_ProvinceAction_NuclearAttack
extends SliderMenu {
    protected Menu_InGame_ProvinceAction_NuclearAttack() {
        ArrayList<Object> menuElements = new ArrayList<Object>();
        menuElements.add(new Button_Game_NuclearAttack(null, CFG.game.getActiveProvinceID(), CFG.PADDING, CFG.PADDING, Game_Calendar.getCanColonize_TechLevel((int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())){

            protected void drawMenuElementHover2(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
                if (this.menuElementHover != null) {
                    this.menuElementHover.drawAlwaysOver(oSB, Touch.getMousePosX(), CFG.GAME_HEIGHT - CFG.map.getMapBG().getMinimapHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2);
                }
            }
        });
        if (CFG.SPECTATOR_MODE) {
            ((MenuElement)menuElements.get(0)).setClickable(false);
        }
        this.initMenu(null, 0, CFG.GAME_HEIGHT - CFG.map.getMapBG().getMinimapHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, menuElements, false, false);
        this.updateLanguage();
        CFG.fMOVE_MENU_PERCENTAGE = 5.0f;
        CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
    }

    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("NuclearAttack"));
        this.updatedButtonsWidth(CFG.PADDING, CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2);
    }

    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        float f;
        CFG.fMOVE_MENU_PERCENTAGE += (float)(System.currentTimeMillis() - CFG.lMOVE_MENU_TIME) / 300.0f * 95.0f;
        if (f > 100.0f) {
            CFG.fMOVE_MENU_PERCENTAGE = 100.0f;
        } else {
            CFG.setRender_3((boolean)true);
        }
        CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
        Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() + 1 - iTranslateY), (float)this.getWidth(), (float)(-this.getHeight() - 1));
        oSB.flush();
        ScissorStack.pushScissors((Rectangle)clipBounds);
        ImageManager.getImage((int)Images.bg_game_action).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage((int)Images.bg_game_action).getHeight() + (int)((float)this.getHeight() * (100.0f - CFG.fMOVE_MENU_PERCENTAGE) / 100.0f) - 1 + iTranslateY, this.getMenuElement(this.getMenuElementsSize() - 1).getPosX() + this.getMenuElement(this.getMenuElementsSize() - 1).getWidth() + CFG.PADDING + 1, this.getHeight() + 1, true, false);
        super.draw(oSB, iTranslateX, (int)((float)this.getHeight() * (100.0f - CFG.fMOVE_MENU_PERCENTAGE) / 100.0f) + iTranslateY, sliderMenuIsActive);
    }

    protected void beginClip(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
    }

    protected final void actionElement(int iID) {
        switch (iID) {
            case 0: {
                if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfBunker() <= 0) {
                    try {
                        int i;
                        int tempCostGold = DiplomacyManager.getNuclearAttackCost((int)CFG.game.getActiveProvinceID(), (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        int tempCostMovement = DiplomacyManager.getColonizeCost_Movement((int)CFG.game.getActiveProvinceID(), (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setEconomy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() - (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() / 2 + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() / 3));
                        for (i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNationalitiesSize(); ++i) {
                            int nCivId = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getCivID();
                            int nDamage = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getPopulation() - (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getPopulation() / 2 + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getPopulation() / 3);
                            CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().setPopulationOfCivID(nCivId, nDamage);
                        }
                        for (i = 0; i < CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getNumOfProvinces(); ++i) {
                            Civilization civ = CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                            if (CFG.game.getProvince(civ.getProvinceID(i)).isOccupied()) continue;
                            CFG.game.getProvince(civ.getProvinceID(i)).setHappiness(CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() - CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() / 2.0f);
                            CFG.game.getProvince(civ.getProvinceID(i)).setProvinceStability(CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() - CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() / 3.0f);
                        }
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setHappiness(0.0f);
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setProvinceStability(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceStability() / 3.0f);
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfArmoury(0);
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfNuclearReactor(0);
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfFarm() > 0) {
                            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfFarm(0);
                        }
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfFort() > 0) {
                            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfFort(0);
                        }
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfPort() > 0) {
                            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfPort(0);
                        }
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfLibrary() > 0) {
                            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfLibrary(0);
                        }
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfWatchTower(0);
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfSupply(0);
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfWorkshop() > 0) {
                            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfWorkshop(0);
                        }
                        Game_Render_Province.updateDrawProvinces();
                        for (i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmySize(); ++i) {
                            if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy(i) <= 0) continue;
                            CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateArmy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getCivID(), CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getArmy() - (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getArmy() / 2 + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getArmy() / 3));
                        }
                        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setNuclearWeapons(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNuclearWeapons() - 1);
                        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setMoney(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() - (long)tempCostGold);
                        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setMovePoints(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() - tempCostMovement);
                        CFG.gameAction.updateInGame_ProvinceInfo();
                        CFG.toast.setInView(CFG.langManager.get("NuclearAttacked"));
                        if (!CFG.game.getCivsAtWar(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                            CFG.game.declareWar(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), false);
                            CFG.toast.setInView(CFG.langManager.get("IsWar"), Color.RED);
                            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setAtNuclearWar();
                            CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setAtNuclearWar();
                        }
                        CFG.soundsManager.playSound(((Integer)SoundsManager.SOUND_NUCLEAR_EXPLOSION.get(ThreadLocalRandom.current().nextInt(0, SoundsManager.SOUND_NUCLEAR_EXPLOSION.size()))).intValue());
                        Event_GameData event = new Event_GameData();
                        event.setEventName(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName() + " " + CFG.langManager.get("InRuines"));
                        int nId = ThreadLocalRandom.current().nextInt(0, 100000);
                        event.setEventTag("NuclearExplosionA" + nId);
                        event.getEvent_PopUp().sText = "Test?";
                        event.getEvent_PopUp().showPopUp = true;
                        if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                            event.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                        } else {
                            event.setEventPicture("/nuclear_event/secret.png");
                        }
                        event.getEvent_PopUp().sText = CFG.langManager.get("NuclearAttacker" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName()).replace("%cName", CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName());
                        Event_Decision good = new Event_Decision();
                        good.sTitle = CFG.langManager.get("ENOkay").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENOkay").split(";").length)];
                        event.lDecisions.add(good);
                        event.setCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        event.setRepeatable(false);
                        event.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        event.setEventDate_Until(Game_Calendar.currentDay + 1, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        event.setWasTriedToRunOnce(true);
                        event.setWasFired(false);
                        System.out.println("Hey!");
                        CFG.eventsManager.addEvent(event);
                        CFG.eventsManager.runEvent_Tag("NuclearExplosionA" + nId);
                        Event_GameData dEvent = new Event_GameData();
                        dEvent.setEventName(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName() + " " + CFG.langManager.get("InRuines"));
                        int dNId = ThreadLocalRandom.current().nextInt(0, 100000);
                        dEvent.setEventTag("NuclearExplosionD" + dNId);
                        dEvent.getEvent_PopUp().sText = "Test?";
                        dEvent.getEvent_PopUp().showPopUp = true;
                        if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                            dEvent.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                        } else {
                            dEvent.setEventPicture("/nuclear_event/secret.png");
                        }
                        dEvent.getEvent_PopUp().sText = CFG.langManager.get("NuclearDefender" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName()).replace("%cName", CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName());
                        Event_Decision bad = new Event_Decision();
                        bad.sTitle = CFG.langManager.get("ENBad").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENBad").split(";").length)];
                        dEvent.lDecisions.add(bad);
                        dEvent.setCivID(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                        dEvent.setRepeatable(false);
                        dEvent.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        dEvent.setEventDate_Until(Game_Calendar.currentDay + 1, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        dEvent.setWasTriedToRunOnce(true);
                        dEvent.setWasFired(false);
                        CFG.eventsManager.addEvent(dEvent);
                        CFG.eventsManager.runEvent_Tag("NuclearExplosionD" + dNId);
                        CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);
                        CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(true);
                        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setAtNuclearWar();
                        CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setAtNuclearWar();
                    }
                    catch (IndexOutOfBoundsException ex) {
                        CFG.exceptionStack((Throwable)ex);
                        ex.printStackTrace();
                    }
                    break;
                }
                try {
                    int i;
                    int tempCostGold = DiplomacyManager.getNuclearAttackCost((int)CFG.game.getActiveProvinceID(), (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    int tempCostMovement = DiplomacyManager.getColonizeCost_Movement((int)CFG.game.getActiveProvinceID(), (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).setEconomy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() - (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() / 2 + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() / 3));
                    for (i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNationalitiesSize(); ++i) {
                        int nCivId = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getCivID();
                        int nDamage = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getPopulation() - (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getPopulation() / 3 + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getNational(i).getPopulation() / 4);
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().setPopulationOfCivID(nCivId, nDamage);
                    }
                    for (i = 0; i < CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getNumOfProvinces(); ++i) {
                        Civilization civ = CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                        if (CFG.game.getProvince(civ.getProvinceID(i)).isOccupied()) continue;
                        CFG.game.getProvince(civ.getProvinceID(i)).setHappiness(CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() - CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() / 3.0f);
                        CFG.game.getProvince(civ.getProvinceID(i)).setProvinceStability(CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() - CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() / 3.0f);
                    }
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).setHappiness(0.0f);
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).setProvinceStability(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceStability() / 3.0f);
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfArmoury(0);
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfNuclearReactor(0);
                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfFarm() > 0) {
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfFarm(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfFarm()));
                    }
                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfFort() > 0) {
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfFort(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfFort()));
                    }
                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfPort() > 0) {
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfPort(0);
                    }
                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfLibrary() > 0) {
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfLibrary(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfLibrary()));
                    }
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfWatchTower(0);
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfSupply(0);
                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfWorkshop() > 0) {
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfWorkshop(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfWorkshop()));
                    }
                    Game_Render_Province.updateDrawProvinces();
                    for (i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmySize(); ++i) {
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy(i) <= 0) continue;
                        CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateArmy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getCivID(), CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getArmy() - (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getArmy() / 3 + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(i).getArmy() / 4));
                    }
                    CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setNuclearWeapons(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNuclearWeapons() - 1);
                    CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setMoney(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() - (long)tempCostGold);
                    CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setMovePoints(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() - tempCostMovement);
                    CFG.gameAction.updateInGame_ProvinceInfo();
                    CFG.toast.setInView(CFG.langManager.get("NuclearAttacked"));
                    if (!CFG.game.getCivsAtWar(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                        CFG.game.declareWar(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), false);
                        CFG.toast.setInView(CFG.langManager.get("IsWar"), Color.RED);
                        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setAtNuclearWar();
                        CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setAtNuclearWar();
                    }
                    CFG.soundsManager.playSound(((Integer)SoundsManager.SOUND_NUCLEAR_EXPLOSION.get(ThreadLocalRandom.current().nextInt(0, SoundsManager.SOUND_NUCLEAR_EXPLOSION.size()))).intValue());
                    Event_GameData event = new Event_GameData();
                    event.setEventName(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName() + " " + CFG.langManager.get("InRuines"));
                    int nId = ThreadLocalRandom.current().nextInt(0, 100000);
                    event.setEventTag("NuclearExplosionA" + nId);
                    event.getEvent_PopUp().sText = "Test?";
                    event.getEvent_PopUp().showPopUp = true;
                    if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                        event.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                    } else {
                        event.setEventPicture("/nuclear_event/secret.png");
                    }
                    event.getEvent_PopUp().sText = CFG.langManager.get("NuclearAttacker" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName()).replace("%cName", CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName());
                    Event_Decision good = new Event_Decision();
                    good.sTitle = CFG.langManager.get("ENOkay").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENOkay").split(";").length)];
                    event.lDecisions.add(good);
                    event.setCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    event.setRepeatable(false);
                    event.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                    event.setEventDate_Until(Game_Calendar.currentDay + 1, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                    event.setWasTriedToRunOnce(true);
                    event.setWasFired(false);
                    System.out.println("Hey!");
                    CFG.eventsManager.addEvent(event);
                    CFG.eventsManager.runEvent_Tag("NuclearExplosionA" + nId);
                    Event_GameData dEvent = new Event_GameData();
                    dEvent.setEventName(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName() + " " + CFG.langManager.get("InRuines"));
                    int dNId = ThreadLocalRandom.current().nextInt(0, 100000);
                    dEvent.setEventTag("NuclearExplosionD" + dNId);
                    dEvent.getEvent_PopUp().sText = "Test?";
                    dEvent.getEvent_PopUp().showPopUp = true;
                    if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                        dEvent.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                    } else {
                        dEvent.setEventPicture("/nuclear_event/secret.png");
                    }
                    dEvent.getEvent_PopUp().sText = CFG.langManager.get("NuclearDefender" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName()).replace("%cName", CFG.game.getProvince(CFG.game.getActiveProvinceID()).getName());
                    Event_Decision bad = new Event_Decision();
                    bad.sTitle = CFG.langManager.get("ENBad").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENBad").split(";").length)];
                    dEvent.lDecisions.add(bad);
                    dEvent.setCivID(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                    dEvent.setRepeatable(false);
                    dEvent.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                    dEvent.setEventDate_Until(Game_Calendar.currentDay + 1, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                    dEvent.setWasTriedToRunOnce(true);
                    dEvent.setWasFired(false);
                    CFG.eventsManager.addEvent(dEvent);
                    CFG.eventsManager.runEvent_Tag("NuclearExplosionD" + dNId);
                    CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);
                    CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(true);
                    CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setAtNuclearWar();
                    CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setAtNuclearWar();
                    break;
                }
                catch (IndexOutOfBoundsException ex) {
                    CFG.exceptionStack((Throwable)ex);
                    ex.printStackTrace();
                }
            }
        }
    }

    protected void setVisible(boolean visible) {
        if (visible && this.getVisible() != visible) {
            CFG.fMOVE_MENU_PERCENTAGE = 5.0f;
            CFG.lMOVE_MENU_TIME = System.currentTimeMillis();
        }
        super.setVisible(visible);
    }

    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_InGame();
    }
}
