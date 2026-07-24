// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

public class Slider_FlagAction_Clear_Adm extends Slider_FlagAction_Clear_Tech
{
    protected Slider_FlagAction_Clear_Adm(final float fModifier, final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        super(fModifier, sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
    }
    
    @Override
    protected String getTextLeft() {
        if (this.getCurrent() > 0) {
            return "-" + (int)(this.getCurrent() * this.fModifier * 100.0f) / 100.0f + "%";
        }
        return "";
    }
}
