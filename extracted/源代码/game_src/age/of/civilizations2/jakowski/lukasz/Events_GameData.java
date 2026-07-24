// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Events_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Event_GameData> lEvents;
    protected int iEventsSize;
    
    Events_GameData() {
        this.lEvents = new ArrayList<Event_GameData>();
        this.iEventsSize = 0;
    }
}
