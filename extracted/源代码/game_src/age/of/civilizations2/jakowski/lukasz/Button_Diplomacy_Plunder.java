// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Diplomacy_Plunder extends Button_Statistics
{
    private static final float FONT_SCALE = 0.7f;
    private String sPopulation;
    private int iPopulation;
    private int iPopulationWidth;
    private String sIncome;
    private int iIncome;
    private int iIncomeWidth;
    private int iIncomeWidth2;
    private String sDiploCost;
    private int iDiploCostWidth;
    private String sEfficiency;
    private int iEfficiencyWidth;
    private String sEfficiencyPerc;
    private int iEfficiencyPercWidth;
    
    protected Button_Diplomacy_Plunder(final String nDiploCost, final int nPopulation, final int nIncome, final int iPosX, final int iPosY, final int iWidth) {
        super(CFG.langManager.get("Population") + ": ", 0, iPosX, iPosY, iWidth, CFG.TEXT_HEIGHT + CFG.PADDING * 4 + CFG.TEXT_HEIGHT + CFG.PADDING);
        this.iPopulation = 0;
        this.iPopulationWidth = 0;
        this.iIncome = 0;
        this.iIncomeWidth = 0;
        this.iIncomeWidth2 = 0;
        this.iDiploCostWidth = 0;
        this.iEfficiencyWidth = 0;
        this.iEfficiencyPercWidth = 0;
        this.sDiploCost = nDiploCost;
        CFG.glyphLayout.setText(CFG.fontMain, this.sDiploCost);
        this.iDiploCostWidth = (int)(CFG.glyphLayout.width * 0.7f);
        this.iPopulation = nPopulation;
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.iPopulation);
        this.iPopulationWidth = (int)(CFG.glyphLayout.width * 0.7f);
        this.sIncome = CFG.langManager.get("ProvinceIncome") + ": ";
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.sIncome);
        this.iIncomeWidth = (int)(CFG.glyphLayout.width * 0.7f);
        this.iIncome = nIncome;
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.iIncome);
        this.iIncomeWidth2 = (int)(CFG.glyphLayout.width * 0.7f);
        this.sEfficiency = CFG.langManager.get("Efficiency") + ": ";
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.sEfficiency);
        this.iEfficiencyWidth = (int)(CFG.glyphLayout.width * 0.7f);
        this.setCurrent(0);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.25f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(Color.WHITE);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.55f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() * 3 / 5, false, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.275f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 4, this.getHeight(), false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 4 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 4, this.getHeight(), true, false);
        super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.3f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING, false, false);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING, false, true);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.45f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.7f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.getText(), this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + CFG.PADDING * 2 + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.drawTextWithShadow(oSB, "" + this.iPopulation, this.getPosX() + CFG.PADDING * 2 + (int)(this.getTextWidth() * 0.7f) + iTranslateX, this.getPosY() + CFG.PADDING * 2 + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, CFG.COLOR_TEXT_POPULATION);
        ImageManager.getImage(Images.population).draw(oSB, this.getPosX() + CFG.PADDING * 3 + (int)(this.getTextWidth() * 0.7f) + this.iPopulationWidth + iTranslateX, this.getPosY() + CFG.PADDING * 2 + (CFG.TEXT_HEIGHT - (int)(ImageManager.getImage(Images.population).getHeight() * this.getImageScale(Images.population))) / 2 - ImageManager.getImage(Images.population).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.population).getWidth() * this.getImageScale(Images.population)), (int)(ImageManager.getImage(Images.population).getHeight() * this.getImageScale(Images.population)));
        CFG.drawTextWithShadow(oSB, this.sIncome, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + CFG.PADDING * 3 + CFG.TEXT_HEIGHT + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.drawTextWithShadow(oSB, "" + this.iIncome, this.getPosX() + CFG.PADDING * 2 + this.iIncomeWidth + iTranslateX, this.getPosY() + CFG.PADDING * 3 + CFG.TEXT_HEIGHT + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, CFG.COLOR_INGAME_GOLD);
        ImageManager.getImage(Images.top_gold).draw(oSB, this.getPosX() + CFG.PADDING * 3 + this.iIncomeWidth + this.iIncomeWidth2 + iTranslateX, this.getPosY() + CFG.PADDING * 3 + CFG.TEXT_HEIGHT + (CFG.TEXT_HEIGHT - (int)(ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(Images.top_gold))) / 2 - ImageManager.getImage(Images.top_gold).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(Images.top_gold)), (int)(ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(Images.top_gold)));
        CFG.drawTextWithShadow(oSB, this.sEfficiencyPerc, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iEfficiencyPercWidth + iTranslateX, this.getPosY() + CFG.PADDING * 2 + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2);
        CFG.drawTextWithShadow(oSB, this.sEfficiency, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iEfficiencyPercWidth - this.iEfficiencyWidth + iTranslateX, this.getPosY() + CFG.PADDING * 2 + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, Color.WHITE);
        ImageManager.getImage(Images.top_movement_points).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(ImageManager.getImage(Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points)) + iTranslateX, this.getPosY() + CFG.PADDING * 2 + CFG.TEXT_HEIGHT + CFG.PADDING + (CFG.TEXT_HEIGHT - (int)(ImageManager.getImage(Images.top_movement_points).getHeight() * this.getImageScale(Images.top_movement_points))) / 2 - ImageManager.getImage(Images.top_movement_points).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points)), (int)(ImageManager.getImage(Images.top_movement_points).getHeight() * this.getImageScale(Images.top_movement_points)));
        CFG.drawTextWithShadow(oSB, this.sDiploCost, this.getPosX() + this.getWidth() - CFG.PADDING * 3 - this.iDiploCostWidth - (int)(ImageManager.getImage(Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points)) + iTranslateX, this.getPosY() + CFG.PADDING * 2 + CFG.TEXT_HEIGHT + CFG.PADDING + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).COST_OF_PLUNDER) ? CFG.COLOR_INGAME_MOVEMENT : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(Color.WHITE);
    }
    
    private final float getImageScale(final int nImageID) {
        return (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight() < 1.0f) ? (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight()) : 1.0f;
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_NS);
    }
    
    @Override
    protected void buildElementHover() {
    }
    
    @Override
    protected int getSFX() {
        return SoundsManager.SOUND_CLICK2;
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.sEfficiencyPerc = "" + nCurrent + "%";
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.sEfficiencyPerc);
        this.iEfficiencyPercWidth = (int)(CFG.glyphLayout.width * 0.7f);
    }
}
