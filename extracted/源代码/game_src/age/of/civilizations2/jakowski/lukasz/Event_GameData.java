// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Event_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sEventName;
    private String sEventTag;
    private String sEventPicture;
    private boolean wasFired;
    private boolean wasTriedToRunOnce;
    private boolean repeatable;
    private int iCivID_Recipient;
    private Event_PopUp event_PopUp;
    protected List<Event_Trigger> lTriggers;
    protected List<Event_Decision> lDecisions;
    private Event_Date eventDate_Since;
    private Event_Date eventDate_Until;
    
    protected Event_GameData() {
        this.sEventName = "";
        this.sEventPicture = "";
        this.wasFired = false;
        this.wasTriedToRunOnce = false;
        this.repeatable = false;
        this.iCivID_Recipient = -1;
        this.event_PopUp = new Event_PopUp();
        this.lTriggers = new ArrayList<Event_Trigger>();
        this.lDecisions = new ArrayList<Event_Decision>();
        this.eventDate_Since = new Event_Date();
        this.eventDate_Until = new Event_Date();
        this.sEventTag = System.currentTimeMillis() + CFG.extraRandomTag();
        this.lDecisions = new ArrayList<Event_Decision>();
    }
    
    protected final void checkTriggers() {
        for (int i = 0; i < this.getTriggersSize(); ++i) {
            if (this.getTrigger(i).lConditions.size() == 0) {
                this.removeTrigger(i--);
            }
        }
    }
    
    protected final void checkDecisions() {
        for (int i = 0; i < this.lDecisions.size(); ++i) {
            if (this.lDecisions.get(i).lOutcomes.size() == 0 && this.lDecisions.get(i).sTitle.equals("")) {
                this.lDecisions.remove(i--);
            }
        }
    }
    
    protected final String getEventTag() {
        return this.sEventTag;
    }
    
    protected final void setEventTag(final String sEventTag) {
        this.sEventTag = sEventTag;
    }
    
    protected final String getEventName() {
        return this.sEventName;
    }
    
    protected final void setEventName(final String sEventName) {
        this.sEventName = sEventName;
    }
    
    protected final int getCivID() {
        return this.iCivID_Recipient;
    }
    
    protected final void setCivID(final int iCivID_Recipient) {
        this.iCivID_Recipient = iCivID_Recipient;
    }
    
    protected final boolean getWasFired() {
        return this.wasFired;
    }
    
    protected final void setWasFired(final boolean wasFired) {
        this.wasFired = wasFired;
    }
    
    protected final Event_Date getEventDate_Since() {
        return this.eventDate_Since;
    }
    
    protected final void setEventDate_Since(final int nDay, final int nMonth, final int nYear) {
        this.eventDate_Since.iEventDay = nDay;
        this.eventDate_Since.iEventMonth = nMonth;
        this.eventDate_Since.iEventYear = nYear;
    }
    
    protected final Event_Date getEventDate_Until() {
        return this.eventDate_Until;
    }
    
    protected final void setEventDate_Until(final int nDay, final int nMonth, final int nYear) {
        this.eventDate_Until.iEventDay = nDay;
        this.eventDate_Until.iEventMonth = nMonth;
        this.eventDate_Until.iEventYear = nYear;
    }
    
    protected final Event_PopUp getEvent_PopUp() {
        return this.event_PopUp;
    }
    
    protected final int getTriggersSize() {
        return this.lTriggers.size();
    }
    
    protected final Event_Trigger getTrigger(final int i) {
        return this.lTriggers.get(i);
    }
    
    protected final void addNewTrigger() {
        this.lTriggers.add(new Event_Trigger());
    }
    
    protected final void removeTrigger(final int i) {
        this.lTriggers.remove(i);
    }
    
    protected final String getEventPicture() {
        return this.sEventPicture;
    }
    
    protected final void setEventPicture(final String sEventPicture) {
        this.sEventPicture = sEventPicture;
    }
    
    protected final boolean getWasTriedToRunOnce() {
        return this.wasTriedToRunOnce;
    }
    
    protected final void setWasTriedToRunOnce(final boolean wasTriedToRunOnce) {
        this.wasTriedToRunOnce = wasTriedToRunOnce;
    }
    
    protected final boolean getRepeatable() {
        return this.repeatable;
    }
    
    protected final void setRepeatable(final boolean repeatable) {
        this.repeatable = repeatable;
    }
}
