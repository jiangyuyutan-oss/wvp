// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class Province_Border
{
    private List<Province_Border_Line> provinceBorderLine;
    private int iProvinceBorderLineSize;
    private int iLineWidth;
    private short withProvinceID;
    private boolean civilizationBorder;
    private boolean wastelandBorder;
    protected DrawProvince_Border drawProvince_Border;
    public List<Short> lPointsX;
    public List<Short> lPointsY;
    
    protected Province_Border(final int withProvinceID, final List<Short> nPointsX, final List<Short> nPointsY) {
        this.provinceBorderLine = new ArrayList<Province_Border_Line>();
        this.iLineWidth = 0;
        this.civilizationBorder = false;
        this.wastelandBorder = false;
        this.lPointsX = new ArrayList<Short>();
        this.lPointsY = new ArrayList<Short>();
        for (int i = 0, iSize = nPointsX.size() - 1; i < iSize; ++i) {
            this.provinceBorderLine.add(new Province_Border_Line(nPointsX.get(i) * CFG.map.getMapBG().getMapScale(), nPointsY.get(i) * CFG.map.getMapBG().getMapScale(), nPointsX.get(i + 1) * CFG.map.getMapBG().getMapScale(), nPointsY.get(i + 1) * CFG.map.getMapBG().getMapScale()));
        }
        for (int i = 0, iSize = nPointsX.size(); i < iSize; ++i) {
            this.lPointsX.add(nPointsX.get(i));
            this.lPointsY.add(nPointsY.get(i));
        }
        this.iProvinceBorderLineSize = this.provinceBorderLine.size();
        this.withProvinceID = (short)withProvinceID;
        for (int i = 0; i < this.iProvinceBorderLineSize; ++i) {
            this.iLineWidth += this.provinceBorderLine.get(i).getWidth();
        }
    }
    
    protected final void updateDrawProvinceBorder(final int nProvinceID) {
        try {
            try {
                if ((CFG.game.getProvince(this.withProvinceID).getWasteland() >= 0 && CFG.game.getProvince(nProvinceID).getWasteland() < 0) || (CFG.game.getProvince(nProvinceID).getWasteland() >= 0 && CFG.game.getProvince(this.withProvinceID).getWasteland() < 0)) {
                    if (CFG.getMetProvince(nProvinceID) || CFG.getMetProvince(nProvinceID)) {
                        this.wastelandBorder = true;
                        this.civilizationBorder = true;
                    }
                    else {
                        this.wastelandBorder = false;
                        this.civilizationBorder = false;
                    }
                }
            }
            catch (IndexOutOfBoundsException ex) {}
            if (this.getIsWastelandBorder()) {
                if (this.getIsCivilizationBorder()) {
                    this.drawProvince_Border = new DrawProvince_Border() {
                        @Override
                        public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                            oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                            Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                        }
                    };
                }
                else {
                    this.drawProvince_Border = new DrawProvince_Border() {
                        @Override
                        public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                        }
                    };
                }
            }
            else if (this.getIsCivilizationBorder()) {
                this.drawProvince_Border = new DrawProvince_Border() {
                    @Override
                    public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                        oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                        Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                    }
                };
            }
            else {
                this.updateDrawProvinceBorder_Inner(nProvinceID);
            }
        }
        catch (GdxRuntimeException ex2) {}
    }
    
    protected final void updateDrawProvinceBorder_OwnerAnimation(final boolean newState_IsCivBorder, final int nProvinceID) {
        try {
            if (this.getIsWastelandBorder()) {
                this.updateDrawProvinceBorder(nProvinceID);
            }
            else if (newState_IsCivBorder == this.civilizationBorder) {
                this.updateDrawProvinceBorder(nProvinceID);
                CFG.PROVINCE_BORDER_ANIMATION_TIME.remove("" + this.getWithProvinceID() + "_" + this.iLineWidth);
            }
            else if (this.iProvinceBorderLineSize == 1) {
                this.civilizationBorder = newState_IsCivBorder;
                this.updateDrawProvinceBorder(nProvinceID);
            }
            else if (newState_IsCivBorder) {
                CFG.PROVINCE_BORDER_ANIMATION_TIME.put("" + this.getWithProvinceID() + "_" + this.iLineWidth, System.currentTimeMillis());
                this.drawProvince_Border = new DrawProvince_Border() {
                    @Override
                    public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                        final long tempTime = CFG.getPROVINCE_BORDER_ANIMATION_TIME("" + Province_Border.this.getWithProvinceID() + "_" + Province_Border.this.iLineWidth);
                        float tempPerc = (System.currentTimeMillis() - tempTime) / 725.0f;
                        if (tempPerc >= 1.0f) {
                            CFG.PROVINCE_BORDER_ANIMATION_TIME.remove("" + Province_Border.this.getWithProvinceID() + "_" + Province_Border.this.iLineWidth);
                            tempPerc = 0.99f;
                            Province_Border.this.updateDrawProvinceBorder(-1);
                        }
                        Province_Border.this.drawDashedBorder_PercentageWidth_Full_Straight(oSB, tempPerc, nTranslateProvincePosX, CFG.COLOR_PROVINCE_STRAIGHT, CFG.COLOR_PROVINCE_DASHED, Province_Border.this.getDashedImage(), Images.pix255_255_255);
                    }
                };
            }
            else {
                CFG.PROVINCE_BORDER_ANIMATION_TIME.put("" + this.getWithProvinceID() + "_" + this.iLineWidth, System.currentTimeMillis());
                this.drawProvince_Border = new DrawProvince_Border() {
                    @Override
                    public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                        final long tempTime = CFG.getPROVINCE_BORDER_ANIMATION_TIME("" + Province_Border.this.getWithProvinceID() + "_" + Province_Border.this.iLineWidth);
                        float tempPerc = (System.currentTimeMillis() - tempTime) / 725.0f;
                        if (tempPerc >= 1.0f) {
                            CFG.PROVINCE_BORDER_ANIMATION_TIME.remove("" + Province_Border.this.getWithProvinceID() + "_" + Province_Border.this.iLineWidth);
                            tempPerc = 0.99f;
                            Province_Border.this.updateDrawProvinceBorder(-1);
                        }
                        Province_Border.this.drawDashedBorder_PercentageWidth_Full_Straight(oSB, tempPerc, nTranslateProvincePosX, CFG.COLOR_PROVINCE_DASHED, CFG.COLOR_PROVINCE_STRAIGHT, Images.pix255_255_255, Province_Border.this.getDashedImage());
                    }
                };
            }
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_Inner(final int nProvinceID) {
        try {
            if (CFG.settingsManager.ENABLE_INNER_BORDERS) {
                this.drawProvince_Border = new DrawProvince_Border() {
                    @Override
                    public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                        oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                        Province_Border.this.drawInnerBorder(oSB, nTranslateProvincePosX);
                    }
                };
            }
            else {
                this.drawProvince_Border = new DrawProvince_Border() {
                    @Override
                    public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    }
                };
            }
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorderSeaBySea() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(CFG.COLOR_PROVINCE_SEABYSEA);
                    Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_SelectedProvinces() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(0.9411765f, 0.7529412f, 0.15294118f, 1.0f));
                    Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_CivilizationRegion() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(CFG.COLOR_PROVINCE_BORDER_CIV_REGION);
                    Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_CivilizationRegion2() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.r, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.g, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.b, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f));
                    Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_Active() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.r, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.g, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.b, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f));
                    Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_ActiveDashed() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.r, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.g, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.b, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f));
                    Province_Border.this.drawDashedBorder(oSB, Images.line_33, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_Active_Percentage() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    if (Province_Border.this.getIsCivilizationBorder()) {
                        Province_Border.this.drawStraightBorder_PercentageWidth_Full_Straight(oSB, (100.0f - CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder) / 100.0f, nTranslateProvincePosX, new Color(CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.r, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.g, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.b, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f), CFG.COLOR_PROVINCE_STRAIGHT);
                    }
                    else {
                        Province_Border.this.drawStraightBorder_PercentageWidth_Full_Dashed(oSB, (100.0f - CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder) / 100.0f, nTranslateProvincePosX, new Color(CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.r, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.g, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.b, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f), CFG.COLOR_PROVINCE_DASHED);
                    }
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_ActiveSea() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(0.9411765f, 0.7529412f, 0.15294118f, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f));
                    Province_Border.this.drawDashedBorder(oSB, Images.line_44, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_ActiveSea_Dashed() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(0.9411765f, 0.7529412f, 0.15294118f, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f));
                    Province_Border.this.drawDashedBorder(oSB, Images.line_44, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_ActiveSeaBySea_Percentage() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    Province_Border.this.drawDashedBorder_PercentageWidth_Full_Straight(oSB, Images.line_44, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), (100.0f - CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder) / 100.0f, nTranslateProvincePosX, new Color(0.9411765f, 0.7529412f, 0.15294118f, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f), CFG.COLOR_PROVINCE_SEABYSEA);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_ActiveLandBySea_Percentage() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(0.9411765f, 0.7529412f, 0.15294118f, CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f));
                    Province_Border.this.drawDashedBorder_PercentageWidth(oSB, Images.line_44, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), (100.0f - CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder) / 100.0f, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_MoveUnits() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(CFG.getColorStep(224, 250, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(206, 234, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(91, 4, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f * 0.6f + CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f * 0.4f * CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f));
                    Province_Border.this.drawStraightBorder(oSB, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_MoveUnits_Percentage() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    if (Province_Border.this.getIsCivilizationBorder()) {
                        Province_Border.this.drawStraightBorder_PercentageWidth_Full_Straight(oSB, CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f, nTranslateProvincePosX, new Color(CFG.getColorStep(224, 250, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(206, 234, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(91, 4, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f * 0.6f + CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f * 0.4f * CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f), CFG.COLOR_PROVINCE_DASHED);
                    }
                    else {
                        Province_Border.this.drawStraightBorder_PercentageWidth_Full_Dashed(oSB, CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f, nTranslateProvincePosX, new Color(CFG.getColorStep(224, 250, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(206, 234, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(91, 4, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f * 0.6f + CFG.game.getProvinceAnimation_Active_Data().getBorderAlpha() / 255.0f * 0.4f * CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f), CFG.COLOR_PROVINCE_DASHED);
                    }
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_MoveUnits_Sea() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(CFG.getColorStep(224, 250, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(206, 234, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(91, 4, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), 0.49019608f * CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f));
                    Province_Border.this.drawDashedBorder(oSB, Images.line_44, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_MoveUnits_Percentage_LandBySea() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    oSB.setColor(new Color(CFG.getColorStep(224, 250, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(206, 234, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(91, 4, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), 0.49019608f * CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f));
                    Province_Border.this.drawDashedBorder_PercentageWidth(oSB, Images.line_44, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f, nTranslateProvincePosX);
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void updateDrawProvinceBorder_MoveUnits_Percentage_Sea() {
        try {
            this.drawProvince_Border = new DrawProvince_Border() {
                @Override
                public void draw(final SpriteBatch oSB, final int nTranslateProvincePosX) {
                    Province_Border.this.drawDashedBorder_PercentageWidth_Full_SeaBySea(oSB, Images.line_44, CFG.game.getProvinceAnimation_Highlighted_Data().getLineOffset(), CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f, nTranslateProvincePosX, new Color(CFG.getColorStep(224, 250, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(206, 234, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), CFG.getColorStep(91, 4, CFG.game.getProvinceAnimation_Active_Data().getColorStepID(), 60), 0.49019608f * CFG.game.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0f));
                }
            };
        }
        catch (GdxRuntimeException ex) {}
    }
    
    protected final void drawStraightBorder(final SpriteBatch oSB, final int nTranslateProvincePosX) {
        for (int i = 0; i < this.iProvinceBorderLineSize; ++i) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), this.provinceBorderLine.get(i).getWidth(), ImageManager.getImage(Images.pix255_255_255).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(i).getAngle());
        }
    }
    
    protected final void drawStraightBorder_PercentageWidth(final SpriteBatch oSB, final float fPercent, final int nTranslateProvincePosX) {
        for (int lineWidth = (int)(this.iLineWidth * fPercent), i = 0, currentWidth = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; currentWidth += this.provinceBorderLine.get(i).getWidth(), ++i) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), (currentWidth + this.provinceBorderLine.get(i).getWidth() <= lineWidth) ? this.provinceBorderLine.get(i).getWidth() : (lineWidth - currentWidth), ImageManager.getImage(Images.pix255_255_255).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(i).getAngle());
        }
    }
    
    protected final void drawDashedBorder_PercentageWidth_Full_Straight(final SpriteBatch oSB, final int iImageID, int offsetX, final float fPercent, final int nTranslateProvincePosX, final Color activeColor, final Color oldColor) {
        final int lineWidth = (int)(this.iLineWidth * fPercent);
        int iBeginDraw_ID = 0;
        int currentWidth = 0;
        int i = 0;
        while (i < this.iProvinceBorderLineSize) {
            currentWidth += this.provinceBorderLine.get(i).getWidth();
            if (currentWidth >= lineWidth) {
                if (i > 0) {
                    iBeginDraw_ID = i - 1;
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        oSB.setColor(oldColor);
        while (iBeginDraw_ID < this.iProvinceBorderLineSize) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(iBeginDraw_ID).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(iBeginDraw_ID).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), this.provinceBorderLine.get(iBeginDraw_ID).getWidth(), ImageManager.getImage(Images.pix255_255_255).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(iBeginDraw_ID).getAngle());
            ++iBeginDraw_ID;
        }
        oSB.setColor(activeColor);
        for (currentWidth = 0, i = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; currentWidth += this.provinceBorderLine.get(i).getWidth(), ++i) {
            ImageManager.getImage(iImageID).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(iImageID).getHeight(), (currentWidth + this.provinceBorderLine.get(i).getWidth() <= lineWidth) ? this.provinceBorderLine.get(i).getWidth() : (lineWidth - currentWidth), ImageManager.getImage(iImageID).getHeight() * CFG.PROVINCE_BORDER_DASHED_THICKNESS, this.provinceBorderLine.get(i).getAngle(), offsetX);
            offsetX += this.provinceBorderLine.get(i).getWidth();
        }
    }
    
    protected final void drawStraightBorder_PercentageWidth_Full_Straight(final SpriteBatch oSB, final float fPercent, final int nTranslateProvincePosX, final Color activeColor, final Color oldColor) {
        final int lineWidth = (int)(this.iLineWidth * fPercent);
        int iBeginDraw_ID = 0;
        int currentWidth = 0;
        int i = 0;
        while (i < this.iProvinceBorderLineSize) {
            currentWidth += this.provinceBorderLine.get(i).getWidth();
            if (currentWidth >= lineWidth) {
                if (i > 0) {
                    iBeginDraw_ID = i - 1;
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        oSB.setColor(oldColor);
        while (iBeginDraw_ID < this.iProvinceBorderLineSize) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(iBeginDraw_ID).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(iBeginDraw_ID).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), this.provinceBorderLine.get(iBeginDraw_ID).getWidth(), ImageManager.getImage(Images.pix255_255_255).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(iBeginDraw_ID).getAngle());
            ++iBeginDraw_ID;
        }
        oSB.setColor(activeColor);
        for (currentWidth = 0, i = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; currentWidth += this.provinceBorderLine.get(i).getWidth(), ++i) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), (currentWidth + this.provinceBorderLine.get(i).getWidth() <= lineWidth) ? this.provinceBorderLine.get(i).getWidth() : (lineWidth - currentWidth), ImageManager.getImage(Images.pix255_255_255).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(i).getAngle());
        }
    }
    
    protected final void drawDashedBorder_PercentageWidth_Full_Straight(final SpriteBatch oSB, final float fPercent, final int nTranslateProvincePosX, final Color activeColor, final Color oldColor, final int nImageIDActive, final int nImageIDOld) {
        final int lineWidth = (int)(this.iLineWidth * fPercent);
        int iBeginDraw_ID = 0;
        int currentWidth = 0;
        int offsetX = 0;
        int i = 0;
        while (i < this.iProvinceBorderLineSize) {
            currentWidth += this.provinceBorderLine.get(i).getWidth();
            if (currentWidth >= lineWidth) {
                if (i > 0) {
                    iBeginDraw_ID = i - 1;
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        oSB.setColor(oldColor);
        while (iBeginDraw_ID < this.iProvinceBorderLineSize) {
            ImageManager.getImage(nImageIDActive).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(iBeginDraw_ID).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(iBeginDraw_ID).getPosY() - ImageManager.getImage(nImageIDActive).getHeight(), this.provinceBorderLine.get(iBeginDraw_ID).getWidth(), ImageManager.getImage(nImageIDActive).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(iBeginDraw_ID).getAngle());
            ++iBeginDraw_ID;
        }
        oSB.setColor(activeColor);
        for (currentWidth = 0, i = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth && i < iBeginDraw_ID; currentWidth += this.provinceBorderLine.get(i).getWidth(), offsetX += this.provinceBorderLine.get(i).getWidth(), ++i) {
            ImageManager.getImage(nImageIDOld).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(nImageIDOld).getHeight(), (currentWidth + this.provinceBorderLine.get(i).getWidth() <= lineWidth) ? this.provinceBorderLine.get(i).getWidth() : (lineWidth - currentWidth), ImageManager.getImage(nImageIDOld).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(i).getAngle(), offsetX);
        }
    }
    
    protected final void drawStraightBorder_PercentageWidth_Full_Dashed(final SpriteBatch oSB, final float fPercent, final int nTranslateProvincePosX, final Color activeColor, final Color oldColor) {
        final int lineWidth = (int)(this.iLineWidth * fPercent);
        int iBeginDraw_ID = 0;
        int currentWidth = 0;
        int i = 0;
        while (i < this.iProvinceBorderLineSize) {
            currentWidth += this.provinceBorderLine.get(i).getWidth();
            if (currentWidth >= lineWidth) {
                if (i > 0) {
                    iBeginDraw_ID = i - 1;
                    currentWidth -= this.provinceBorderLine.get(i).getWidth();
                    currentWidth -= this.provinceBorderLine.get(i - 1).getWidth();
                    break;
                }
                currentWidth = 0;
                break;
            }
            else {
                ++i;
            }
        }
        oSB.setColor(oldColor);
        while (iBeginDraw_ID < this.iProvinceBorderLineSize) {
            ImageManager.getImage(this.getDashedImage()).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(iBeginDraw_ID).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(iBeginDraw_ID).getPosY() - ImageManager.getImage(this.getDashedImage()).getHeight(), this.provinceBorderLine.get(iBeginDraw_ID).getWidth(), ImageManager.getImage(this.getDashedImage()).getHeight() * CFG.PROVINCE_BORDER_DASHED_THICKNESS, this.provinceBorderLine.get(iBeginDraw_ID).getAngle(), currentWidth);
            currentWidth += this.provinceBorderLine.get(iBeginDraw_ID).getWidth();
            ++iBeginDraw_ID;
        }
        oSB.setColor(activeColor);
        for (currentWidth = 0, i = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; currentWidth += this.provinceBorderLine.get(i).getWidth(), ++i) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), (currentWidth + this.provinceBorderLine.get(i).getWidth() <= lineWidth) ? this.provinceBorderLine.get(i).getWidth() : (lineWidth - currentWidth), ImageManager.getImage(Images.pix255_255_255).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(i).getAngle());
        }
    }
    
    protected final int getDashedImage() {
        return Images.line_32;
    }
    
    protected final void drawInnerBorder(final SpriteBatch oSB, final int nTranslateProvincePosX) {
        this.drawDashedBorder(oSB, this.getDashedImage(), 0, nTranslateProvincePosX);
    }
    
    protected final void drawDashedBorder(final SpriteBatch oSB, final int iImageID, int offsetX, final int nTranslateProvincePosX) {
        for (int i = 0; i < this.iProvinceBorderLineSize; ++i) {
            ImageManager.getImage(iImageID).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(iImageID).getHeight(), this.provinceBorderLine.get(i).getWidth(), ImageManager.getImage(iImageID).getHeight() * CFG.PROVINCE_BORDER_DASHED_THICKNESS, this.provinceBorderLine.get(i).getAngle(), offsetX);
            offsetX += this.provinceBorderLine.get(i).getWidth();
        }
    }
    
    protected final void drawDashedBorder_PercentageWidth(final SpriteBatch oSB, final int iImageID, int offsetX, final float fPercent, final int nTranslateProvincePosX) {
        for (int lineWidth = (int)(this.iLineWidth * fPercent), i = 0, currentWidth = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; currentWidth += this.provinceBorderLine.get(i).getWidth(), ++i) {
            ImageManager.getImage(iImageID).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(iImageID).getHeight(), (currentWidth + this.provinceBorderLine.get(i).getWidth() <= lineWidth) ? this.provinceBorderLine.get(i).getWidth() : (lineWidth - currentWidth), ImageManager.getImage(iImageID).getHeight() * CFG.PROVINCE_BORDER_DASHED_THICKNESS, this.provinceBorderLine.get(i).getAngle(), offsetX);
            offsetX += this.provinceBorderLine.get(i).getWidth();
        }
    }
    
    protected final void drawDashedBorder_PercentageWidth_Full_SeaBySea(final SpriteBatch oSB, final int iImageID, int offsetX, final float fPercent, final int nTranslateProvincePosX, final Color activeColor) {
        final int lineWidth = (int)(this.iLineWidth * fPercent);
        int iBeginDraw_ID = 0;
        int currentWidth = 0;
        int i = 0;
        while (i < this.iProvinceBorderLineSize) {
            currentWidth += this.provinceBorderLine.get(i).getWidth();
            if (currentWidth >= lineWidth) {
                if (i > 0) {
                    iBeginDraw_ID = i - 1;
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        oSB.setColor(CFG.COLOR_PROVINCE_SEABYSEA);
        while (iBeginDraw_ID < this.iProvinceBorderLineSize) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(iBeginDraw_ID).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(iBeginDraw_ID).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), this.provinceBorderLine.get(iBeginDraw_ID).getWidth(), ImageManager.getImage(Images.pix255_255_255).getHeight() * CFG.PROVINCE_BORDER_THICKNESS, this.provinceBorderLine.get(iBeginDraw_ID).getAngle());
            ++iBeginDraw_ID;
        }
        oSB.setColor(activeColor);
        for (currentWidth = 0, i = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; currentWidth += this.provinceBorderLine.get(i).getWidth(), ++i) {
            ImageManager.getImage(iImageID).draw(oSB, nTranslateProvincePosX + this.provinceBorderLine.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.provinceBorderLine.get(i).getPosY() - ImageManager.getImage(iImageID).getHeight(), (currentWidth + this.provinceBorderLine.get(i).getWidth() <= lineWidth) ? this.provinceBorderLine.get(i).getWidth() : (lineWidth - currentWidth), ImageManager.getImage(iImageID).getHeight() * CFG.PROVINCE_BORDER_DASHED_THICKNESS, this.provinceBorderLine.get(i).getAngle(), offsetX);
            offsetX += this.provinceBorderLine.get(i).getWidth();
        }
    }
    
    protected final int getWithProvinceID() {
        return this.withProvinceID;
    }
    
    protected final boolean getIsWastelandBorder() {
        return this.wastelandBorder;
    }
    
    protected final boolean getIsCivilizationBorder() {
        return this.civilizationBorder;
    }
    
    protected final void setIsCivilizationBorder(final boolean civilizationBorder, final int iProvinceID) {
        this.civilizationBorder = civilizationBorder;
        this.updateDrawProvinceBorder(iProvinceID);
    }
    
    protected final void setIsCivilizationBorder_Just(final boolean civilizationBorder, final int iProvinceID) {
        this.civilizationBorder = civilizationBorder;
    }
    
    protected final void setIsCivilizationBorder_OwnerAnimation(final boolean civilizationBorder, final int iProvinceID) {
        this.updateDrawProvinceBorder_OwnerAnimation(civilizationBorder, iProvinceID);
        this.civilizationBorder = civilizationBorder;
    }
    
    protected final void setIsWastelandBorder(final boolean wastelandBorder, final int iProvinceID) {
        this.wastelandBorder = wastelandBorder;
        this.updateDrawProvinceBorder(iProvinceID);
    }
    
    protected interface DrawProvince_Border
    {
        void draw(final SpriteBatch p0, final int p1);
    }
}
