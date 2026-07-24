// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Event_Trigger implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Event_Conditions> lConditions;
    protected Event_Type triggerType;
    
    Event_Trigger() {
        this.lConditions = new ArrayList<Event_Conditions>();
        this.triggerType = Event_Type.AND;
    }
    
    protected final boolean getTriggerOut() {
        for (int i = 0; i < this.lConditions.size(); ++i) {
            if (this.lConditions.get(i).conditionType == Event_Type.OR && this.lConditions.get(i).outCondition()) {
                return true;
            }
        }
        for (int i = 0; i < this.lConditions.size(); ++i) {
            if (this.lConditions.get(i).conditionType != Event_Type.OR) {
                if (this.lConditions.get(i).conditionType == Event_Type.AND) {
                    if (!this.lConditions.get(i).outCondition()) {
                        return false;
                    }
                }
                else if (this.lConditions.get(i).conditionType == Event_Type.NOT && this.lConditions.get(i).outCondition()) {
                    return false;
                }
            }
        }
        return true;
    }
    
    protected final String getTriggerText() {
        String out = "";
        for (int i = 0; i < this.lConditions.size() & i < 5; ++i) {
            out = out + "" + this.lConditions.get(i).getConditionText() + " ";
        }
        return out;
    }
}
