// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Event_Decision implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected String sTitle;
    protected List<Event_Outcome> lOutcomes;
    protected int iAIChance;
    
    public Event_Decision() {
        this.sTitle = "";
        this.lOutcomes = new ArrayList<Event_Outcome>();
        this.iAIChance = 100;
    }
    
    protected final void executeDecision() {
        for (int i = 0; i < this.lOutcomes.size(); ++i) {
            this.lOutcomes.get(i).outcomeAction();
        }
    }
}
