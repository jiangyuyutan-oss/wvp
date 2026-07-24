// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Button_Transparent extends Button
{
    protected Button_Transparent(final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super.init("", 0, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
        this.typeOfElement = TypeOfElement.BUTTON_TRANSPARENT;
    }
    
    protected Button_Transparent(final int iTextPos, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super.init("", iTextPos, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
        this.typeOfElement = TypeOfElement.BUTTON_TRANSPARENT;
    }
}
