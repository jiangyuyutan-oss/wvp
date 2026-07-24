// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Difficulty_Level extends MenuElement
{
    protected static final Color COLOR_BG;
    protected static final Color COLOR_BG_DIFF;
    private float fPercentage;
    private long lTime;
    protected int iCurrentPosX;
    
    protected Difficulty_Level(final int iPosX, final int iPosY, final int iWidth, final int iHeight, final float fPercentage) {
        this.fPercentage = 1.0f;
        this.lTime = 0L;
        this.iCurrentPosX = 0;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
        this.fPercentage = fPercentage;
        this.updateSlider(-1);
        this.lTime = System.currentTimeMillis();
        this.typeOfElement = TypeOfElement.BUTTON;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (System.currentTimeMillis() < this.lTime + 425L) {
            this.iCurrentPosX = (int)(this.getWidth() * this.fPercentage * ((System.currentTimeMillis() - this.lTime) / 425.0f));
            this.iCurrentPosX = (int)Math.min((float)this.iCurrentPosX, this.getWidth() * this.fPercentage);
            CFG.setRender_3(true);
        }
        else {
            this.iCurrentPosX = (int)(this.getWidth() * this.fPercentage);
        }
        oSB.setColor(Difficulty_Level.COLOR_BG);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(Difficulty_Level.COLOR_BG_DIFF);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - 1 + iTranslateY, this.iCurrentPosX, this.getHeight());
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.iCurrentPosX + iTranslateX, this.getPosY() + 2 + iTranslateY, 1, this.getHeight() - 4);
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.difficulty_box).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.difficulty_box).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.difficulty_box).getWidth(), this.getHeight() - ImageManager.getImage(Images.difficulty_box).getHeight());
        ImageManager.getImage(Images.difficulty_box).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.difficulty_box).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.difficulty_box).getHeight() + iTranslateY, ImageManager.getImage(Images.difficulty_box).getWidth(), this.getHeight() - ImageManager.getImage(Images.difficulty_box).getHeight(), true);
        ImageManager.getImage(Images.difficulty_box).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.difficulty_box).getHeight() * 2 + iTranslateY, this.getWidth() - ImageManager.getImage(Images.difficulty_box).getWidth(), ImageManager.getImage(Images.difficulty_box).getHeight(), false, true);
        ImageManager.getImage(Images.difficulty_box).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.difficulty_box).getWidth() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.difficulty_box).getHeight() + iTranslateY, true, true);
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.fPercentage = nCurrent / 100.0f;
        this.lTime = System.currentTimeMillis();
    }
    
    @Override
    protected int getCurrent() {
        return (int)(this.fPercentage * 100.0f);
    }
    
    static {
        COLOR_BG = new Color(0.05490196f, 0.07450981f, 0.11764706f, 1.0f);
        COLOR_BG_DIFF = new Color(0.039215688f, 0.047058824f, 0.06666667f, 1.0f);
    }
}
