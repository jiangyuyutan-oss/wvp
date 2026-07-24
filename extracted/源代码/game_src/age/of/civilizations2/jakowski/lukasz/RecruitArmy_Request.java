// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class RecruitArmy_Request
{
    private int iArmy;
    private int iProvinceID;
    private int iArmyWidth;
    
    protected RecruitArmy_Request(final int iProvinceID, final int iArmy) {
        this.iArmyWidth = 0;
        this.iProvinceID = iProvinceID;
        this.setArmy(iArmy);
    }
    
    protected final int getArmy() {
        return this.iArmy;
    }
    
    protected final void setArmy(final int iArmy) {
        this.iArmy = iArmy;
        try {
            CFG.glyphLayout.setText(CFG.fontArmy, "" + iArmy);
            this.iArmyWidth = (int)CFG.glyphLayout.width;
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final int getProvinceID() {
        return this.iProvinceID;
    }
    
    protected final void setProvinceID(final int iProvinceID) {
        this.iProvinceID = iProvinceID;
    }
    
    protected final int getArmyWidth() {
        return this.iArmyWidth;
    }
}
