// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Space extends MenuElement
{
    protected Space(final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        this.typeOfElement = TypeOfElement.SPACE;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
        this.setClickable(false);
    }
}
