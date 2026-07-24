// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Menu_Scenario extends Button_Menu
{
    private int iScenarioID;
    private String sScenarioName;
    private String sScenarioDate;
    
    protected Button_Menu_Scenario(final int iScenarioID, final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable);
        this.init(iScenarioID);
    }
    
    protected Button_Menu_Scenario(final int iScenarioID, final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable, final boolean checkboxState) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, checkboxState);
        this.init(iScenarioID);
    }
    
    private final void init(final int iScenarioID) {
        this.iScenarioID = iScenarioID;
        this.sScenarioName = "" + CFG.game.getGameScenarios().getScenarioDay(iScenarioID) + " " + Game_Calendar.getMonthName(CFG.game.getGameScenarios().getScenarioMonth(iScenarioID)) + " " + CFG.gameAges.getYear(CFG.game.getGameScenarios().getScenarioYear(iScenarioID));
        this.sScenarioDate = CFG.game.getGameScenarios().getNumOfCivs(iScenarioID) + " " + CFG.langManager.get("Civilizations") + " - " + CFG.gameAges.getAge(CFG.game.getGameScenarios().getScenarioAge(iScenarioID)).getName();
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        ImageManager.getImage(Images.time).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.time).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.time).getHeight() / 2 + iTranslateY);
        CFG.fontMain.getData().setScale(0.9f);
        CFG.drawText(oSB, this.getText(), this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.9f + CFG.PADDING + CFG.TEXT_HEIGHT * 0.7f) / 2 + iTranslateY, this.getIsHovered() ? CFG.COLOR_TEXT_CNG_TOP_SCENARIO_NAME_HOVER : CFG.COLOR_TEXT_CNG_TOP_SCENARIO_NAME);
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawText(oSB, this.sScenarioName, this.getPosX() + this.getTextPos() + CFG.PADDING + (int)(this.getTextWidth() * 0.9f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.9f + CFG.PADDING + CFG.TEXT_HEIGHT * 0.7f) / 2 + (int)(CFG.TEXT_HEIGHT * 0.9f - CFG.TEXT_HEIGHT * 0.7f) + iTranslateY, new Color(0.67f, 0.67f, 0.67f, 1.0f));
        CFG.drawText(oSB, this.sScenarioDate, this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.9f + CFG.PADDING + CFG.TEXT_HEIGHT * 0.7f) / 2 + CFG.PADDING + (int)(CFG.TEXT_HEIGHT * 0.9f) + iTranslateY, new Color(0.58f, 0.58f, 0.58f, 1.0f));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected int getCurrent() {
        return this.iScenarioID;
    }
}
