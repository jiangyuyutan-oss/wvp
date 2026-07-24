// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civilization_GameData3 implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sCivTag;
    private int iR;
    private int iG;
    private int iB;
    protected Civilization_ServiceRibbon_GameData sr_GameData;
    
    protected Civilization_GameData3() {
        this.sr_GameData = new Civilization_ServiceRibbon_GameData();
        this.sCivTag = "";
    }
    
    protected Civilization_GameData3(final String sCivTag, final int iR, final int iG, final int iB) {
        this.sr_GameData = new Civilization_ServiceRibbon_GameData();
        this.sCivTag = sCivTag;
        this.iR = iR;
        this.iG = iG;
        this.iB = iB;
    }
    
    protected final void setCivTag(final String nCivTag) {
        this.sCivTag = nCivTag;
    }
    
    protected final String getCivTag() {
        return this.sCivTag;
    }
    
    protected final void setR(final int nR) {
        this.iR = nR;
    }
    
    protected final int getR() {
        return this.iR;
    }
    
    protected final void setG(final int nG) {
        this.iG = nG;
    }
    
    protected final int getG() {
        return this.iG;
    }
    
    protected final void setB(final int nB) {
        this.iB = nB;
    }
    
    protected final int getB() {
        return this.iB;
    }
}
