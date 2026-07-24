// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civilization_SentMessages implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iToCivID;
    protected Message_Type messageType;
    protected int iSentInTurnID;
    
    protected Civilization_SentMessages(final int iToCivID, final Message_Type messageType) {
        this.messageType = Message_Type.GIFT;
        this.iToCivID = iToCivID;
        this.messageType = messageType;
        this.iSentInTurnID = Game_Calendar.TURN_ID;
    }
}
