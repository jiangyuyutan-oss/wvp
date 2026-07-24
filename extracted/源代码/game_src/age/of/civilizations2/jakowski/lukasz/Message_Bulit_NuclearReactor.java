/**
 * ============================================================
 * [核弹系统新增] 核反应堆建造完成消息
 * ============================================================
 *
 * 【功能说明】
 * 核反应堆建造队列完成后发送此消息通知玩家。
 * 消息类型为 BUILT_NUCLEARREACTOR，带 1 回合有效期。
 *
 * 【核弹系统新增点】
 * 1. 整个类为核弹系统全新添加
 * 2. getImageID() —— 返回核武器图标 top_nuclear_weapons
 * 3. onAccept()/onDecline() —— 显示省份名 + 核反应堆名称的 Toast
 * 4. getHover() —— 悬停显示建造详情：
 *    - 所在省份 + 国旗
 *    - 核反应堆名称 + 核武器图标
 *    - "ReducesTheCostOfRecruitmentPerUnitByOneGold"
 *    - 消息过期时间
 * 5. onAction() —— 点击跳转到建造省份
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Message_Bulit_NuclearReactor extends Message {

    protected Message_Bulit_NuclearReactor(int fromCivID, int iValue) {
        super(fromCivID, iValue);
        this.messageType = Message_Type.BUILT_NUCLEARREACTOR;
        this.iNumOfTurnsLeft = 1;
    }

    protected void onAction(int iMessageID) {
        CFG.game.setActiveProvinceID(this.iValue);
        CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())
            .getCivilization_Diplomacy_GameData().messageBox
            .getMessage(iMessageID)
            .onDecline(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())
            .getCivilization_Diplomacy_GameData().messageBox.removeMessage(iMessageID);
        CFG.menuManager.rebuildInGame_Messages();
    }

    protected void onAccept(int iCivID) {
        if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == iCivID) {
            ArrayList<String> lMess = new ArrayList<>();
            ArrayList<Color> lColors = new ArrayList<>();
            // [核弹系统新增] 显示 "省份名: 核反应堆等级名称"
            lMess.add((CFG.game.getProvince(this.iValue).getName().length() > 0
                ? CFG.game.getProvince(this.iValue).getName() + ": " : "")
                + CFG.langManager.get(BuildingsManager.getNuclearReactor_Name(
                    CFG.game.getProvince(this.iValue).getLevelOfNuclearReactor())));
            lColors.add(CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setInView(lMess, lColors);
            CFG.toast.setTimeInView(6000);
        }
    }

    protected void onDecline(int iCivID) {
        if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == iCivID) {
            ArrayList<String> lMess = new ArrayList<>();
            ArrayList<Color> lColors = new ArrayList<>();
            lMess.add((CFG.game.getProvince(this.iValue).getName().length() > 0
                ? CFG.game.getProvince(this.iValue).getName() + ": " : "")
                + CFG.langManager.get(BuildingsManager.getNuclearReactor_Name(
                    CFG.game.getProvince(this.iValue).getLevelOfNuclearReactor())));
            lColors.add(CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setInView(lMess, lColors);
            CFG.toast.setTimeInView(6000);
        }
    }

    /**
     * [核弹系统新增] 消息图标使用核武器图标
     */
    protected int getImageID() {
        return Images.top_nuclear_weapons;
    }

    protected int getBGImageID() {
        return Images.messages_g;
    }

    protected MenuElement_Hover_v2 getHover() {
        ArrayList<MenuElement_Hover_v2_Element2> nElements = new ArrayList<>();
        ArrayList<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<>();
        // [核弹系统新增] 悬停提示: 建造省份 + 国旗
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            CFG.langManager.get("BuildingBuiltIn") + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            CFG.game.getProvince(this.iValue).getName().length() > 0
                ? CFG.game.getProvince(this.iValue).getName()
                : CFG.langManager.get("Province")));
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iFromCivID, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        // [核弹系统新增] 显示核反应堆名称 + 核武器图标
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            CFG.langManager.get(BuildingsManager.getNuclearReactor_Name(
                CFG.game.getProvince(this.iValue).getLevelOfNuclearReactor())),
            CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_nuclear_weapons, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" - "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            CFG.langManager.get("ReducesTheCostOfRecruitmentPerUnitByOneGold"),
            CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_message));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            CFG.langManager.get("MessageWillExpireIn") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            CFG.langManager.get("TurnsX", this.iNumOfTurnsLeft) + " ",
            CFG.COLOR_TEXT_MODIFIER_NEUTRAL2));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            "[" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + this.iNumOfTurnsLeft) + "]",
            CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        if (CFG.game.getCiv(this.iFromCivID).civGameData.leaderData != null) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(
                CFG.game.getCiv(this.iFromCivID).civGameData.leaderData.getName(),
                CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iFromCivID, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
        }
        return new MenuElement_Hover_v2(nElements);
    }
}
