// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class Button_Report_Units extends Button
{
    private List<Integer> lCivID;
    private List<Float> lCivWidth;
    private int iAttackersSize;
    private int iCivsSize;
    private int iAttackersEND_ID;
    private float fSplitPosX;
    private int iAttackers;
    private int iDefenders;
    private int iDefendersWidth;
    
    protected Button_Report_Units(final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        this.lCivID = new ArrayList<Integer>();
        this.lCivWidth = new ArrayList<Float>();
        this.iAttackersSize = 0;
        this.iCivsSize = 0;
        this.fSplitPosX = 0.0f;
        this.iAttackers = 0;
        this.iDefenders = 0;
        this.iDefendersWidth = 0;
        final int tempArmies_Total = CFG.reportData.getTotalArmy();
        this.iAttackers = CFG.reportData.getAttackersArmy();
        this.iDefenders = CFG.reportData.getDefendersArmy();
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.iDefenders);
        this.iDefendersWidth = (int)CFG.glyphLayout.width;
        for (int i = 0; i < CFG.reportData.lAttackers_Armies.size(); ++i) {
            this.lCivID.add(CFG.reportData.lAttackers_IDs.get(i));
            this.lCivWidth.add(CFG.reportData.lAttackers_Armies.get(i) / (float)tempArmies_Total);
        }
        this.iAttackersEND_ID = CFG.reportData.lAttackers_Armies.size();
        for (int i = 0; i < CFG.reportData.lDefenders_Armies.size(); ++i) {
            this.lCivID.add(CFG.reportData.lDefenders_IDs.get(i));
            this.lCivWidth.add(CFG.reportData.lDefenders_Armies.get(i) / (float)tempArmies_Total);
        }
        int tempTotalWidth = 0;
        for (int j = 0; j < this.lCivWidth.size(); ++j) {
            tempTotalWidth += (int)(Object)this.lCivWidth.get(j);
        }
        for (int j = 0; j < this.iAttackersEND_ID; ++j) {
            this.fSplitPosX += this.lCivWidth.get(j);
        }
        this.iCivsSize = this.lCivID.size();
        super.init("" + tempArmies_Total, -1, iPosX, iPosY, iWidth, iHeight, true, true, false, false, null);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        int i = 0;
        int tPosX = 0;
        while (i < this.iCivsSize) {
            oSB.setColor(new Color(CFG.game.getCiv(this.lCivID.get(i)).getR() / 255.0f, CFG.game.getCiv(this.lCivID.get(i)).getG() / 255.0f, CFG.game.getCiv(this.lCivID.get(i)).getB() / 255.0f, 0.6f));
            ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + tPosX + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, (int)(this.lCivWidth.get(i) * this.getWidth()), this.getHeight());
            oSB.setColor(new Color(CFG.game.getCiv(this.lCivID.get(i)).getR() / 255.0f, CFG.game.getCiv(this.lCivID.get(i)).getG() / 255.0f, CFG.game.getCiv(this.lCivID.get(i)).getB() / 255.0f, 0.3f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + tPosX + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, (int)(this.lCivWidth.get(i) * this.getWidth()), this.getHeight());
            oSB.setColor(new Color(CFG.game.getCiv(this.lCivID.get(i)).getR() / 255.0f, CFG.game.getCiv(this.lCivID.get(i)).getG() / 255.0f, CFG.game.getCiv(this.lCivID.get(i)).getB() / 255.0f, 0.65f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + tPosX + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, (int)(this.lCivWidth.get(i) * this.getWidth()), this.getHeight() * 3 / 5);
            tPosX += (int)(this.lCivWidth.get(i) * this.getWidth());
            ++i;
        }
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.25f));
        ImageManager.getImage(Images.patt).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.patt).getHeight() + iTranslateY, (int)(this.fSplitPosX * this.getWidth()), this.getHeight(), false, true);
        ImageManager.getImage(Images.patt).draw2(oSB, this.getPosX() + this.getWidth() - (this.getWidth() - (int)(this.fSplitPosX * this.getWidth())) + iTranslateX, this.getPosY() - ImageManager.getImage(Images.patt).getHeight() + iTranslateY, this.getWidth() - (int)(this.fSplitPosX * this.getWidth()), this.getHeight(), true, true);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.225f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.785f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(this.fSplitPosX * this.getWidth()) + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getHeight());
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.85f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - this.getHeight() / 4 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4, false, true);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.75f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() + 1 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4);
        oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), ImageManager.getImage(Images.pix255_255_255).getHeight());
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.3f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), ImageManager.getImage(Images.line_32_off1).getHeight());
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? new Color(0.0f, 0.0f, 0.0f, 1.0f) : (this.getClickable() ? (this.getIsHovered() ? new Color(1.0f, 1.0f, 1.0f, 0.5f) : new Color(1.0f, 1.0f, 1.0f, 0.425f)) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawText(oSB, "" + this.iAttackers, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.drawText(oSB, "" + this.iDefenders, this.getPosX() + this.getWidth() - CFG.PADDING - (int)(this.iDefendersWidth * 0.7f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Attackers") + " "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + this.iAttackers + " - " + this.iDefenders, CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" " + CFG.langManager.get("Defenders")));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
}
