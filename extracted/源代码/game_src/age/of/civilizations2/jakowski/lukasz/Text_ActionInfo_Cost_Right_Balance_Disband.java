// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

public class Text_ActionInfo_Cost_Right_Balance_Disband extends Text_ActionInfo
{
    protected int iNumOfUnits;
    private String sBalance;
    private int iBalanceWidth;
    private int iBalance;
    private Color oColorBalance;
    
    protected Text_ActionInfo_Cost_Right_Balance_Disband(final String sText, final int iPosX, final int iPosY) {
        super(sText, iPosX, iPosY);
        this.iNumOfUnits = 0;
        this.iBalanceWidth = 0;
        this.iBalance = 0;
        this.oColorBalance = CFG.COLOR_TEXT_MODIFIER_POSITIVE;
        this.iBalance = (int)CFG.game_NextTurnUpdate.getIncome(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) - (int)CFG.game_NextTurnUpdate.getExpenses(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
        this.setCurrent(0);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        iTranslateX += (int)(this.getWidth() - this.getWidth() * CFG.fMOVE_MENU_PERCENTAGE / 100.0f);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.9f));
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight(), false, false);
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), ImageManager.getImage(Images.civ_name_bg).getHeight(), false, true);
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.75f));
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - 1 - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawTextWithShadow(oSB, this.sBalance, this.getPosX() + CFG.PADDING * 2 + (int)(this.iTextWidth * 0.8f) + iTranslateX, this.getPosY() + (int)((this.getHeight() - this.iTextHeight * 0.8f) / 2.0f) + iTranslateY, this.oColorBalance);
        CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + (int)((this.getHeight() - this.iTextHeight * 0.8f) / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
        ImageManager.getImage(Images.top_gold).draw(oSB, this.getPosX() + CFG.PADDING * 3 + (int)(this.iTextWidth * 0.8f) + this.iBalanceWidth + iTranslateX, this.getPosY() + (int)(this.getHeight() - ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight())) / 2 - ImageManager.getImage(Images.top_gold).getHeight(), (int)(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight())), (int)(ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight())));
    }
    
    private final float getImageScale(final int nImageHeight) {
        return (CFG.TEXT_HEIGHT * 0.8f / nImageHeight < 1.0f) ? (CFG.TEXT_HEIGHT * 0.8f / nImageHeight) : 1.0f;
    }
    
    @Override
    protected int getPosX() {
        return CFG.GAME_WIDTH - this.getWidth();
    }
    
    @Override
    protected int getWidth() {
        return (int)(this.iTextWidth * 0.8f) + this.iBalanceWidth + CFG.PADDING * 4 + (int)(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight()));
    }
    
    @Override
    protected int getSFX() {
        return SoundsManager.SOUND_GOLD;
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.iNumOfUnits = nCurrent;
        final int tempNewBalance = (int)(this.iBalance - CFG.game_NextTurnUpdate.getMilitaryUpkeep_WithAllRecruitmentsInProcess_Disband(CFG.game.getActiveProvinceID(), this.iNumOfUnits, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
        this.sBalance = CFG.getNumberWithSpaces("" + tempNewBalance);
        CFG.glyphLayout.setText(CFG.fontMain, this.sBalance);
        this.iBalanceWidth = (int)(CFG.glyphLayout.width * 0.8f);
        this.oColorBalance = ((tempNewBalance > 0) ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : ((tempNewBalance == 0) ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        final int tBalance = (int)CFG.game_NextTurnUpdate.getIncome(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) - (int)CFG.game_NextTurnUpdate.getExpenses(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Balance") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + tBalance), (tBalance > 0) ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : ((tBalance == 0) ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL2 : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        final int nUpkeep = (int)CFG.game_NextTurnUpdate.getMilitaryUpkeep(CFG.game.getActiveProvinceID(), this.iNumOfUnits, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MilitaryUpkeep") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + nUpkeep), (nUpkeep > 0) ? CFG.COLOR_TEXT_MODIFIER_NEGATIVE2 : ((nUpkeep == 0) ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL2 : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (this.getClickable() ? Color.WHITE : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    @Override
    protected void actionElement(final int iID) {
        final int tBalance = (int)CFG.game_NextTurnUpdate.getIncome(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) - (int)CFG.game_NextTurnUpdate.getExpenses(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
        CFG.toast.setInView(CFG.langManager.get("Balance: ") + CFG.getNumberWithSpaces("" + tBalance), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
    }
}
