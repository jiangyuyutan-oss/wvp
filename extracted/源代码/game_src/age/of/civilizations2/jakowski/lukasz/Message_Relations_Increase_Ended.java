// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Message_Relations_Increase_Ended extends Message
{
    protected Message_Relations_Increase_Ended(final int byCivID) {
        super(byCivID, 0);
        this.messageType = Message_Type.RELATIONS_INCREASE_ENDED;
        this.iNumOfTurnsLeft = 2;
    }
    
    @Override
    protected void onAction(final int iMessageID) {
        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.getMessage(iMessageID).onDecline(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.removeMessage(iMessageID);
        CFG.menuManager.rebuildInGame_Messages();
    }
    
    @Override
    protected void onAccept(final int iCivID) {
        if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == iCivID) {
            final List<String> lMess = new ArrayList<String>();
            final List<Color> lColors = new ArrayList<Color>();
            lMess.add(CFG.langManager.get("TheDiplomatEndedImprovingRelationsBetweenOurCivilizations"));
            lColors.add(CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            lMess.add(CFG.game.getCiv(this.iFromCivID).getCivName() + " - " + CFG.game.getCiv(iCivID).getCivName());
            lColors.add(Color.WHITE);
            CFG.toast.setInView(lMess, lColors);
            CFG.toast.setTimeInView(6000);
        }
    }
    
    @Override
    protected void onDecline(final int iCivID) {
        if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == iCivID) {
            final List<String> lMess = new ArrayList<String>();
            final List<Color> lColors = new ArrayList<Color>();
            lMess.add(CFG.langManager.get("TheDiplomatEndedImprovingRelationsBetweenOurCivilizations"));
            lColors.add(CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            lMess.add(CFG.game.getCiv(this.iFromCivID).getCivName() + " - " + CFG.game.getCiv(iCivID).getCivName());
            lColors.add(Color.WHITE);
            CFG.toast.setInView(lMess, lColors);
            CFG.toast.setTimeInView(6000);
        }
    }
    
    @Override
    protected int getImageID() {
        return Images.diplo_relations_inc;
    }
    
    @Override
    protected int getBGImageID() {
        return Images.messages;
    }
    
    @Override
    protected MenuElement_Hover_v2 getHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("TheDiplomatEndedImprovingRelationsBetweenOurCivilizations"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_relations, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iFromCivID));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.iFromCivID).getCivName()));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_relations_inc, CFG.PADDING, CFG.PADDING));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName()));
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_message));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MessageWillExpireIn") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("TurnsX", this.iNumOfTurnsLeft) + " ", CFG.COLOR_TEXT_MODIFIER_NEUTRAL2));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("[" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + this.iNumOfTurnsLeft) + "]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        if (CFG.game.getCiv(this.iFromCivID).civGameData.leaderData != null) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.iFromCivID).civGameData.leaderData.getName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iFromCivID, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
        }
        return new MenuElement_Hover_v2(nElements);
    }
}
