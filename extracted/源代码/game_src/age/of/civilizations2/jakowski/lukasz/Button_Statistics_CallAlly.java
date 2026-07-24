// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Statistics_CallAlly extends Button_Statistics
{
    protected static final float FONT_SCALE = 0.6f;
    protected int iCivID;
    private String sCallAll;
    private int iCallAllyWidth;
    
    protected Button_Statistics_CallAlly(final int nCivID, final int iPosX, final int iPosY, final int iWidth, final boolean isDeclareWar) {
        super("" + ((nCivID < 0) ? CFG.langManager.get("Undiscovered") : CFG.game.getCiv(nCivID).getCivName()), 0, iPosX, iPosY, iWidth, Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 2, (int)(CFG.BUTTON_HEIGHT * 0.5f)));
        this.iCivID = nCivID;
        this.callAlly(isDeclareWar);
    }
    
    protected Button_Statistics_CallAlly(final int nCivID, final int iPosX, final int iPosY, final int iWidth, final boolean checkbox, final boolean isDeclareWar) {
        super("" + ((nCivID < 0) ? CFG.langManager.get("Undiscovered") : CFG.game.getCiv(nCivID).getCivName()), 0, iPosX, iPosY, iWidth, Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 2, (int)(CFG.BUTTON_HEIGHT * 0.5f)), checkbox);
        this.iCivID = nCivID;
        this.callAlly(isDeclareWar);
    }
    
    private final void callAlly(final boolean isDeclareWar) {
        if (isDeclareWar) {
            this.sCallAll = "";
            this.iCallAllyWidth = 0;
        }
        else {
            if (this.iCivID == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                this.sCallAll = CFG.langManager.get("JoinAWar");
            }
            else {
                this.sCallAll = CFG.langManager.get("CallAlly");
            }
            CFG.glyphLayout.setText(CFG.fontMain, this.sCallAll);
            this.iCallAllyWidth = (int)(CFG.glyphLayout.width * 0.6f);
        }
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (this.row) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.15f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.35f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 6, this.getHeight());
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 6 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 6, this.getHeight(), true, false);
        }
        else {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.05f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.3f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 6, this.getHeight());
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 6 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 6, this.getHeight(), true, false);
        }
        if (isActive || this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, isActive ? 0.345f : 0.265f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - 2);
        }
        if (this.row) {
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.625f));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth());
        }
        else {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.375f));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth());
        }
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.6f);
        if (this.getClickable() && this.iCallAllyWidth > 0) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.175f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 4 - this.iCallAllyWidth + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.iCallAllyWidth + CFG.PADDING * 4, this.getHeight());
            oSB.setColor(Color.WHITE);
            CFG.drawTextWithShadow(oSB, this.sCallAll, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iCallAllyWidth + iTranslateX, this.getPosY() + (int)((this.getHeight() - CFG.TEXT_HEIGHT * 0.6f) / 2.0f) + iTranslateY, CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE);
        }
        try {
            oSB.setColor(new Color(CFG.game.getCiv(this.iCivID).getR() / 255.0f, CFG.game.getCiv(this.iCivID).getG() / 255.0f, CFG.game.getCiv(this.iCivID).getB() / 255.0f, 1.0f));
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getB(), 1.0f));
        }
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + (this.getHeight() - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect))) / 2 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 2, (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect)));
        oSB.setColor(Color.WHITE);
        try {
            CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, this.getPosX() + CFG.PADDING * 2 + 2 + iTranslateX, this.getPosY() + (this.getHeight() - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect))) / 2 - CFG.game.getCiv(this.iCivID).getFlag().getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect)));
        }
        catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + CFG.PADDING * 2 + 2 + iTranslateX, this.getPosY() + (this.getHeight() - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect))) / 2 - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect)));
        }
        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + CFG.PADDING * 2 + 2 + iTranslateX, this.getPosY() + (this.getHeight() - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect))) / 2 - ImageManager.getImage(Images.flag_rect).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale(Images.flag_rect)));
        CFG.drawTextWithShadow(oSB, this.getText(), this.getPosX() + CFG.PADDING * 3 + 2 + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale(Images.flag_rect)) + iTranslateX, this.getPosY() + (int)((this.getHeight() - CFG.TEXT_HEIGHT * 0.6f) / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.475f));
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + this.getWidth() - 1 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight());
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected Checkbox buildCheckbox() {
        if (this.checkbox) {
            return new Checkbox() {
                @Override
                public void drawCheckBox(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean scrollableY) {
                    if (Button_Statistics_CallAlly.this.getCheckboxState()) {
                        oSB.setColor(new Color(0.55f, 0.8f, 0.0f, 0.2f));
                    }
                    else {
                        oSB.setColor(new Color(0.8f, 0.137f, 0.0f, 0.15f));
                    }
                    ImageManager.getImage(Images.line_32_off1).draw(oSB, Button_Statistics_CallAlly.this.getPosX() + iTranslateX, Button_Statistics_CallAlly.this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + 1 + iTranslateY, Button_Statistics_CallAlly.this.getWidth(), Button_Statistics_CallAlly.this.getHeight() - 2, true, false);
                    oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.3f));
                    ImageManager.getImage(Images.gradient).draw(oSB, Button_Statistics_CallAlly.this.getPosX() + iTranslateX, Button_Statistics_CallAlly.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + 1 + iTranslateY, Button_Statistics_CallAlly.this.getWidth(), Button_Statistics_CallAlly.this.getHeight() / 4, false, false);
                    ImageManager.getImage(Images.gradient).draw(oSB, Button_Statistics_CallAlly.this.getPosX() + iTranslateX, Button_Statistics_CallAlly.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + Button_Statistics_CallAlly.this.getHeight() - 1 + iTranslateY - Button_Statistics_CallAlly.this.getHeight() / 4, Button_Statistics_CallAlly.this.getWidth(), Button_Statistics_CallAlly.this.getHeight() / 4, false, true);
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
    
    protected final float getImageScale(final int nImageID) {
        return (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight() < 1.0f) ? (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight()) : 1.0f;
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : CFG.COLOR_TEXT_OPTIONS_NS_HOVER);
    }
    
    @Override
    protected int getCurrent() {
        return this.iCivID;
    }
    
    @Override
    protected void buildElementHover() {
        if (this.getClickable()) {
            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
            if (this.sCallAll.length() == 0) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("DeclareWarOn") + ":", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent(), CFG.PADDING, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName()));
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_war, CFG.PADDING, 0));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }
            else if (this.iCivID == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("JoinAWar"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }
            else {
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("CallAlly") + ":", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent(), CFG.PADDING, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName()));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }
            this.menuElementHover = new MenuElement_Hover_v2(nElements);
        }
        else {
            this.menuElementHover = null;
        }
    }
}
