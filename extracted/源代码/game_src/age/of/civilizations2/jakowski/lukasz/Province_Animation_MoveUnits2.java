// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Province_Animation_MoveUnits2
{
    private long lTimeLine;
    private int iLineOffset;
    protected int iLineOffsetInterval;
    
    protected final void resetData() {
        this.lTimeLine = System.currentTimeMillis();
        this.iLineOffset = 0;
    }
    
    protected Province_Animation_MoveUnits2() {
        this.iLineOffset = 0;
        this.iLineOffsetInterval = 75;
        this.resetData();
    }
    
    protected final void update() {
        if (this.lTimeLine < System.currentTimeMillis() - this.iLineOffsetInterval) {
            ++this.iLineOffset;
            this.lTimeLine = System.currentTimeMillis();
            CFG.setRender_3(true);
        }
    }
    
    protected void updateColor(final SpriteBatch oSB, final int nProvinceID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince()) {
            oSB.setColor(new Color(CFG.getColorStep(255, 55, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 30), CFG.getColorStep(255, 55, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 30), CFG.getColorStep(255, 55, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 30), CFG.game.getProvinceAnimation_Active_Data().getAlpha() / ((nProvinceID == CFG.chosenProvinceID) ? 1.75f : 4.0f) / 255.0f * (CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f)));
        }
        else {
            oSB.setColor(new Color(CFG.getColorStep(255, 55, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 30), CFG.getColorStep(255, 55, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 30), CFG.getColorStep(255, 55, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 30), CFG.game.getProvinceAnimation_Active_Data().getAlpha() / ((nProvinceID == CFG.chosenProvinceID) ? 1.0f : 2.0f) / 255.0f * (CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f)));
        }
    }
    
    protected int getLineOffset() {
        return this.iLineOffset;
    }
    
    protected void setLineOffsetInterval(final int iLineOffsetInterval) {
        this.iLineOffsetInterval = iLineOffsetInterval;
    }
}
