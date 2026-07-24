// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_PeaceTreaty_Demands_ReleaseVassal extends Button
{
    protected static final float TEXT_SCALE = 0.7f;
    protected int iCivID;
    protected int iReleaseCivID;
    protected int toReleaseByCivID;
    protected boolean row;
    protected String sValue;
    protected int iValueWidth;
    protected static int MAX_WDITH_LEFT;
    
    protected Button_PeaceTreaty_Demands_ReleaseVassal(final int nCivID, final int iReleaseCivID, final int toReleaseByCivID, final int costRelease, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        this.iCivID = 0;
        this.iReleaseCivID = 0;
        this.toReleaseByCivID = 0;
        this.row = false;
        this.iValueWidth = 0;
        super.init(CFG.game.getCiv(iReleaseCivID).getCivName(), 0, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false);
        this.iCivID = nCivID;
        this.iReleaseCivID = iReleaseCivID;
        this.toReleaseByCivID = toReleaseByCivID;
        this.sValue = "" + costRelease;
        CFG.glyphLayout.setText(CFG.fontMain, this.sValue);
        this.iValueWidth = (int)(CFG.glyphLayout.width * 0.7f);
        Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT = Math.max((int)(ImageManager.getImage(Images.city).getWidth() * this.getImageScale(ImageManager.getImage(Images.city).getHeight())), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect))) + CFG.PADDING * 4;
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.275f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT, this.getHeight());
        oSB.setColor(new Color(CFG.game.getCiv(this.iReleaseCivID).getR() / 255.0f, CFG.game.getCiv(this.iReleaseCivID).getG() / 255.0f, CFG.game.getCiv(this.iReleaseCivID).getB() / 255.0f, 0.125f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT * 3 / 4, this.getHeight());
        if (this.row) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.4f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight());
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight(), true, false);
            oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.35f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4);
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - this.getHeight() / 4 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4, false, true);
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
            if (isActive || this.getIsHovered()) {
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.35f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - 2, true, false);
            }
        }
        else {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.6f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight());
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight(), true, false);
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.45f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4);
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - this.getHeight() / 4 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4, false, true);
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.85f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
            if (isActive || this.getIsHovered()) {
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.45f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - 2, true, false);
            }
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final float getImageScale(final int nHeight) {
        return CFG.TEXT_HEIGHT * 0.8f / nHeight;
    }
    
    protected final float getImageScale2(final int nImageID) {
        return (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight() < 1.0f) ? (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight()) : 1.0f;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.375f));
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() - 1 + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight() - CFG.PADDING * 2);
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + 1 + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight() - CFG.PADDING * 2);
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + this.getWidth() - 1 - 1 + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight() - CFG.PADDING * 2);
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + this.getWidth() - 1 + 1 + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight() - CFG.PADDING * 2);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DIPLOMACY.r, CFG.COLOR_GRADIENT_DIPLOMACY.g, CFG.COLOR_GRADIENT_DIPLOMACY.b, 0.875f));
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight());
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + this.getWidth() - 1 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight());
        oSB.setColor(Color.WHITE);
        try {
            if (this.iCivID > 0) {
                CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, this.getPosX() + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT / 2 - (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect)) / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)) / 2 - CFG.game.getCiv(this.iCivID).getFlag().getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)));
                ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT / 2 - (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect)) / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)) / 2 - ImageManager.getImage(Images.flag_rect).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)));
            }
            else {
                ImageManager.getImage(Images.diplo_vassal).draw(oSB, this.getPosX() + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT / 2 - (int)(ImageManager.getImage(Images.diplo_vassal).getWidth() * this.getImageScale(ImageManager.getImage(Images.diplo_vassal).getHeight())) / 2 + iTranslateX, this.getPosY() + 1 + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.diplo_vassal).getHeight() * this.getImageScale(ImageManager.getImage(Images.diplo_vassal).getHeight())) / 2 - ImageManager.getImage(Images.diplo_vassal).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.diplo_vassal).getWidth() * this.getImageScale(ImageManager.getImage(Images.diplo_vassal).getHeight())), (int)(ImageManager.getImage(Images.diplo_vassal).getHeight() * this.getImageScale(ImageManager.getImage(Images.diplo_vassal).getHeight())));
            }
        }
        catch (IndexOutOfBoundsException ex) {}
        catch (NullPointerException ex2) {}
        ImageManager.getImage(Images.victoryPoints).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(ImageManager.getImage(Images.victoryPoints).getWidth() * this.getImageScale(ImageManager.getImage(Images.victoryPoints).getHeight())) + iTranslateX, this.getPosY() + 1 + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.victoryPoints).getHeight() * this.getImageScale(ImageManager.getImage(Images.victoryPoints).getHeight())) / 2 + iTranslateY - ImageManager.getImage(Images.victoryPoints).getHeight(), (int)(ImageManager.getImage(Images.victoryPoints).getWidth() * this.getImageScale(ImageManager.getImage(Images.victoryPoints).getHeight())), (int)(ImageManager.getImage(Images.victoryPoints).getHeight() * this.getImageScale(ImageManager.getImage(Images.victoryPoints).getHeight())));
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)(this.getWidth() - CFG.PADDING * 3 - this.iValueWidth - (int)(ImageManager.getImage(Images.victoryPoints).getWidth() * this.getImageScale(ImageManager.getImage(Images.victoryPoints).getHeight()))), (float)(-this.getHeight()));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        CFG.game.getCiv(this.iReleaseCivID).getFlag().draw(oSB, this.getPosX() + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)) / 2 - CFG.game.getCiv(this.iReleaseCivID).getFlag().getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)));
        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)) / 2 - ImageManager.getImage(Images.flag_rect).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale2(Images.flag_rect)));
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawText(oSB, this.getText(), this.getPosX() + Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT + CFG.PADDING * 3 + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale2(Images.flag_rect)) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex3) {}
        CFG.drawText(oSB, this.sValue, this.getPosX() + this.getWidth() - CFG.PADDING * 3 - this.iValueWidth - (int)(ImageManager.getImage(Images.victoryPoints).getWidth() * this.getImageScale(ImageManager.getImage(Images.victoryPoints).getHeight())) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, CFG.COLOR_TEXT_NUM_OF_PROVINCES);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.row = (nCurrent == 1);
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        if (this.iCivID > 0) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iCivID));
        }
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ReleaseAVassal") + ":"));
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iReleaseCivID, CFG.PADDING, CFG.PADDING));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_vassal, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.size(); ++i) {
            if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).iCivID == this.toReleaseByCivID) {
                for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.size(); ++j) {
                    if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.get(j).iCivID == this.iReleaseCivID) {
                        for (int k = 0; k < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.get(j).lProvinces.size() && k < 8; ++k) {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iReleaseCivID));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.get(j).lProvinces.get(k)).getName(), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(" " + CFG.game.getProvinceValue(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Defenders.get(i).lReleasableCivs.get(j).lProvinces.get(k)), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                    }
                }
            }
        }
        for (int i = 0; i < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.size(); ++i) {
            if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).iCivID == this.toReleaseByCivID) {
                for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.size(); ++j) {
                    if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.get(j).iCivID == this.iReleaseCivID) {
                        for (int k = 0; k < CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.get(j).lProvinces.size() && k < 8; ++k) {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iReleaseCivID));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.get(j).lProvinces.get(k)).getName(), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(" " + CFG.game.getProvinceValue(CFG.peaceTreatyData.peaceTreatyGameData.lCivsDemands_Aggressors.get(i).lReleasableCivs.get(j).lProvinces.get(k)), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                    }
                }
            }
        }
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
    
    @Override
    protected void actionElement(final int iID) {
        this.iCivID = CFG.peaceTreatyData.takeReleaseVassal(this.toReleaseByCivID, this.iReleaseCivID, CFG.peaceTreatyData.iBrushCivID, this.iCivID);
        if (CFG.menuManager.getInGame_PeaceTreaty()) {
            CFG.menuManager.rebuildInGame_PeaceTreaty_Scores();
        }
        if (this.iCivID > 0) {
            CFG.toast.setInView(CFG.langManager.get("ReleaseAVassal") + ": " + CFG.game.getCiv(this.iReleaseCivID).getCivName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.toast.setTimeInView(1500);
        }
    }
    
    @Override
    protected void setMin(final int iMin) {
        this.iCivID = iMin;
    }
    
    static {
        Button_PeaceTreaty_Demands_ReleaseVassal.MAX_WDITH_LEFT = 0;
    }
}
