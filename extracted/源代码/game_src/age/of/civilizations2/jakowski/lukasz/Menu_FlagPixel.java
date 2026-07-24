// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Menu_FlagPixel extends MenuElement
{
    protected Menu_FlagPixel(final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        this.typeOfElement = TypeOfElement.FLAG_PIXEL;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
    }
    
    @Override
    protected final void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final int flagPixelID) {
        oSB.setColor(CFG.FlagPixelColor.getR(flagPixelID), CFG.FlagPixelColor.getG(flagPixelID), CFG.FlagPixelColor.getB(flagPixelID), CFG.FlagPixelColor.getA(flagPixelID));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(Color.WHITE);
    }
}
