// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Flag extends MenuElement
{
    private int iCivID;
    private DrawButton drawButton;
    
    protected Button_Flag(final int nCivID, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final ButtonFlagType buttonFlagType) {
        this.typeOfElement = TypeOfElement.BUTTON_FLAG;
        this.iCivID = nCivID;
        this.setPosX(nPosX);
        this.setPosY(nPosY);
        this.setWidth(nWidth);
        this.setHeight(nHeight);
        switch (buttonFlagType) {
            case FLAG_COLOR: {
                if (this.iCivID >= 0) {
                    this.drawButton = new DrawButton() {
                        @Override
                        public void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                            oSB.setColor(new Color(CFG.game.getCiv(Button_Flag.this.iCivID).getR() / 255.0f, CFG.game.getCiv(Button_Flag.this.iCivID).getG() / 255.0f, CFG.game.getCiv(Button_Flag.this.iCivID).getB() / 255.0f, 1.0f));
                            ImageManager.getImage(Images.pix255_255_255).draw(oSB, Button_Flag.this.getPosX() + iTranslateX, Button_Flag.this.getPosY() + iTranslateY - 1, (int)(CFG.CIV_COLOR_WIDTH * CFG.GUI_SCALE), Button_Flag.this.getHeight());
                            oSB.setColor(Color.WHITE);
                            CFG.game.getCiv(Button_Flag.this.iCivID).getFlag().draw(oSB, Button_Flag.this.getPosX() + (int)(CFG.CIV_COLOR_WIDTH * CFG.GUI_SCALE) + CFG.PADDING * 2 + iTranslateX, Button_Flag.this.getPosY() - CFG.game.getCiv(Button_Flag.this.iCivID).getFlag().getHeight() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                            ImageManager.getImage(Images.flag_rect).draw(oSB, Button_Flag.this.getPosX() + (int)(CFG.CIV_COLOR_WIDTH * CFG.GUI_SCALE) + CFG.PADDING * 2 + iTranslateX, Button_Flag.this.getPosY() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2);
                        }
                    };
                    break;
                }
                this.drawButton = new DrawButton() {
                    @Override
                    public void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                        oSB.setColor(CFG.RANDOM_CIVILIZATION_COLOR);
                        ImageManager.getImage(Images.pix255_255_255).draw(oSB, Button_Flag.this.getPosX() + iTranslateX, Button_Flag.this.getPosY() + iTranslateY - 1, (int)(CFG.CIV_COLOR_WIDTH * CFG.GUI_SCALE), Button_Flag.this.getHeight());
                        oSB.setColor(Color.WHITE);
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, Button_Flag.this.getPosX() + (int)(CFG.CIV_COLOR_WIDTH * CFG.GUI_SCALE) + CFG.PADDING * 2 + iTranslateX, Button_Flag.this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                        ImageManager.getImage(Images.flag_rect).draw(oSB, Button_Flag.this.getPosX() + (int)(CFG.CIV_COLOR_WIDTH * CFG.GUI_SCALE) + CFG.PADDING * 2 + iTranslateX, Button_Flag.this.getPosY() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2);
                    }
                };
                break;
            }
            case FLAG: {
                if (this.iCivID > 0) {
                    this.drawButton = new DrawButton() {
                        @Override
                        public void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                            CFG.game.getCiv(Button_Flag.this.iCivID).getFlag().draw(oSB, Button_Flag.this.getPosX() + Button_Flag.this.getWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, Button_Flag.this.getPosY() - CFG.game.getCiv(Button_Flag.this.iCivID).getFlag().getHeight() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                            ImageManager.getImage(Images.flag_rect).draw(oSB, Button_Flag.this.getPosX() + Button_Flag.this.getWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, Button_Flag.this.getPosY() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2);
                        }
                    };
                    break;
                }
                this.drawButton = new DrawButton() {
                    @Override
                    public void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, Button_Flag.this.getPosX() + Button_Flag.this.getWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, Button_Flag.this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                        ImageManager.getImage(Images.flag_rect).draw(oSB, Button_Flag.this.getPosX() + Button_Flag.this.getWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, Button_Flag.this.getPosY() + iTranslateY + Button_Flag.this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2);
                    }
                };
                break;
            }
        }
    }
    
    @Override
    protected final void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (isActive) {
            ImageManager.getImage(Images.btnh_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth());
        }
        else {
            ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth());
        }
        this.drawButton.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
    }
    
    public enum ButtonFlagType
    {
        FLAG_COLOR, 
        FLAG;
    }
    
    interface DrawButton
    {
        void draw(final SpriteBatch p0, final int p1, final int p2, final boolean p3, final boolean p4);
    }
}
