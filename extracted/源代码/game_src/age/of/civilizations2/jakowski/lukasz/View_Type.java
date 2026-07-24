// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class View_Type
{
    protected boolean drawCivNamesOver;
    protected boolean canMoveArmy;
    protected Game_Render.Renderer oRenderer;
    protected Game_Render_Province.DrawProvinces drawProvinces;
    
    View_Type() {
        this.drawCivNamesOver = false;
        this.canMoveArmy = false;
    }
    
    protected void enableViewAction() {
    }
    
    protected void disableViewAction() {
    }
    
    protected void updateActiveCivInfo_ExtraAction(final int newCivID) {
    }
    
    protected void updateActiveProvinceID_ExtraAction(final int oldProvince, final int newProvince) {
    }
    
    protected void setActiveProvinceAction() {
    }
    
    protected MenuElement_Hover getProvinceInformations() {
        return null;
    }
}
