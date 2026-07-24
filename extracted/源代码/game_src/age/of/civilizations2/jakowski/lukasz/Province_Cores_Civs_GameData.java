// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Province_Cores_Civs_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iCivID;
    protected float fPercPop;
    
    protected Province_Cores_Civs_GameData(final int nCivID, final int nPerc) {
        this.iCivID = nCivID;
        this.fPercPop = nPerc / 100.0f;
    }
    
    protected final void setPerc(final float nPerc) {
        this.fPercPop = nPerc;
        if (this.fPercPop < 0.01f) {
            this.fPercPop = 0.01f;
        }
        else if (this.fPercPop > 1.0f) {
            this.fPercPop = 1.0f;
        }
    }
}
