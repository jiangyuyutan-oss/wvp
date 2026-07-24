// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class TextSlider extends MenuElement
{
    private List<TextSlider_Line> lLine;
    private int iSliderPosY;
    private int iHeightOfSlider;
    private boolean moveable;
    private int extraPosY;
    private float FONT_SCALE;
    private int iMaxHeight;
    private boolean scrollModeY;
    private int iScrollPosY;
    private int iScrollPosY2;
    private float fScrollNewMenuPosY;
    
    protected TextSlider(final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        this.lLine = new ArrayList<TextSlider_Line>();
        this.moveable = false;
        this.extraPosY = CFG.PADDING + CFG.PADDING / 2;
        this.FONT_SCALE = 1.0f;
        this.iMaxHeight = 0;
        this.scrollModeY = false;
        this.iScrollPosY = -1;
        this.iScrollPosY2 = -1;
        this.fScrollNewMenuPosY = 0.0f;
        this.init(nPosX, nPosY, nWidth, nHeight, nHeight, 1.0f);
    }
    
    protected TextSlider(final int nPosX, final int nPosY, final int nWidth, final int nHeight, final float nFONT_SCALE) {
        this.lLine = new ArrayList<TextSlider_Line>();
        this.moveable = false;
        this.extraPosY = CFG.PADDING + CFG.PADDING / 2;
        this.FONT_SCALE = 1.0f;
        this.iMaxHeight = 0;
        this.scrollModeY = false;
        this.iScrollPosY = -1;
        this.iScrollPosY2 = -1;
        this.fScrollNewMenuPosY = 0.0f;
        this.init(nPosX, nPosY, nWidth, nHeight, nHeight, nFONT_SCALE);
    }
    
    protected TextSlider(final int nPosX, final int nPosY, final int nWidth, final int nMinHeight, final int nMaxHeight, final float nFONT_SCALE) {
        this.lLine = new ArrayList<TextSlider_Line>();
        this.moveable = false;
        this.extraPosY = CFG.PADDING + CFG.PADDING / 2;
        this.FONT_SCALE = 1.0f;
        this.iMaxHeight = 0;
        this.scrollModeY = false;
        this.iScrollPosY = -1;
        this.iScrollPosY2 = -1;
        this.fScrollNewMenuPosY = 0.0f;
        this.init(nPosX, nPosY, nWidth, nMinHeight, nMaxHeight, nFONT_SCALE);
    }
    
    private final void init(final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int nMaxHeight, final float nFONT_SCALE) {
        this.typeOfElement = TypeOfElement.TEXT_SLIDER;
        this.FONT_SCALE = nFONT_SCALE;
        this.iMaxHeight = nMaxHeight;
        this.setPosX(nPosX);
        this.setPosY(nPosY);
        this.setWidth(nWidth);
        this.setHeight(nHeight);
        this.updateMoveable();
        this.updateSlider(this.iSliderPosY);
    }
    
    @Override
    protected final void addText(final String sText, final int extraHeight) {
        this.lLine.add(new TextSlider_Line(sText, this.getWidth() - CFG.PADDING * 2, extraHeight, TextSlider_Line.Align.LEFT, this.FONT_SCALE));
        this.updateMoveable();
    }
    
    protected void drawBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        ImageManager.getImage(Images.main_menu_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.main_menu_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.main_menu_edge).getWidth(), this.getHeight() - ImageManager.getImage(Images.main_menu_edge).getHeight());
        ImageManager.getImage(Images.main_menu_edge).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.main_menu_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.main_menu_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.main_menu_edge).getWidth(), this.getHeight() - ImageManager.getImage(Images.main_menu_edge).getHeight(), true);
        ImageManager.getImage(Images.main_menu_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.main_menu_edge).getHeight() * 2 + iTranslateY, this.getWidth() - ImageManager.getImage(Images.main_menu_edge).getWidth(), ImageManager.getImage(Images.main_menu_edge).getHeight(), false, true);
        ImageManager.getImage(Images.main_menu_edge).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.main_menu_edge).getWidth() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.main_menu_edge).getHeight() + iTranslateY, true, true);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        this.drawBG(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - CFG.PADDING - iTranslateY), (float)this.getWidth(), (float)(-this.getHeight() + CFG.PADDING));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        oSB.setColor(new Color(0.8627451f, 0.9019608f, 0.8627451f, 1.0f));
        CFG.fontMain.getData().setScale(this.FONT_SCALE);
        int i = 0;
        int tY = 0;
        for (int iSize = this.lLine.size(); i < iSize; ++i) {
            this.lLine.get(i).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + this.extraPosY + tY + this.iSliderPosY + iTranslateY, this.getWidth(), this.getColor(isActive));
            tY += this.lLine.get(i).getHeight();
        }
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(Color.WHITE);
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex) {}
        if (this.scrollModeY) {
            if (Math.abs(this.fScrollNewMenuPosY) > 1.0f) {
                this.updateSlider(this.iSliderPosY + (int)this.fScrollNewMenuPosY);
                this.fScrollNewMenuPosY *= 0.97f;
            }
            else {
                this.scrollModeY = false;
            }
            CFG.setRender_3(true);
        }
        this.drawScrollPos(oSB, iTranslateX, iTranslateY, isActive);
    }
    
    protected final void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        try {
            if (this.moveable && sliderMenuIsActive) {
                oSB.setColor(new Color(0.22f, 0.22f, 0.3f, 1.0f));
                ImageManager.getImage(Images.scroll_posiotion).draw2(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 + 1 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.scroll_posiotion).getHeight() + iTranslateY, ImageManager.getImage(Images.scroll_posiotion).getWidth(), this.getHeight() - ImageManager.getImage(Images.scroll_posiotion).getHeight());
                ImageManager.getImage(Images.scroll_posiotion).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 + 1 + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.scroll_posiotion).getHeight() + iTranslateY, false, true);
                if (CFG.menuManager.getSliderMenuMode()) {
                    oSB.setColor(new Color(0.0f, 0.0f, 0.08f, 1.0f));
                }
                else {
                    oSB.setColor(new Color(0.098f, 0.098f, 0.16f, 1.0f));
                }
                ImageManager.getImage(Images.scroll_posiotion_active).draw2(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 + iTranslateX + 1, this.getPosY() - this.iSliderPosY - ImageManager.getImage(Images.scroll_posiotion_active).getHeight() + iTranslateY, CFG.PADDING * 2 - 2, this.getHeight() * 100 / this.iHeightOfSlider * this.getHeight() / 100 - ImageManager.getImage(Images.scroll_posiotion_active).getHeight());
                ImageManager.getImage(Images.scroll_posiotion_active).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 + iTranslateX + 1, this.getPosY() - this.iSliderPosY - ImageManager.getImage(Images.scroll_posiotion_active).getHeight() + this.getHeight() * 100 / this.iHeightOfSlider * this.getHeight() / 100 + iTranslateY, false, true);
                oSB.setColor(Color.WHITE);
            }
        }
        catch (ArithmeticException ex) {
            oSB.setColor(Color.WHITE);
        }
    }
    
    @Override
    protected void updateSlider(final int nSliderPosY) {
        Gdx.app.log("AoC", "--------------------");
        Gdx.app.log("AoC", "nSliderPosY: " + nSliderPosY);
        Gdx.app.log("AoC", "getHeight(): " + this.getHeight());
        Gdx.app.log("AoC", "iHeightOfSlider: " + this.iHeightOfSlider);
        if (nSliderPosY > 0) {
            this.iSliderPosY = 0;
            CFG.menuManager.setUpdateSliderMenuPosY(true);
            this.scrollModeY = false;
        }
        else if (nSliderPosY < this.getHeight() - this.iHeightOfSlider) {
            this.iSliderPosY = this.getHeight() - this.iHeightOfSlider;
            CFG.menuManager.setUpdateSliderMenuPosY(true);
            this.scrollModeY = false;
        }
        else {
            this.iSliderPosY = nSliderPosY;
        }
    }
    
    protected final void updateMoveable() {
        this.iHeightOfSlider = this.extraPosY + CFG.PADDING * 3;
        for (int i = 0, iSize = this.lLine.size(); i < iSize; ++i) {
            this.iHeightOfSlider += this.lLine.get(i).getHeight();
        }
        this.moveable = (this.getHeight() < this.iHeightOfSlider);
        this.scrollModeY = false;
        this.iSliderPosY = 0;
    }
    
    @Override
    protected final void scrollTheMenu() {
        if (this.moveable && this.iScrollPosY > 0 && this.iScrollPosY2 > 0 && Math.abs(this.iScrollPosY - this.iScrollPosY2) > 3.0f * CFG.DENSITY) {
            this.fScrollNewMenuPosY = (this.iScrollPosY - this.iScrollPosY2) * 1.25f;
            this.scrollModeY = true;
        }
    }
    
    @Override
    protected boolean getMoveable() {
        return this.moveable;
    }
    
    @Override
    protected int getCurrent() {
        return this.iSliderPosY;
    }
    
    @Override
    protected final void setScrollPosY(final int iScrollPosY) {
        this.iScrollPosY2 = this.iScrollPosY;
        this.iScrollPosY = iScrollPosY;
    }
    
    @Override
    protected int getHeight() {
        return (this.iHeightOfSlider > super.getHeight()) ? ((this.iHeightOfSlider > this.iMaxHeight) ? this.iMaxHeight : this.iHeightOfSlider) : super.getHeight();
    }
    
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT : Color.WHITE;
    }
}
