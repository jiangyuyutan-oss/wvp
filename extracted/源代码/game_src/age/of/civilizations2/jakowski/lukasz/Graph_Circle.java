// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class Graph_Circle extends MenuElement
{
    protected static final int ANIMATION_TIME = 300;
    private long lTime;
    private List<Graph_CircleData> lData;
    private int iDataSize;
    protected boolean isDescriptionActive;
    protected boolean hideAnimation;
    private boolean moveable;
    private int iButtonsPosY;
    private int iExtraWidth;
    private static final float TEXT_SCALE = 0.7f;
    
    protected Graph_Circle(final int iPosX, final int iPosY, final List<Integer> nValues, final List<Integer> nCivIDs, final MenuElement_Hover menuElementHover) {
        this.lTime = 0L;
        this.lData = new ArrayList<Graph_CircleData>();
        this.isDescriptionActive = true;
        this.hideAnimation = false;
        this.moveable = false;
        this.iButtonsPosY = 0;
        this.iExtraWidth = 0;
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(CFG.graphCircleDraw.getWidth());
        this.setHeight(CFG.graphCircleDraw.getWidth());
        this.menuElementHover = menuElementHover;
        this.iDataSize = nValues.size();
        final List<Integer> tempSortedValues = new ArrayList<Integer>();
        final List<Integer> tempSortedCivs = new ArrayList<Integer>();
        while (nValues.size() > 0) {
            int nMinID = 0;
            for (int i = 1; i < nValues.size(); ++i) {
                if (nValues.get(nMinID) < nValues.get(i)) {
                    nMinID = i;
                }
            }
            tempSortedValues.add(nValues.get(nMinID));
            tempSortedCivs.add(nCivIDs.get(nMinID));
            nValues.remove(nMinID);
            nCivIDs.remove(nMinID);
        }
        int countValues = 0;
        for (int i = 0; i < this.iDataSize; ++i) {
            countValues += tempSortedValues.get(i);
        }
        for (int i = 0; i < this.iDataSize; ++i) {
            this.lData.add(new Graph_CircleData(tempSortedCivs.get(i), tempSortedValues.get(i) * 100.0f / countValues));
        }
        this.updateMoveable();
        this.typeOfElement = TypeOfElement.GRAPH_CIRCLE;
        try {
            float nMaxWidth = 0.0f;
            for (int j = 0; j < this.iDataSize; ++j) {
                CFG.glyphLayout.setText(CFG.fontMain, "" + this.getPercentage(this.lData.get(j).getPercentage(), 5) + "%");
                if (nMaxWidth < CFG.glyphLayout.width) {
                    nMaxWidth = CFG.glyphLayout.width;
                }
            }
            this.iExtraWidth = (int)(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * 0.7f) / CFG.CIV_FLAG_HEIGHT) + CFG.PADDING * 4 + (int)(nMaxWidth * 0.7f);
        }
        catch (IndexOutOfBoundsException ex) {
            this.iExtraWidth = super.getWidth();
        }
        catch (IllegalArgumentException ex2) {
            this.iExtraWidth = super.getWidth();
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        this.drawGraph(oSB, iTranslateX, iTranslateY, isActive, scrollableY, this.getPosX(), this.getPosY(), this.getWidth_PercStrings(super.getWidth()), this.getHeight_Perc(), CFG.graphCircleDraw.getWidth());
    }
    
    protected final void drawGraph(final SpriteBatch oSB, final int iTranslateX, int iTranslateY, final boolean isActive, final boolean scrollableY, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int nWidth_LEFT) {
        CFG.graphCircleDraw.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.lData, isActive || this.getIsHovered());
        if (this.isDescriptionActive || this.hideAnimation) {
            final Rectangle clipBounds = new Rectangle((float)(nPosX + iTranslateX), (float)(CFG.GAME_HEIGHT - nPosY - iTranslateY), (float)nWidth, (float)(-nHeight));
            oSB.flush();
            ScissorStack.pushScissors(clipBounds);
            CFG.fontMain.getData().setScale(0.7f);
            iTranslateY += this.iButtonsPosY;
            final float tempFlagScale = CFG.TEXT_HEIGHT * 0.7f / CFG.CIV_FLAG_HEIGHT;
            for (int i = 0; i < this.iDataSize; ++i) {
                try {
                    oSB.setColor(new Color(CFG.game.getCiv(this.lData.get(i).getDataID()).getR() / 255.0f, CFG.game.getCiv(this.lData.get(i).getDataID()).getG() / 255.0f, CFG.game.getCiv(this.lData.get(i).getDataID()).getB() / 255.0f, 0.45f));
                    ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, -ImageManager.getImage(Images.slider_gradient).getHeight() + nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + iTranslateY, CFG.CIV_COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2));
                    oSB.setColor(new Color(CFG.game.getCiv(this.lData.get(i).getDataID()).getR() / 255.0f, CFG.game.getCiv(this.lData.get(i).getDataID()).getG() / 255.0f, CFG.game.getCiv(this.lData.get(i).getDataID()).getB() / 255.0f, 0.2f));
                    ImageManager.getImage(Images.gradient).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, -ImageManager.getImage(Images.gradient).getHeight() + nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + iTranslateY, CFG.CIV_COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 4);
                    ImageManager.getImage(Images.gradient).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) - (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 4 - ImageManager.getImage(Images.gradient).getHeight() + nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + iTranslateY, CFG.CIV_COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 4, false, true);
                    oSB.setColor(Color.WHITE);
                    CFG.game.getCiv(this.lData.get(i).getDataID()).getFlag().draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 2 - (int)(CFG.TEXT_HEIGHT * 0.7f / 2.0f) - CFG.game.getCiv(this.lData.get(i).getDataID()).getFlag().getHeight() + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale), (int)(CFG.CIV_FLAG_HEIGHT * tempFlagScale));
                }
                catch (IndexOutOfBoundsException ex) {
                    oSB.setColor(new Color(CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getR(), CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getG(), CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getB(), 0.45f));
                    ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, -ImageManager.getImage(Images.slider_gradient).getHeight() + nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + iTranslateY, CFG.CIV_COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2));
                    oSB.setColor(new Color(CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getR(), CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getG(), CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getB(), 0.2f));
                    ImageManager.getImage(Images.gradient).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, -ImageManager.getImage(Images.gradient).getHeight() + nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + iTranslateY, CFG.CIV_COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 4);
                    ImageManager.getImage(Images.gradient).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) - (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 4 - ImageManager.getImage(Images.gradient).getHeight() + nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + iTranslateY, CFG.CIV_COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 4, false, true);
                    oSB.setColor(Color.WHITE);
                    ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 2 - (int)(CFG.TEXT_HEIGHT * 0.7f / 2.0f) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale), (int)(CFG.CIV_FLAG_HEIGHT * tempFlagScale));
                }
                ImageManager.getImage(Images.flag_rect).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 2 - (int)(CFG.TEXT_HEIGHT * 0.7f / 2.0f) - CFG.CIV_FLAG_HEIGHT + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale), (int)(CFG.CIV_FLAG_HEIGHT * tempFlagScale));
                CFG.drawTextWithShadow(oSB, "" + this.getPercentage(this.lData.get(i).getPercentage(), 5) + "%", (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale) + CFG.PADDING + nPosX + nWidth_LEFT + CFG.PADDING + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) / 2 - (int)(CFG.TEXT_HEIGHT * 0.7f / 2.0f) + iTranslateY, CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
            }
            CFG.fontMain.getData().setScale(1.0f);
            try {
                oSB.flush();
                ScissorStack.popScissors();
            }
            catch (IllegalStateException ex2) {}
        }
    }
    
    private final void updateMoveable() {
        if (this.getMaxHeight() > this.getHeight_Perc()) {
            this.moveable = true;
        }
        else {
            this.moveable = false;
            this.iButtonsPosY = 0;
        }
    }
    
    protected final int getMaxHeight() {
        return (int)(CFG.TEXT_HEIGHT * 0.7f + CFG.PADDING * 2) * this.iDataSize + CFG.PADDING * (this.iDataSize - 1);
    }
    
    @Override
    protected int getCurrent() {
        return this.iButtonsPosY;
    }
    
    @Override
    protected void setCurrent(int nButtonsPosX) {
        if (nButtonsPosX > 0) {
            nButtonsPosX = 0;
            CFG.menuManager.setUpdateSliderMenuPosY(true);
        }
        else if (nButtonsPosX < -this.getMaxHeight() + this.getHeight_Perc()) {
            nButtonsPosX = -this.getMaxHeight() + this.getHeight_Perc();
            CFG.menuManager.setUpdateSliderMenuPosY(true);
        }
        if (this.iButtonsPosY != nButtonsPosX) {
            this.iButtonsPosY = nButtonsPosX;
            CFG.setRender_3(true);
        }
    }
    
    protected int getHeight_Perc() {
        return CFG.graphCircleDraw.getWidth();
    }
    
    @Override
    protected int getWidth() {
        return this.getWidth_PercStrings(super.getWidth());
    }
    
    protected int getWidth_PercStrings(final int nWidth) {
        if (this.isDescriptionActive) {
            if (this.lTime + 300L >= System.currentTimeMillis()) {
                CFG.setRender_3(true);
                return nWidth + (int)(this.iExtraWidth * ((System.currentTimeMillis() - this.lTime) / 300.0f));
            }
            return nWidth + this.iExtraWidth;
        }
        else {
            if (!this.hideAnimation) {
                return nWidth;
            }
            if (this.lTime + 300L >= System.currentTimeMillis()) {
                CFG.setRender_3(true);
                return nWidth + this.iExtraWidth - (int)(this.iExtraWidth * ((System.currentTimeMillis() - this.lTime) / 300.0f));
            }
            this.hideAnimation = false;
            return nWidth;
        }
    }
    
    @Override
    protected boolean getMoveable() {
        return this.moveable;
    }
    
    public void setMoveable(final boolean moveable) {
        this.moveable = moveable;
    }
    
    @Override
    protected boolean getAnotherView() {
        return this.isDescriptionActive;
    }
    
    @Override
    protected void setAnotherView(final boolean inAnotherView) {
        this.isDescriptionActive = inAnotherView;
        if (this.getVisible()) {
            this.hideAnimation = !this.isDescriptionActive;
            this.lTime = System.currentTimeMillis();
        }
        else {
            this.lTime = 0L;
        }
    }
    
    @Override
    protected void setVisible(final boolean isVisible) {
        super.setVisible(isVisible);
    }
    
    private final String getPercentage(final float nPerc, final int nPrecision) {
        return ("" + nPerc).substring(0, Math.min(nPrecision, ("" + nPerc).length()));
    }
    
    @Override
    protected int getSFX() {
        return SoundsManager.SOUND_CLICK2;
    }
}
