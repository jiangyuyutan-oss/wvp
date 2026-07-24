// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Event_Date implements Serializable
{
    protected int iEventDay;
    protected int iEventMonth;
    protected int iEventYear;
    protected static final int NOT_SET_UPED = 9999999;
    
    Event_Date() {
        this.iEventDay = 1;
        this.iEventMonth = 1;
        this.iEventYear = 9999999;
    }
}
