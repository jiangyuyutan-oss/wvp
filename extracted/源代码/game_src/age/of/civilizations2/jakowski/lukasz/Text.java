// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text extends MenuElement
{
    protected String sText;
    protected int iTextWidth;
    protected int iTextHeight;
    protected int iTextPositionX;
    protected TextPosition textPosition;
    
    protected Text() {
        this.sText = null;
        this.iTextWidth = -1;
        this.iTextHeight = -1;
    }
    
    protected Text(final String sText, final int iPosX, final int iPosY) {
        this.sText = null;
        this.iTextWidth = -1;
        this.iTextHeight = -1;
        this.typeOfElement = TypeOfElement.TEXT;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setHeight(CFG.TEXT_HEIGHT);
        this.setText(sText);
        this.textPosition = new TextPosition() {
            @Override
            public int getTextPosition() {
                return 0;
            }
        };
    }
    
    protected Text(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iHeight) {
        this.sText = null;
        this.iTextWidth = -1;
        this.iTextHeight = -1;
        this.typeOfElement = TypeOfElement.TEXT;
        this.iTextPositionX = iTextPositionX;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setHeight(iHeight);
        this.setText(sText);
        this.updateTextPosition();
    }
    
    protected Text(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        this.sText = null;
        this.iTextWidth = -1;
        this.iTextHeight = -1;
        this.typeOfElement = TypeOfElement.TEXT;
        this.iTextPositionX = iTextPositionX;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
        this.setText(sText);
        this.updateTextPosition();
    }
    
    protected void updateTextPosition() {
        if (this.iTextPositionX < 0) {
            this.textPosition = new TextPosition() {
                @Override
                public int getTextPosition() {
                    return Text.this.getWidth() / 2 - Text.this.iTextWidth / 2;
                }
            };
        }
        else {
            this.textPosition = new TextPosition() {
                @Override
                public int getTextPosition() {
                    return Text.this.iTextPositionX;
                }
            };
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + this.textPosition.getTextPosition() + iTranslateX, this.getPosY() + (this.getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, this.getColor(isActive));
    }
    
    protected Color getColor(final boolean isActive) {
        return isActive ? new Color(0.56f, 0.56f, 0.56f, 1.0f) : (this.getClickable() ? (this.getIsHovered() ? new Color(0.68f, 0.68f, 0.68f, 1.0f) : new Color(0.82f, 0.82f, 0.82f, 1.0f)) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    @Override
    protected final String getText() {
        return this.sText;
    }
    
    public void setText(final String sText) {
        this.sText = sText;
        try {
            CFG.glyphLayout.setText(CFG.fontMain, sText);
            this.iTextWidth = (int)CFG.glyphLayout.width;
            this.iTextHeight = (int)CFG.glyphLayout.height;
            if (super.getWidth() < this.iTextWidth) {
                this.setWidth(this.iTextWidth);
            }
            if (this.getHeight() < this.iTextHeight) {
                this.setHeight(this.iTextHeight);
            }
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
        catch (IllegalArgumentException ex3) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
    }
    
    @Override
    protected int getTextWidth() {
        return this.iTextWidth;
    }
    
    @Override
    protected int getTextHeight() {
        return this.iTextHeight;
    }
    
    interface TextPosition
    {
        int getTextPosition();
    }
}
