// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civ_Task implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected Civ_Task_Type taskType;
    protected int iProvinceID;
    
    Civ_Task() {
        this.taskType = Civ_Task_Type.ASSIMILATE_PROVINCE;
    }
    
    protected boolean runTask() {
        return true;
    }
}
