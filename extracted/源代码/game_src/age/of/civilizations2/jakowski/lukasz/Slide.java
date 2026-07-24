// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Slide extends MenuElement
{
    protected Slide(final int iPosX, final int iPosY, final boolean visible) {
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(ImageManager.getImage(Images.slide_bg).getWidth() * 2);
        this.setHeight(ImageManager.getImage(Images.slide_bg).getHeight() * 2);
        this.setVisible(visible);
        this.typeOfElement = TypeOfElement.SLIDE;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (isActive) {
            oSB.setColor(1.0f, 1.0f, 1.0f, 0.85f);
        }
        ImageManager.getImage(Images.slide_bg).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY);
        ImageManager.getImage(Images.slide_bg).draw(oSB, this.getPosX() + ImageManager.getImage(Images.slide_bg).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true);
        ImageManager.getImage(Images.slide_bg).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + ImageManager.getImage(Images.slide_bg).getHeight() + iTranslateY, false, true);
        ImageManager.getImage(Images.slide_bg).draw(oSB, this.getPosX() + ImageManager.getImage(Images.slide_bg).getWidth() + iTranslateX, this.getPosY() + ImageManager.getImage(Images.slide_bg).getHeight() + iTranslateY, true, true);
        oSB.setColor(Color.WHITE);
    }
}
