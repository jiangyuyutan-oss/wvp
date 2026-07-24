// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Button_Report_Armies extends Button
{
    protected static final int COLOR_WIDTH = 2;
    protected static final float ARMY_TEXT_SCALE = 0.85f;
    protected static final Color COLOR_ARMY;
    protected static final Color COLOR_ARMY_LOST;
    private int iCivID;
    private int iArmy;
    private int iArmyLost;
    private int iArmyLostWidth;
    private int iArmyResultWidth;
    
    protected Button_Report_Armies(final int iPosX, final int iPosY, final int iWidth, final int nCivID, final int nArmy, final int nArmyLost) {
        this.iCivID = nCivID;
        this.iArmy = nArmy;
        this.iArmyLost = nArmyLost;
        CFG.glyphLayout.setText(CFG.fontMain, (this.iArmyLost > 0) ? ("-" + this.iArmyLost) : ("" + this.iArmyLost));
        this.iArmyLostWidth = (int)CFG.glyphLayout.width;
        CFG.glyphLayout.setText(CFG.fontMain, "" + (this.iArmy - this.iArmyLost));
        this.iArmyResultWidth = (int)CFG.glyphLayout.width;
        super.init("", 0, iPosX, iPosY, iWidth, CFG.PADDING + ImageManager.getImage(Images.flag_rect).getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.85f / 2.0f) + (int)(CFG.TEXT_HEIGHT * 0.85f) * 2 + CFG.PADDING * 2, true, true, false, false, null);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.425f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(new Color(0.20392157f, 0.23921569f, 0.26666668f, 0.245f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(new Color(CFG.game.getCiv(this.iCivID).getR() / 255.0f, CFG.game.getCiv(this.iCivID).getG() / 255.0f, CFG.game.getCiv(this.iCivID).getB() / 255.0f, 0.175f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, CFG.PADDING * 2 + ImageManager.getImage(Images.flag_rect).getWidth() + 2, this.getHeight());
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.45f);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 5);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.375f);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - this.getHeight() / 5 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 5, false, true);
        oSB.setColor(new Color(0.20392157f, 0.23921569f, 0.26666668f, this.getIsHovered() ? 0.95f : 0.675f));
        CFG.drawRect(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.7f));
        CFG.drawRect(oSB, this.getPosX() - 1 + iTranslateX, this.getPosY() - 1 + iTranslateY, this.getWidth() + 2, this.getHeight() + 2);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        CFG.drawRect(oSB, this.getPosX() + 1 + iTranslateX, this.getPosY() + 1 + iTranslateY, this.getWidth() - 2, this.getHeight() - 2);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        oSB.setColor(new Color(CFG.game.getCiv(this.iCivID).getR() / 255.0f, CFG.game.getCiv(this.iCivID).getG() / 255.0f, CFG.game.getCiv(this.iCivID).getB() / 255.0f, 0.85f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 2, ImageManager.getImage(Images.flag_rect).getHeight(), true, false);
        oSB.setColor(Color.WHITE);
        CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, this.getPosX() + CFG.PADDING + 2 + iTranslateX, this.getPosY() + CFG.PADDING - CFG.game.getCiv(this.iCivID).getFlag().getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + CFG.PADDING + 2 + iTranslateX, this.getPosY() + CFG.PADDING + iTranslateY);
        CFG.fontMain.getData().setScale(0.85f);
        CFG.drawText(oSB, "" + this.iArmy, this.getPosX() + CFG.PADDING + 2 + ImageManager.getImage(Images.flag_rect).getWidth() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING + ImageManager.getImage(Images.flag_rect).getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.85f / 2.0f) + iTranslateY, Button_Report_Armies.COLOR_ARMY);
        CFG.drawText(oSB, (this.iArmyLost > 0) ? ("-" + this.iArmyLost) : ("" + this.iArmyLost), this.getPosX() + this.getWidth() - CFG.PADDING - 2 - (int)(this.iArmyLostWidth * 0.85f) + iTranslateX, this.getPosY() + CFG.PADDING + ImageManager.getImage(Images.flag_rect).getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.85f / 2.0f) + iTranslateY, Button_Report_Armies.COLOR_ARMY_LOST);
        CFG.drawText(oSB, "" + (this.iArmy - this.iArmyLost), this.getPosX() + this.getWidth() - CFG.PADDING - 2 - (int)(this.iArmyResultWidth * 0.85f) + iTranslateX, this.getPosY() + CFG.PADDING + ImageManager.getImage(Images.flag_rect).getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.85f / 2.0f) + (int)(CFG.TEXT_HEIGHT * 0.85f) + CFG.PADDING + iTranslateY, (this.iArmy - this.iArmyLost == 0) ? Button_Report_Armies.COLOR_ARMY_LOST : Button_Report_Armies.COLOR_ARMY);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iCivID));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.iCivID).getCivName()));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Strength") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + this.iArmy, CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Casualties") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + this.iArmyLost, (this.iArmyLost > 0) ? CFG.COLOR_TEXT_MODIFIER_NEGATIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
        if (this.iArmyLost > 0) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(" [" + (int)(this.iArmyLost / (float)this.iArmy * 100.0f) + "%]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
        }
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
    
    static {
        COLOR_ARMY = CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE;
        COLOR_ARMY_LOST = new Color(0.5803922f, 0.08627451f, 0.0f, 1.0f);
    }
}
