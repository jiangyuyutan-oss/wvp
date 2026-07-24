// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

public class Button_Casualties extends Button
{
    private boolean row;
    private String sPopulation;
    private int iPopulationWidth;
    private Color oColorCasualtiesTotal;
    
    protected Button_Casualties(final int WAR_ID, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        this.row = true;
        this.iPopulationWidth = 0;
        super.init(CFG.langManager.get("Casualties") + ": ", 0, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
        final int tempCas = CFG.game.getWar(WAR_ID).getCasualties_Aggressors() + CFG.game.getWar(WAR_ID).getCasualties_Defenders();
        this.oColorCasualtiesTotal = ((tempCas == 0) ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL2 : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
        this.sPopulation = "" + CFG.getNumber_SHORT(tempCas);
        CFG.glyphLayout.setText(CFG.fontMain, this.sPopulation);
        this.iPopulationWidth = (int)CFG.glyphLayout.width;
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive || this.getIsHovered()) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.65f));
        }
        else {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.9f));
        }
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight(), false, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.35f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() * 4 / 5, this.getHeight(), false, false);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.difficulty_hell).draw(oSB, this.getPosX() + CFG.PADDING * 3 + (int)(this.getTextWidth() * 0.8f) + (int)(this.iPopulationWidth * 0.8f) + iTranslateX, this.getPosY() + 1 + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.difficulty_hell).getHeight() * this.getImageScale(ImageManager.getImage(Images.difficulty_hell).getHeight())) / 2 + iTranslateY - ImageManager.getImage(Images.difficulty_hell).getHeight(), (int)(ImageManager.getImage(Images.difficulty_hell).getWidth() * this.getImageScale(ImageManager.getImage(Images.difficulty_hell).getHeight())), (int)(ImageManager.getImage(Images.difficulty_hell).getHeight() * this.getImageScale(ImageManager.getImage(Images.difficulty_hell).getHeight())));
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.drawTextWithShadow(oSB, this.sPopulation, this.getPosX() + CFG.PADDING * 2 + (int)(this.getTextWidth() * 0.8f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f / 2.0f) + iTranslateY, this.oColorCasualtiesTotal);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected void buildElementHover() {
        try {
            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
            int tempCas = CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getCasualties_Aggressors() + CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getCasualties_Defenders();
            this.oColorCasualtiesTotal = ((tempCas == 0) ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL2 : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Casualties") + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempCas), this.oColorCasualtiesTotal));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.difficulty_hell, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            if (tempCas > 0) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                boolean added = false;
                for (int i = 0; i < CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getAggressorsSize(); ++i) {
                    tempCas = CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getAggressorID(i).getCasualties() + CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getAggressorID(i).getCivilianDeaths();
                    if (tempCas > 0) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getAggressorID(i).getCivID()));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Casualties") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempCas), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.difficulty_hell, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        added = true;
                    }
                }
                boolean added2 = false;
                for (int j = 0; j < CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getDefendersSize(); ++j) {
                    tempCas = CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getDefenderID(j).getCasualties() + CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getDefenderID(j).getCivilianDeaths();
                    if (tempCas > 0) {
                        if (added && !added2) {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            added2 = true;
                        }
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getDefenderID(j).getCivID()));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Casualties") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempCas), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.difficulty_hell, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    }
                }
            }
            this.menuElementHover = new MenuElement_Hover_v2(nElements);
        }
        catch (IndexOutOfBoundsException e) {
            this.menuElementHover = null;
        }
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? new Color(0.56f, 0.56f, 0.56f, 1.0f) : (this.getClickable() ? (this.getIsHovered() ? new Color(0.68f, 0.68f, 0.68f, 1.0f) : new Color(0.82f, 0.82f, 0.82f, 1.0f)) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    private final float getImageScale(final int nImageID) {
        return ((CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 0.8f / ImageManager.getImage(nImageID).getHeight() < 1.0f) ? ((CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 0.8f / ImageManager.getImage(nImageID).getHeight()) : 1.0f;
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.row = (nCurrent == 0);
    }
    
    @Override
    protected int getWidth() {
        return Math.max(super.getWidth(), CFG.PADDING * 4 + (int)(this.getTextWidth() * 0.8f + this.iPopulationWidth * 0.8f + (int)(ImageManager.getImage(Images.difficulty_hell).getWidth() * this.getImageScale(ImageManager.getImage(Images.difficulty_hell).getHeight()))) + CFG.PADDING * 2);
    }
}
