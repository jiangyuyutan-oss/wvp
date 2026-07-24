// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class MenuElement_Hover_Graph_Data
{
    private int iCivID;
    private String sText;
    
    protected MenuElement_Hover_Graph_Data(final int iCivID, final String sText) {
        this.iCivID = iCivID;
        this.sText = sText;
    }
    
    protected final int getCivID() {
        return this.iCivID;
    }
    
    protected final void setCivID(final int iCivID) {
        this.iCivID = iCivID;
    }
    
    protected final String getText() {
        return this.sText;
    }
    
    protected final void setText(final String sText) {
        this.sText = sText;
    }
}
