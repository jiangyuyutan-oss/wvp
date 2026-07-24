// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class Button_Stats_Image_Population extends Button_Stats
{
    private static final int NUM_OF_FLAGS = 2;
    private int iProvinceID;
    private List<Integer> lSorted;
    
    protected Button_Stats_Image_Population(final String sText, final float FONT_SCALE, final int iPosX, final int iPosY, final int iMinWidth, final int iHeight, final boolean isClickable, final boolean isVisible) {
        super(sText, FONT_SCALE, iPosX, iPosY, iMinWidth, iHeight, isClickable, isVisible);
        this.iProvinceID = 0;
        this.lSorted = new ArrayList<Integer>();
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        ImageManager.getImage(Images.population).draw(oSB, this.getPosX() + this.getTextPos() + (ImageManager.getImage(Images.economy).getWidth() - ImageManager.getImage(Images.population).getWidth()) / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.population).getHeight() - ImageManager.getImage(Images.population).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.population).getWidth(), ImageManager.getImage(Images.population).getHeight());
        CFG.fontMain.getData().setScale(this.FONT_SCALE);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getTextPos() + CFG.PADDING + ImageManager.getImage(Images.economy).getWidth() + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
        try {
            if (CFG.FOG_OF_WAR == 2) {
                for (int i = 0; i < Math.min(this.lSorted.size(), 2); ++i) {
                    if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(CFG.game.getProvince(this.iProvinceID).getPopulationData().getCivID(this.lSorted.get(i)))) {
                        CFG.game.getCiv(CFG.game.getProvince(this.iProvinceID).getPopulationData().getCivID(this.lSorted.get(i))).getFlag().draw(oSB, this.getPosX() + this.getTextPos() + CFG.PADDING + ImageManager.getImage(Images.economy).getWidth() + iTranslateX + this.getTextWidth() + CFG.PADDING * (i + 1) + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) * i, this.getPosY() - CFG.game.getCiv(CFG.game.getProvince(this.iProvinceID).getPopulationData().getCivID(this.lSorted.get(i))).getFlag().getHeight() + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
                    }
                    else {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getTextPos() + CFG.PADDING + ImageManager.getImage(Images.economy).getWidth() + iTranslateX + this.getTextWidth() + CFG.PADDING * (i + 1) + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) * i, this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getTextPos() + CFG.PADDING + ImageManager.getImage(Images.economy).getWidth() + iTranslateX + this.getTextWidth() + CFG.PADDING * (i + 1) + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) * i, this.getPosY() - CFG.CIV_FLAG_HEIGHT + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
                }
            }
            else {
                for (int i = 0; i < Math.min(this.lSorted.size(), 2); ++i) {
                    CFG.game.getCiv(CFG.game.getProvince(this.iProvinceID).getPopulationData().getCivID(this.lSorted.get(i))).getFlag().draw(oSB, this.getPosX() + this.getTextPos() + CFG.PADDING + ImageManager.getImage(Images.economy).getWidth() + iTranslateX + this.getTextWidth() + CFG.PADDING * (i + 1) + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) * i, this.getPosY() - CFG.game.getCiv(CFG.game.getProvince(this.iProvinceID).getPopulationData().getCivID(this.lSorted.get(i))).getFlag().getHeight() + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getTextPos() + CFG.PADDING + ImageManager.getImage(Images.economy).getWidth() + iTranslateX + this.getTextWidth() + CFG.PADDING * (i + 1) + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) * i, this.getPosY() - CFG.CIV_FLAG_HEIGHT + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            this.setCurrent(this.getCurrent());
        }
    }
    
    @Override
    public void setText(final String sText) {
        this.sText = sText;
        this.setWidth(this.iMinWidth);
        try {
            CFG.glyphLayout.setText(CFG.fontMain, sText);
            this.iTextWidth = (int)(CFG.glyphLayout.width * this.FONT_SCALE);
            this.iTextHeight = (int)(CFG.glyphLayout.height * this.FONT_SCALE);
            if (super.getWidth() < this.iTextWidth + CFG.PADDING * 2 + ImageManager.getImage(Images.economy).getWidth() + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale() + CFG.PADDING) * Math.min(this.lSorted.size(), 2)) {
                this.setWidth(this.iTextWidth + CFG.PADDING * 2 + ImageManager.getImage(Images.economy).getWidth() + (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale() + CFG.PADDING) * Math.min(this.lSorted.size(), 2));
            }
        }
        catch (NullPointerException ex) {}
        catch (IllegalArgumentException ex2) {}
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT / (float)CFG.CIV_FLAG_HEIGHT;
    }
    
    @Override
    protected int getCurrent() {
        return this.iProvinceID;
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.iProvinceID = nCurrent;
        this.lSorted.clear();
        final List<Integer> tempIDs = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getProvince(this.iProvinceID).getPopulationData().getNationalitiesSize(); ++i) {
            tempIDs.add(i);
        }
        while (tempIDs.size() > 0) {
            int tIDAdd = 0;
            for (int j = 1; j < tempIDs.size(); ++j) {
                if (CFG.game.getProvince(this.iProvinceID).getPopulationData().getPopulationID(tempIDs.get(tIDAdd)) < CFG.game.getProvince(this.iProvinceID).getPopulationData().getPopulationID(tempIDs.get(j))) {
                    tIDAdd = j;
                }
            }
            this.lSorted.add(tempIDs.get(tIDAdd));
            tempIDs.remove(tIDAdd);
        }
    }
}
