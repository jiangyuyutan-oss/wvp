/**
 * ============================================================
 * [核弹系统新增] 核武器生产完成消息
 * ============================================================
 *
 * 【功能说明】
 * 当核反应堆完成核武器生产周期后，系统发送此消息通知玩家。
 * 消息类型为 BUILT_NUCLEARREACTOR，有效期 1 回合。
 *
 * 【核弹系统新增点】
 * 1. 整个类为核弹系统全新添加
 * 2. getImageID() —— 返回核武器图标 top_nuclear_weapons
 * 3. onAccept()/onDecline() —— 显示 "CreatedNuclearWeapon" Toast 提示
 * 4. onAction() —— 点击消息时跳转到对应省份
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Message_Producted_NuclearWeapon extends Message {

    protected Message_Producted_NuclearWeapon(int fromCivID, int iValue) {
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
            // [核弹系统新增] 显示核武器生产完成提示
            CFG.toast.setInView(CFG.langManager.get("CreatedNuclearWeapon"), Color.RED);
            CFG.toast.setTimeInView(6000);
        }
    }

    protected void onDecline(int iCivID) {
        if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == iCivID) {
            CFG.toast.setInView(CFG.langManager.get("CreatedNuclearWeapon"), Color.RED);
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
        // [核弹系统新增] 悬停提示显示核武器图标 + "CreatedNewNuclearWeapon"
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_nuclear_weapons, CFG.PADDING, 0));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(
            CFG.langManager.get("CreatedNewNuclearWeapon"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        return new MenuElement_Hover_v2(nElements);
    }
}
