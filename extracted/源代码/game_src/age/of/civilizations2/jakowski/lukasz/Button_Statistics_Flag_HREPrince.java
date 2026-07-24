// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Statistics_Flag_HREPrince extends Button_Statistics_Flag
{
    protected static final float TEXT_COST_SCALE = 0.7f;
    protected String sPopulation;
    protected int iPopulationWidth;
    
    protected Button_Statistics_Flag_HREPrince(final int iCivID, final String sText, final int iTextPosX, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super(iCivID, sText, iTextPosX, iPosX, iPosY, iWidth, iHeight);
        if (iCivID >= 0) {
            this.sPopulation = CFG.getNumberWithSpaces("" + CFG.game.getCiv(iCivID).countPopulation());
        }
        else {
            this.sPopulation = "---";
        }
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.sPopulation);
        this.iPopulationWidth = (int)(CFG.glyphLayout.width * 0.7f);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        super.drawText(oSB, iTranslateX, iTranslateY, isActive);
        ImageManager.getImage(Images.population).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(ImageManager.getImage(Images.population).getWidth() * this.getImageScale(Images.population, 0.7f)) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.population).getHeight() * this.getImageScale(Images.population, 0.7f)) / 2 - ImageManager.getImage(Images.population).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.population).getWidth() * this.getImageScale(Images.population, 0.7f)), (int)(ImageManager.getImage(Images.population).getHeight() * this.getImageScale(Images.population, 0.7f)));
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.sPopulation, this.getPosX() + this.getWidth() - CFG.PADDING * 3 - (int)(ImageManager.getImage(Images.population).getWidth() * this.getImageScale(Images.population, 0.7f)) - this.iPopulationWidth + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) + iTranslateY, (isActive || this.getIsHovered()) ? CFG.COLOR_TEXT_POPULATION_HOVER : CFG.COLOR_TEXT_POPULATION);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    protected float getImageScale(final int nImageID, final float nTextScale) {
        return CFG.TEXT_HEIGHT * nTextScale / ImageManager.getImage(nImageID).getHeight();
    }
    
    @Override
    protected void buildElementHover() {
        try {
            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Prince") + ":", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iCivID, CFG.PADDING, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.iCivID).getCivName()));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover_v2(nElements);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
}
