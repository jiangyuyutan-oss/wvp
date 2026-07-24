// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button extends MenuElement
{
    protected TypeOfButton typeOfButton;
    private Checkbox oCheckbox;
    protected String sText;
    protected int iTextWidth;
    protected int iTextHeight;
    protected int iTextPositionX;
    protected TextPosition textPosition;
    protected boolean checkbox;
    private boolean checkboxState;
    
    Button() {
        this.sText = null;
        this.iTextWidth = -1;
        this.checkbox = false;
        this.checkboxState = false;
    }
    
    protected final void init(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable, final boolean isVisible, final boolean checkbox, final boolean checkboxState) {
        this.init(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, isVisible, checkbox, checkboxState, null);
    }
    
    protected final void init(final String sText, final int nTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable, final boolean isVisible, final boolean checkbox, final boolean checkboxState, final TypeOfButton typeOfButton) {
        this.typeOfElement = TypeOfElement.BUTTON;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
        this.setText(sText);
        this.iTextPositionX = nTextPositionX;
        if (nTextPositionX < 0) {
            this.textPosition = new TextPosition() {
                @Override
                public int getTextPosition() {
                    return Button.this.getWidth() / 2 - Button.this.getTextWidth() / 2;
                }
            };
        }
        else {
            this.textPosition = new TextPosition() {
                @Override
                public int getTextPosition() {
                    return Button.this.iTextPositionX;
                }
            };
        }
        this.checkbox = checkbox;
        this.checkboxState = checkboxState;
        this.oCheckbox = this.buildCheckbox();
        this.setClickable(isClickable);
        this.setVisible(isVisible);
        this.typeOfButton = typeOfButton;
    }
    
    @Override
    protected final void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (this.getClickable()) {
            this.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
        }
        else {
            oSB.setColor(1.0f, 1.0f, 1.0f, 0.45f);
            this.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
            oSB.setColor(Color.WHITE);
        }
        this.oCheckbox.drawCheckBox(oSB, iTranslateX, iTranslateY, scrollableY);
        this.drawText(oSB, iTranslateX, iTranslateY, isActive);
    }
    
    protected Checkbox buildCheckbox() {
        if (this.checkbox) {
            return new Checkbox() {
                @Override
                public void drawCheckBox(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean scrollableY) {
                    if (Button.this.getCheckboxState()) {
                        oSB.setColor(new Color(0.55f, 0.8f, 0.0f, 0.25f));
                    }
                    else {
                        oSB.setColor(new Color(0.8f, 0.137f, 0.0f, 0.25f));
                    }
                    ImageManager.getImage(Images.slider_gradient).draw(oSB, Button.this.getPosX() + iTranslateX, Button.this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + 1 + iTranslateY, Button.this.getWidth() / 4, Button.this.getHeight() - 2, false, false);
                    oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.3f));
                    ImageManager.getImage(Images.gradient).draw(oSB, Button.this.getPosX() + iTranslateX, Button.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + 1 + iTranslateY, Button.this.getWidth(), Button.this.getHeight() / 4, false, false);
                    ImageManager.getImage(Images.gradient).draw(oSB, Button.this.getPosX() + iTranslateX, Button.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + Button.this.getHeight() - 1 + iTranslateY - Button.this.getHeight() / 4, Button.this.getWidth(), Button.this.getHeight() / 4, false, true);
                    oSB.setColor(Color.WHITE);
                }
            };
        }
        return new Checkbox() {
            @Override
            public void drawCheckBox(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean scrollableY) {
            }
        };
    }
    
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
    }
    
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            CFG.drawText(oSB, this.getTextToDraw(), this.getPosX() + this.textPosition.getTextPosition() + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, this.getColor(isActive));
        }
        else {
            CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.textPosition.getTextPosition() + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, this.getColor(isActive));
        }
    }
    
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : (this.getClickable() ? new Color(0.38f, 0.38f, 0.38f, 1.0f) : new Color(0.49f, 0.49f, 0.49f, 0.5f));
    }
    
    @Override
    protected String getText() {
        return this.sText;
    }
    
    @Override
    protected String getTextToDraw() {
        return this.sText;
    }
    
    public void setText(final String sText) {
        this.sText = sText;
        try {
            if (sText != null) {
                CFG.glyphLayout.setText(CFG.fontMain, this.getText());
                this.iTextWidth = (int)CFG.glyphLayout.width;
                this.iTextHeight = (int)CFG.glyphLayout.height;
            }
            else {
                final int n = 0;
                this.iTextHeight = n;
                this.iTextWidth = n;
            }
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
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
    
    protected final void setCheckbox(final boolean checkbox) {
        this.checkbox = checkbox;
    }
    
    @Override
    protected boolean getCheckboxState() {
        return this.checkboxState;
    }
    
    @Override
    protected final void setCheckboxState(final boolean checkboxState) {
        this.checkboxState = checkboxState;
    }
    
    @Override
    protected void setTypeOfButton(final TypeOfButton typeOfButton) {
        this.typeOfButton = typeOfButton;
    }
    
    @Override
    protected int getTextWidth() {
        return this.iTextWidth;
    }
    
    @Override
    protected int getTextPos() {
        return this.iTextPositionX;
    }
    
    @Override
    protected int getTextHeight() {
        return this.iTextHeight;
    }
    
    protected enum TypeOfButton
    {
        KEYBOARD, 
        KEYBOARD_NUM, 
        KEYBOARD_ACTIVE, 
        KEYBOARD_SAVE, 
        KEYBOARD_OPTIONS;
    }
    
    interface TextPosition
    {
        int getTextPosition();
    }
    
    interface Checkbox
    {
        void drawCheckBox(final SpriteBatch p0, final int p1, final int p2, final boolean p3);
    }
}
