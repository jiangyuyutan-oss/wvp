// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Text_Scrollable extends Text
{
    private Color textColor;
    private int iScrollPosX;
    private boolean scrollRight;
    private long lTime;
    private float fTextScale;
    private boolean center;
    private DrawText drawText;
    
    protected Text_Scrollable(final String sText, final int iPosX, final int iPosY, final int iWidth, final Color textColor) {
        this.iScrollPosX = 0;
        this.scrollRight = true;
        this.fTextScale = 1.0f;
        this.center = false;
        this.init(sText, iPosX, iPosY, iWidth, 0, textColor, 1.0f, 0);
    }
    
    protected Text_Scrollable(final String sText, final int iPosX, final int iPosY, final int iWidth, final Color textColor, final float nTextScale) {
        this.iScrollPosX = 0;
        this.scrollRight = true;
        this.fTextScale = 1.0f;
        this.center = false;
        this.init(sText, iPosX, iPosY, iWidth, 0, textColor, nTextScale, 0);
    }
    
    protected Text_Scrollable(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final Color textColor, final float nTextScale) {
        this.iScrollPosX = 0;
        this.scrollRight = true;
        this.fTextScale = 1.0f;
        this.center = false;
        this.init(sText, iPosX, iPosY, iWidth, iHeight, textColor, nTextScale, 0);
    }
    
    protected Text_Scrollable(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final Color textColor, final float nTextScale, final int iTextPos) {
        this.iScrollPosX = 0;
        this.scrollRight = true;
        this.fTextScale = 1.0f;
        this.center = false;
        this.init(sText, iPosX, iPosY, iWidth, iHeight, textColor, nTextScale, iTextPos);
    }
    
    private final void init(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final Color textColor, final float nTextScale, final int iTextPos) {
        this.typeOfElement = TypeOfElement.TEXT;
        this.iScrollPosX = iTextPos;
        this.fTextScale = nTextScale;
        this.center = (iTextPos < 0);
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        if (iHeight > 0) {
            this.setHeight(iHeight);
        }
        this.setText(sText);
        this.textColor = textColor;
        this.updateTextPosition();
        if (this.fTextScale != 1.0f) {
            this.drawText = new DrawText() {
                @Override
                public void draw_Element(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                    CFG.fontMain.getData().setScale(Text_Scrollable.this.fTextScale);
                    CFG.drawTextWithShadow(oSB, Text_Scrollable.this.getText(), Text_Scrollable.this.getPosX() + ((isActive && !Text_Scrollable.this.center) ? Text_Scrollable.this.iScrollPosX : Text_Scrollable.this.textPosition.getTextPosition()) + iTranslateX, Text_Scrollable.this.getPosY() + Text_Scrollable.this.getHeight() / 2 - Text_Scrollable.this.iTextHeight / 2 + iTranslateY, Text_Scrollable.this.getColor(isActive));
                    CFG.fontMain.getData().setScale(1.0f);
                }
            };
        }
        else {
            this.drawText = new DrawText() {
                @Override
                public void draw_Element(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                    CFG.drawTextWithShadow(oSB, Text_Scrollable.this.getText(), Text_Scrollable.this.getPosX() + ((isActive && !Text_Scrollable.this.center) ? Text_Scrollable.this.iScrollPosX : Text_Scrollable.this.textPosition.getTextPosition()) + iTranslateX, Text_Scrollable.this.getPosY() + Text_Scrollable.this.getHeight() / 2 - Text_Scrollable.this.iTextHeight / 2 + iTranslateY, Text_Scrollable.this.getColor(isActive));
                }
            };
        }
    }
    
    protected void draw_StartClip(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)this.getWidth(), (float)(-this.getHeight() - CFG.PADDING * 2));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
    }
    
    protected void draw_Element(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        this.drawText.draw_Element(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
    }
    
    protected void draw_EndClip(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex) {}
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        this.draw_StartClip(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        this.draw_Element(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        this.draw_EndClip(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_HOVERED : (this.getClickable() ? this.textColor : new Color(0.78f, 0.78f, 0.78f, 0.7f)));
    }
    
    @Override
    public void setText(final String sText) {
        this.sText = sText;
        try {
            CFG.fontMain.getData().setScale(this.fTextScale);
            CFG.glyphLayout.setText(CFG.fontMain, sText);
            this.iTextWidth = (int)CFG.glyphLayout.width;
            this.iTextHeight = (int)CFG.glyphLayout.height;
            CFG.fontMain.getData().setScale(1.0f);
            this.updateTextPosition();
            if (this.getHeight() < this.iTextHeight) {
                this.setHeight(this.iTextHeight);
            }
        }
        catch (NullPointerException ex) {}
    }
    
    @Override
    protected final void updateTextPosition() {
        if (this.getTextWidth() > this.getWidth() + CFG.PADDING) {
            this.textPosition = new TextPosition() {
                @Override
                public int getTextPosition() {
                    if (Text_Scrollable.this.lTime + 35L <= System.currentTimeMillis()) {
                        if (Text_Scrollable.this.scrollRight) {
                            --Text_Scrollable.this.iScrollPosX;
                            if (Text_Scrollable.this.getWidth() - Text_Scrollable.this.iScrollPosX >= Text_Scrollable.this.getTextWidth() + CFG.PADDING) {
                                Text_Scrollable.this.scrollRight = !Text_Scrollable.this.scrollRight;
                            }
                        }
                        else {
                            ++Text_Scrollable.this.iScrollPosX;
                            if (Text_Scrollable.this.iScrollPosX == CFG.PADDING) {
                                Text_Scrollable.this.scrollRight = !Text_Scrollable.this.scrollRight;
                            }
                        }
                        Text_Scrollable.this.lTime = System.currentTimeMillis();
                        CFG.setRender_3(true);
                    }
                    return Text_Scrollable.this.iScrollPosX;
                }
            };
        }
        else if (this.center) {
            this.textPosition = new TextPosition() {
                @Override
                public int getTextPosition() {
                    return Text_Scrollable.this.getWidth() / 2 - Text_Scrollable.this.getTextWidth() / 2;
                }
            };
        }
        else {
            this.textPosition = new TextPosition() {
                @Override
                public int getTextPosition() {
                    return 0;
                }
            };
        }
        this.iScrollPosX = 0;
        this.scrollRight = true;
    }
    
    @Override
    protected int getCurrent() {
        return this.iScrollPosX;
    }
    
    private interface DrawText
    {
        void draw_Element(final SpriteBatch p0, final int p1, final int p2, final boolean p3, final boolean p4);
    }
}
