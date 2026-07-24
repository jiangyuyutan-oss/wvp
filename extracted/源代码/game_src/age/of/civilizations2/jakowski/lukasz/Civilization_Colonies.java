// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civilization_Colonies implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iProvinceID;
    protected int iTurnID;
    
    protected Civilization_Colonies(final int nProvinceID) {
        this.iProvinceID = nProvinceID;
    }
}
