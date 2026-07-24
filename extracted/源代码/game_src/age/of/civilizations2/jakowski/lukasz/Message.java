// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import java.io.Serializable;

class Message implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iFromCivID;
    protected int iValue;
    protected int iValue2;
    protected int iNumOfTurnsLeft;
    protected TradeRequest_GameData tradeRequest;
    protected Ultimatum_GameData ultimatum;
    protected String TAG;
    protected Message_Type messageType;
    protected boolean requestsResponse;
    protected boolean willPauseTheGame;
    
    protected Message(final int fromCivID, final int iValue) {
        this.iFromCivID = -1;
        this.iValue = 1;
        this.iValue2 = 1;
        this.iNumOfTurnsLeft = 4;
        this.tradeRequest = null;
        this.ultimatum = null;
        this.TAG = null;
        this.messageType = Message_Type.JOIN_ALLIANCE;
        this.requestsResponse = false;
        this.willPauseTheGame = false;
        this.iFromCivID = fromCivID;
        this.iValue = iValue;
    }
    
    protected void onAction(final int iMessageID) {
        CFG.menuManager.rebuildInGame_Message_Alliance(this.iFromCivID, iMessageID, this.iValue);
    }
    
    protected void onAccept(final int iCivID) {
        DiplomacyManager.acceptAllianceProposal(iCivID, this.iFromCivID);
    }
    
    protected void onDecline(final int iCivID) {
        DiplomacyManager.declineAllianceProposal(iCivID, this.iFromCivID);
    }
    
    protected int getImageID() {
        return Images.diplo_alliance;
    }
    
    protected int getBGImageID() {
        return Images.messages;
    }
    
    protected MenuElement_Hover_v2 getHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Alliance"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(this.getImageID(), CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iFromCivID));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("CivAWantsToJoinAlliance", CFG.game.getCiv(this.iFromCivID).getCivName())));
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
        return new MenuElement_Hover_v2(nElements);
    }
    
    protected final boolean updateNextTurn() {
        final int iNumOfTurnsLeft = this.iNumOfTurnsLeft - 1;
        this.iNumOfTurnsLeft = iNumOfTurnsLeft;
        return iNumOfTurnsLeft <= 0;
    }
}
