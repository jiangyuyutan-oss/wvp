// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Button_Diplomacy_Opinion2 extends Button_Diplomacy_Opinion
{
    private String sText2;
    private int iText2Width;
    protected Color textColor2;
    
    protected Button_Diplomacy_Opinion2(final int nCivID, final int nOpinion, final int nOpinion2, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super(nCivID, nOpinion, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable);
        this.iText2Width = 0;
        this.sText2 = "" + nOpinion2;
        CFG.glyphLayout.setText(CFG.fontMain, this.sText2);
        this.iText2Width = (int)CFG.glyphLayout.width;
        this.textColor2 = this.getOpinionColor(nOpinion2);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.game.getCiv(this.iCivID).getFlag().getHeight() - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
        CFG.fontMain.getData().setScale(0.6f);
        CFG.drawText(oSB, CFG.game.getCiv(this.iCivID).getCivName(), this.getPosX() + CFG.CIV_FLAG_WIDTH + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.6f / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.drawText(oSB, this.getText(), this.getPosX() + this.getWidth() - (int)(this.getTextWidth() * 0.6f) - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.6f / 2.0f) + iTranslateY, this.textColor);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected void buildElementHover() {
        try {
            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.getActiveCivInfo()));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_relations, 0, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iCivID, 0, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Opinion") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (int)(CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), this.iCivID) * 10.0f) / 10.0f, (CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), this.iCivID) > 0.0f) ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : ((CFG.game.getCivRelation_OfCivB(CFG.getActiveCivInfo(), this.iCivID) == 0.0f) ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : CFG.COLOR_TEXT_MODIFIER_NEGATIVE)));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iCivID));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_relations, 0, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.getActiveCivInfo(), 0, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Opinion") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (int)(CFG.game.getCivRelation_OfCivB(this.iCivID, CFG.getActiveCivInfo()) * 10.0f) / 10.0f, (CFG.game.getCivRelation_OfCivB(this.iCivID, CFG.getActiveCivInfo()) > 0.0f) ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : ((CFG.game.getCivRelation_OfCivB(this.iCivID, CFG.getActiveCivInfo()) == 0.0f) ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : CFG.COLOR_TEXT_MODIFIER_NEGATIVE)));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover_v2(nElements);
        }
        catch (IndexOutOfBoundsException ex) {
            this.menuElementHover = null;
        }
    }
}
