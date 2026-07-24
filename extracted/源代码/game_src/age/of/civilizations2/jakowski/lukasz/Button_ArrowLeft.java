// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_ArrowLeft extends Button
{
    protected Button_ArrowLeft(final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super.init("", 0, iPosX, iPosY, iWidth, iHeight, true, true, false, false, null);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.75f));
            ImageManager.getImage(Images.btn_up).draw(oSB, this.getPosX() + ImageManager.getImage(Images.btn_up).getHeight() / 2 + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.btn_up).getWidth() / 2 - ImageManager.getImage(Images.btn_up).getHeight() + iTranslateY, ImageManager.getImage(Images.btn_up).getWidth(), ImageManager.getImage(Images.btn_up).getHeight(), 270.0f);
            oSB.setColor(Color.WHITE);
        }
        else {
            ImageManager.getImage(Images.btn_up).draw(oSB, this.getPosX() + ImageManager.getImage(Images.btn_up).getHeight() / 2 + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.btn_up).getWidth() / 2 - ImageManager.getImage(Images.btn_up).getHeight() + iTranslateY, ImageManager.getImage(Images.btn_up).getWidth(), ImageManager.getImage(Images.btn_up).getHeight(), 270.0f);
        }
    }
}
