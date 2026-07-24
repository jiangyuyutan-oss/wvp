// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.graphics.Color;

class Graph extends MenuElement
{
    protected static final Color GRAPH_BG_COLOR;
    protected static final Color GRAPH_BORDERS_COLOR;
    protected static final Color GRAPH_LINES_COLOR;
    protected static final Color GRAPH_LINES_DESC;
    protected static final Color TEXT_COLOR;
    protected static final Color DATA_COLOR;
    protected static float POINTS_TEXT_SCALE;
    protected List<GraphData> lData;
    private int iDataSize;
    private List<Integer> lSortedData;
    private List<Integer> lPointsPosX;
    private int iPointsPosXSize;
    private int iMaxSize;
    private int iFixPosY;
    private int iHoveredID;
    private int iZeroPosY;
    private int iMinPoint;
    private int iMinTextWidth;
    private int iWorstCivID;
    private int iMaxPoint;
    private int iMaxTextWidth;
    private int iBestCivID;
    private float fAvaragePoint;
    private int iAvaragePosY;
    private byte bDecimal;
    private boolean lessThanTen;
    private int iDescOfTurnID;
    private int iWorstDescDataID;
    private int iWorstDescDataTextWidth;
    private int iBestDescDataID;
    private int iBestDescDataTextWidth;
    private String sTextX;
    private String sTextX2;
    private String sTextY;
    private int iWidthTextX;
    private int iWidthTextX2;
    private int iWidthTextY;
    private static final int ANIMATION_TIME = 950;
    private long lTime;
    private static final int AUTO_MOVE_TURN_TIME = 1450;
    private long lAuto_Move_Turn_Time;
    private boolean moveable;
    private int iButtonsPosY;
    private int iActiveButtonID;
    
    protected static final int getGraphButtonWidth() {
        return CFG.BUTTON_WIDTH / 2;
    }
    
    protected static final int getGraphButtonHeight() {
        return CFG.BUTTON_HEIGHT / 2;
    }
    
    protected Graph(final String sTextX, final String sTextY, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean visible, final List<Integer> nCivs, final int nLoadSize) {
        this.iMaxSize = 0;
        this.iHoveredID = -1;
        this.bDecimal = 0;
        this.lessThanTen = false;
        this.iDescOfTurnID = 0;
        this.lTime = 0L;
        this.lAuto_Move_Turn_Time = 0L;
        this.moveable = false;
        this.iButtonsPosY = 0;
        this.iActiveButtonID = -1;
        this.sTextX = sTextX;
        this.sTextY = sTextY;
        CFG.fontMain.getData().setScale(0.7f);
        CFG.glyphLayout.setText(CFG.fontMain, sTextX);
        this.iWidthTextX = (int)CFG.glyphLayout.width;
        CFG.glyphLayout.setText(CFG.fontMain, sTextY);
        this.iWidthTextY = (int)CFG.glyphLayout.width;
        CFG.fontMain.getData().setScale(1.0f);
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
        this.setVisible(visible);
        this.lData = new ArrayList<GraphData>();
        this.lSortedData = new ArrayList<Integer>();
        this.lPointsPosX = new ArrayList<Integer>();
        this.iFixPosY = 0;
        this.typeOfElement = TypeOfElement.GRAPH;
        for (int i = 0; i < nCivs.size(); ++i) {
            this.addData(new GraphData(nCivs.get(i), new ArrayList<Integer>(), 0));
        }
        for (int i = 0; i < nLoadSize && i < this.lData.size(); ++i) {
            this.loadData(i);
        }
        this.iDataSize = this.lData.size();
    }
    
    @Override
    protected void updateHover(final int nPosX, final int nPosY, final int menuPosX, final int menuPosY) {
        for (int i = 0; i < this.iDataSize; ++i) {
            if (this.getPosX() + this.getWidth() - getGraphButtonWidth() + menuPosX <= nPosX && this.getPosX() + this.getWidth() + menuPosX >= nPosX && this.getButtonsPosY(i) + this.iButtonsPosY + menuPosY <= nPosY && this.getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY + menuPosY >= nPosY) {
                this.setHoveredID(this.lSortedData.get(i));
                return;
            }
        }
        this.setHoveredID(-1);
    }
    
    private final void setHoveredID(final int nHoveredID) {
        if (this.iHoveredID != nHoveredID) {
            this.iHoveredID = nHoveredID;
            this.buildElementHover();
        }
    }
    
    @Override
    protected void buildElementHover() {
        if (this.iHoveredID >= 0) {
            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
            if (this.lData.get(this.iHoveredID).getCivID() < 0) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.randomCivilizationFlag));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Undiscovered"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }
            else {
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.lData.get(this.iHoveredID).getCivID()));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.lData.get(this.iHoveredID).getCivID()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }
            this.menuElementHover = new MenuElement_Hover_v2(nElements);
        }
        else {
            MenuElement_Hover_v2.resetAnimation_2();
            this.menuElementHover = null;
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (this.lAuto_Move_Turn_Time + 1450L < System.currentTimeMillis()) {
            this.incrementTurnDescInfo();
        }
        oSB.setColor(Graph.GRAPH_BG_COLOR);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + iTranslateX, this.getPosY() + iTranslateY, this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2, this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2);
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextRotated(oSB, this.sTextY, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 + this.iWidthTextY / 2 + iTranslateY, Graph.TEXT_COLOR, 90.0f);
        CFG.drawText(oSB, this.sTextX, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + (this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) / 2 - (int)((this.iWidthTextX + this.iWidthTextX2) * 0.7f / 2.0f) + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.7f) + iTranslateY, Graph.TEXT_COLOR);
        CFG.drawText(oSB, this.sTextX2, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + (this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) / 2 - (int)((this.iWidthTextX + this.iWidthTextX2) * 0.7f / 2.0f) + (int)(this.iWidthTextX * 0.7f) + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.7f) + iTranslateY, CFG.COLOR_TEXT_OPTIONS_NS_HOVER);
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(Graph.GRAPH_LINES_DESC);
        ImageManager.getImage(Images.line_33).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + iTranslateX, this.getPosY() - this.iFixPosY + this.iAvaragePosY + iTranslateY, this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2);
        oSB.setColor(Graph.GRAPH_LINES_COLOR);
        try {
            ImageManager.getImage(Images.line_44).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + 1 + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f) + iTranslateY, this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 - 1);
            ImageManager.getImage(Images.line_44).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + 1 + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f) + iTranslateY, this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 - 1);
            oSB.setColor(Graph.GRAPH_LINES_DESC);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + this.lPointsPosX.get(this.iDescOfTurnID) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f) + iTranslateY, 1, -(int)((this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f));
        }
        catch (ArithmeticException ex3) {}
        if (this.getMinPoint() < 0 && this.iMaxPoint > 0) {
            oSB.setColor(Graph.GRAPH_LINES_COLOR);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + 1 + iTranslateX, this.getPosY() - this.iFixPosY + this.iZeroPosY + iTranslateY, this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 - 1);
            oSB.setColor(Graph.GRAPH_BORDERS_COLOR);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + 1 + iTranslateX, this.getPosY() - 1 - this.iFixPosY + this.iZeroPosY + iTranslateY, CFG.PADDING - 1);
            CFG.fontMain.getData().setScale(Graph.POINTS_TEXT_SCALE);
            CFG.drawText(oSB, "0", this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) + iTranslateX, this.getPosY() - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - this.iFixPosY + this.iZeroPosY - 1 + iTranslateY, Graph.DATA_COLOR);
            CFG.fontMain.getData().setScale(1.0f);
        }
        if (this.lTime + 950L > System.currentTimeMillis()) {
            final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)(int)(this.getGraphWidth() * ((System.currentTimeMillis() - this.lTime) / 950.0f)), (float)(-this.getHeight()));
            oSB.flush();
            ScissorStack.pushScissors(clipBounds);
            this.drawGraphData(oSB, iTranslateX, iTranslateY);
            CFG.setRender_3(true);
            try {
                oSB.flush();
                ScissorStack.popScissors();
            }
            catch (IllegalStateException ex4) {}
        }
        else {
            this.drawGraphData(oSB, iTranslateX, iTranslateY);
        }
        try {
            for (int i = 0; i < this.iDataSize; ++i) {
                if (this.lData.get(i).getDrawData() && this.iDescOfTurnID >= this.lData.get(i).getBeginTurnID() && this.iDescOfTurnID < this.lData.get(i).getBeginTurnID() + this.lData.get(i).getPointsSize()) {
                    try {
                        oSB.setColor(new Color(CFG.game.getCiv(this.lData.get(i).getCivID()).getR() / 255.0f, CFG.game.getCiv(this.lData.get(i).getCivID()).getG() / 255.0f, CFG.game.getCiv(this.lData.get(i).getCivID()).getB() / 255.0f, 0.75f));
                    }
                    catch (IndexOutOfBoundsException ex) {
                        oSB.setColor(new Color(0.05882353f, 0.05882353f, 0.05882353f, 0.75f));
                    }
                    ImageManager.getImage(Images.circle_55).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + this.lPointsPosX.get(this.iDescOfTurnID) - ImageManager.getImage(Images.circle_55).getWidth() / 2 + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(i).getPointY(this.iDescOfTurnID - this.lData.get(i).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - ImageManager.getImage(Images.circle_55).getHeight() / 2) + iTranslateY);
                }
            }
        }
        catch (ArithmeticException ex5) {}
        oSB.setColor(Graph.GRAPH_BORDERS_COLOR);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + iTranslateX, this.getPosY() + 1 + iTranslateY, CFG.PADDING - 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + iTranslateX, this.getPosY() - 1 - this.iFixPosY + this.iAvaragePosY + iTranslateY, CFG.PADDING - 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getGraphWidth() - 1 + iTranslateX, this.getPosY() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - CFG.PADDING + 1 + iTranslateY, 1, CFG.PADDING - 1);
        CFG.fontMain.getData().setScale(Graph.POINTS_TEXT_SCALE);
        CFG.drawText(oSB, "" + this.getMinPoint(), this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) + iTranslateX, this.getPosY() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) + iTranslateY, Graph.DATA_COLOR);
        CFG.drawText(oSB, "" + this.iMaxPoint, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) + iTranslateX, this.getPosY() + 1 + (int)(2.0f * CFG.GUI_SCALE) + iTranslateY, Graph.DATA_COLOR);
        CFG.drawText(oSB, (this.bDecimal == 0) ? ("" + (int)this.fAvaragePoint) : ("" + (int)this.fAvaragePoint + "." + (this.lessThanTen ? ("0" + this.bDecimal) : Byte.valueOf(this.bDecimal))), this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) + iTranslateX, this.getPosY() - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - this.iFixPosY + this.iAvaragePosY - 1 + iTranslateY, Graph.DATA_COLOR);
        oSB.setColor(Color.WHITE);
        try {
            if (-this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f < (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) + CFG.PADDING * 2) {
                CFG.drawText(oSB, "" + this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID()), this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) - this.iBestDescDataTextWidth + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE)) + iTranslateY, Graph.DATA_COLOR);
                if ((int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) < CFG.CIV_FLAG_HEIGHT) {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iBestDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) - CFG.game.getCiv(this.lData.get(this.iBestDescDataID).getCivID()).getFlag().getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) - CFG.CIV_FLAG_HEIGHT) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                }
                else {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iBestDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY);
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY);
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY);
                }
            }
            else {
                CFG.drawText(oSB, "" + this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID()), this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) - this.iBestDescDataTextWidth + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE)) + iTranslateY, Graph.DATA_COLOR);
                if ((int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) < CFG.CIV_FLAG_HEIGHT) {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iBestDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - CFG.game.getCiv(this.lData.get(this.iBestDescDataID).getCivID()).getFlag().getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - CFG.CIV_FLAG_HEIGHT) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                }
                else {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iBestDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - CFG.game.getCiv(this.lData.get(this.iBestDescDataID).getCivID()).getFlag().getHeight() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iBestDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY);
                }
            }
            if (-this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f > this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - CFG.PADDING * 2) {
                CFG.drawText(oSB, "" + this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID()), this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) - this.iWorstDescDataTextWidth + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE)) + iTranslateY, Graph.DATA_COLOR);
                if ((int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) < CFG.CIV_FLAG_HEIGHT) {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - CFG.CIV_FLAG_HEIGHT) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                }
                else {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().getHeight() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY);
                }
            }
            else {
                CFG.drawText(oSB, "" + this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID()), this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) - this.iWorstDescDataTextWidth + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE)) + iTranslateY, Graph.DATA_COLOR);
                if ((int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) < CFG.CIV_FLAG_HEIGHT) {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) - CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight()) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)) + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) - CFG.CIV_FLAG_HEIGHT) + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                }
                else {
                    try {
                        CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - CFG.game.getCiv(this.lData.get(this.iWorstDescDataID).getCivID()).getFlag().getHeight() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    }
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getGraphWidth() - (int)(2.0f * CFG.GUI_SCALE) * 2 - this.iWorstDescDataTextWidth - CFG.CIV_FLAG_WIDTH + iTranslateX, (int)(this.getPosY() - this.iFixPosY + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2)) * (100.0f * this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID())) / (this.iMaxPoint - this.getMinPoint()) / 100.0f + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2) + iTranslateY);
                }
            }
        }
        catch (ArithmeticException ex6) {}
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(Color.WHITE);
        if ((int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) < CFG.CIV_FLAG_HEIGHT) {
            if (this.iMinPoint <= 0) {
                try {
                    CFG.game.getCiv(this.iWorstCivID).getFlag().draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMinTextWidth + iTranslateX, this.getPosY() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - CFG.game.getCiv(this.iWorstCivID).getFlag().getHeight() + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                }
                catch (IndexOutOfBoundsException ex2) {
                    ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMinTextWidth + iTranslateX, this.getPosY() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
                }
                ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMinTextWidth + iTranslateX, this.getPosY() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) - CFG.CIV_FLAG_HEIGHT + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
            }
            try {
                CFG.game.getCiv(this.iBestCivID).getFlag().draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMaxTextWidth + iTranslateX, this.getPosY() + 1 + (int)(2.0f * CFG.GUI_SCALE) - CFG.game.getCiv(this.iBestCivID).getFlag().getHeight() + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
            }
            catch (IndexOutOfBoundsException ex2) {
                ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMaxTextWidth + iTranslateX, this.getPosY() + 1 + (int)(2.0f * CFG.GUI_SCALE) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
            }
            ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMaxTextWidth + iTranslateX, this.getPosY() + 1 + (int)(2.0f * CFG.GUI_SCALE) - CFG.CIV_FLAG_HEIGHT + iTranslateY, (int)Math.ceil(CFG.CIV_FLAG_WIDTH * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)), (int)Math.ceil(CFG.CIV_FLAG_HEIGHT * (CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE / CFG.CIV_FLAG_HEIGHT)));
        }
        else {
            if (this.iMinPoint <= 0) {
                try {
                    CFG.game.getCiv(this.iWorstCivID).getFlag().draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMinTextWidth + iTranslateX, this.getPosY() - CFG.game.getCiv(this.iWorstCivID).getFlag().getHeight() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                }
                catch (IndexOutOfBoundsException ex2) {
                    ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMinTextWidth + iTranslateX, this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                }
                ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMinTextWidth + iTranslateX, this.getPosY() + this.getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) - (int)(2.0f * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
            }
            try {
                CFG.game.getCiv(this.iBestCivID).getFlag().draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMaxTextWidth + iTranslateX, this.getPosY() - CFG.game.getCiv(this.iBestCivID).getFlag().getHeight() + 1 + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
            }
            catch (IndexOutOfBoundsException ex2) {
                ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMaxTextWidth + iTranslateX, this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + 1 + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
            }
            ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + ((int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2) + 1 + (int)(2.0f * CFG.GUI_SCALE) * 2 + this.iMaxTextWidth + iTranslateX, this.getPosY() + 1 + (int)(2.0f * CFG.GUI_SCALE) + (int)(CFG.TEXT_HEIGHT * Graph.POINTS_TEXT_SCALE) / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
        }
        oSB.setColor(Graph.GRAPH_BORDERS_COLOR);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + iTranslateX, this.getPosY() + iTranslateY, 1, this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 + CFG.PADDING);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 + iTranslateY, this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 + CFG.PADDING, 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getGraphWidth() - CFG.PADDING + iTranslateX, this.getPosY() + 1 + iTranslateY, CFG.PADDING);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() - 1 + this.getGraphWidth() + iTranslateX, this.getPosY() + 1 + iTranslateY, 1, CFG.PADDING - 1);
        if (this.iDescOfTurnID > 0 && this.iDescOfTurnID < this.iPointsPosXSize - 1) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + this.lPointsPosX.get(this.iDescOfTurnID) + iTranslateX, this.getPosY() + this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 3 + 1 + iTranslateY, 1, CFG.PADDING - 1);
        }
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)this.getWidth(), (float)(-(this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 + 2)));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        for (int j = 0; j < this.iDataSize; ++j) {
            if (this.lData.get(this.lSortedData.get(j)).getVisible()) {
                this.lData.get(this.lSortedData.get(j)).drawCivButton(oSB, this.getPosX() + this.getWidth() - getGraphButtonWidth() + iTranslateX, this.getPosY() + (getGraphButtonHeight() + CFG.PADDING) * j + this.iButtonsPosY + iTranslateY, this.iActiveButtonID == j);
            }
        }
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex7) {}
        oSB.setColor(Color.WHITE);
    }
    
    private final void drawGraphData(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY) {
        int i = 0;
        final int tempFixPosY = (this.getMinPoint() > 0) ? this.iFixPosY : this.iFixPosY;
        while (i < this.iDataSize) {
            if (this.lData.get(i).getDrawData()) {
                this.lData.get(i).draw(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + iTranslateX, this.getPosY() + iTranslateY, this.getGraphWidth(), this.getHeight(), this.lPointsPosX, i, (this.iActiveButtonID >= 0) ? (this.lSortedData.get(this.iActiveButtonID) == i) : (this.iHoveredID >= 0 && this.lSortedData.get(this.iHoveredID) == i), tempFixPosY);
            }
            else if (this.lData.get(i).getBackAnimation()) {
                if (this.lData.get(i).getTime() + 750L <= System.currentTimeMillis()) {
                    this.lData.get(i).setBackAnimation(false);
                }
                else {
                    this.lData.get(i).drawAnimation(oSB, this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2 + iTranslateX, this.getPosY() + iTranslateY, this.getGraphWidth(), this.getHeight(), this.lPointsPosX, i, this.iActiveButtonID == this.lSortedData.get(i) || this.iHoveredID == this.lSortedData.get(i), tempFixPosY);
                }
            }
            ++i;
        }
    }
    
    @Override
    protected final void setData(final List<GraphData> nData) {
        this.lData.clear();
        for (int i = 0; i < nData.size(); ++i) {
            this.lData.add(nData.get(i));
        }
        this.iDataSize = this.lData.size();
        this.buildGraph();
    }
    
    @Override
    protected final void addData(final GraphData nData) {
        for (int i = 0; i < this.iDataSize; ++i) {
            if (this.lData.get(i).getCivID() == nData.getCivID()) {
                return;
            }
        }
        this.lData.add(nData);
        this.iDataSize = this.lData.size();
        this.updateMoveable();
        this.buildGraph();
        this.sortCivsByLastPoint();
    }
    
    @Override
    protected final void removeData(final int iCivID) {
        if (this.iDataSize > 1) {
            for (int i = 0; i < this.iDataSize; ++i) {
                if (this.lData.get(i).getCivID() == iCivID) {
                    this.lData.remove(i);
                    this.iDataSize = this.lData.size();
                    this.updateMoveable();
                    this.buildGraph();
                    this.updateButtonsInView();
                    return;
                }
            }
        }
        this.sortCivsByLastPoint();
    }
    
    @Override
    protected void setMin(final int nCivID) {
        int i = 0;
        while (i < this.lData.size()) {
            if (this.lData.get(i).getCivID() == nCivID) {
                this.lData.get(i).setDrawData(!this.lData.get(i).getDrawData());
                if (this.lData.get(i).getDrawData()) {
                    this.loadData(i);
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
    }
    
    protected void loadData(final int i) {
        int nStartTurnID = -1;
        for (int j = 0, jSize = CFG.timelapseManager.timelapseStatsGD.lProvinces.size(); j < jSize; ++j) {
            if (CFG.timelapseManager.timelapseStatsGD.lProvinces.get(j).size() > this.lData.get(i).getCivID()) {
                nStartTurnID = j;
                break;
            }
        }
        final List<Integer> tempPoints = new ArrayList<Integer>();
        if (nStartTurnID >= 0) {
            for (int k = nStartTurnID, jSize2 = CFG.timelapseManager.timelapseStatsGD.lProvinces.size(); k < jSize2; ++k) {
                tempPoints.add(CFG.timelapseManager.timelapseStatsGD.lProvinces.get(k).get(this.lData.get(i).getCivID()));
            }
        }
        if (tempPoints.size() > 0) {
            this.lData.set(i, new GraphData(this.lData.get(i).getCivID(), tempPoints, nStartTurnID));
            this.lData.get(i).setDrawData(true);
            this.updateMoveable();
            this.buildGraph();
        }
    }
    
    private final void sortCivsByLastPoint() {
        this.lSortedData.clear();
        for (int i = 0; i < this.iDataSize; ++i) {
            this.lSortedData.add(i);
        }
    }
    
    private final int getDataLastPoint(final int id) {
        try {
            return this.lData.get(id).getPointY(this.iPointsPosXSize - 1 - this.lData.get(id).getBeginTurnID());
        }
        catch (IndexOutOfBoundsException ex) {
            return 0;
        }
    }
    
    @Override
    protected void updateSlider(final int nPosX) {
        this.updateMoveTurnTime();
        if (CFG.menuManager.getGraphButtonMode2()) {
            this.actionUp(nPosX);
        }
        else {
            if (nPosX < this.getPosX()) {
                this.iDescOfTurnID = 0;
                this.updateDescInfo();
                return;
            }
            if (nPosX > this.getPosX() + this.getGraphWidth()) {
                this.iDescOfTurnID = this.iPointsPosXSize - 1;
                this.updateDescInfo();
                return;
            }
            final float tempWidth = (this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2) / (float)(this.iPointsPosXSize - 1);
            float tempX = (float)(this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING * 2);
            for (int i = 0; i < this.iPointsPosXSize; ++i) {
                if (i == 0) {
                    tempX += tempWidth / 2.0f;
                }
                else {
                    tempX += tempWidth;
                }
                if (nPosX <= tempX) {
                    this.iDescOfTurnID = i;
                    this.updateDescInfo();
                    return;
                }
            }
        }
    }
    
    protected final void updateDescInfo() {
        int tempBestResult = this.getMinPoint();
        int tempWorstResult = this.iMaxPoint;
        for (int i = 0; i < this.iDataSize; ++i) {
            if (this.lData.get(i).getDrawData() && this.iDescOfTurnID >= this.lData.get(i).getBeginTurnID() && this.iDescOfTurnID < this.lData.get(i).getBeginTurnID() + this.lData.get(i).getPointsSize()) {
                if (this.lData.get(i).getPointY(this.iDescOfTurnID - this.lData.get(i).getBeginTurnID()) > tempBestResult) {
                    tempBestResult = this.lData.get(i).getPointY(this.iDescOfTurnID - this.lData.get(i).getBeginTurnID());
                    this.iBestDescDataID = i;
                }
                if (this.lData.get(i).getPointY(this.iDescOfTurnID - this.lData.get(i).getBeginTurnID()) <= tempWorstResult) {
                    tempWorstResult = this.lData.get(i).getPointY(this.iDescOfTurnID - this.lData.get(i).getBeginTurnID());
                    this.iWorstDescDataID = i;
                }
            }
        }
        CFG.fontMain.getData().setScale(Graph.POINTS_TEXT_SCALE);
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.lData.get(this.iWorstDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iWorstDescDataID).getBeginTurnID()));
        this.iWorstDescDataTextWidth = (int)CFG.glyphLayout.width;
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.lData.get(this.iBestDescDataID).getPointY(this.iDescOfTurnID - this.lData.get(this.iBestDescDataID).getBeginTurnID()));
        this.iBestDescDataTextWidth = (int)CFG.glyphLayout.width;
        CFG.fontMain.getData().setScale(1.0f);
        int tempRealTurnID = 1;
        if (this.iPointsPosXSize < Game_Calendar.TURN_ID) {
            tempRealTurnID = Game_Calendar.TURN_ID - this.iPointsPosXSize - 1 + (this.iDescOfTurnID + 1);
        }
        else {
            tempRealTurnID = this.iDescOfTurnID + 1;
        }
        this.sTextX = Game_Calendar.getDate_ByTurnID(tempRealTurnID);
        this.sTextX2 = " [" + CFG.langManager.get("Turn") + ": " + tempRealTurnID + "]";
        CFG.glyphLayout.setText(CFG.fontMain, this.sTextX);
        this.iWidthTextX = (int)CFG.glyphLayout.width;
        CFG.glyphLayout.setText(CFG.fontMain, this.sTextX2);
        this.iWidthTextX2 = (int)CFG.glyphLayout.width;
        this.updateMoveTurnTime();
        CFG.setRender_3(true);
    }
    
    protected final void buildGraph() {
        final int pointY = this.lData.get(0).getPointY(0);
        this.iMaxPoint = pointY;
        this.iMinPoint = pointY;
        this.fAvaragePoint = 0.0f;
        final int civID = this.lData.get(0).getCivID();
        this.iWorstCivID = civID;
        this.iBestCivID = civID;
        int tempAvarageSize = 0;
        this.iMaxSize = 0;
        for (int i = 0; i < this.iDataSize; ++i) {
            if (this.lData.get(i).getDrawData()) {
                float tempAverage = 0.0f;
                for (int j = 0; j < this.lData.get(i).getPointsSize(); ++j) {
                    if (this.lData.get(i).getPointY(j) > this.iMaxPoint) {
                        this.iMaxPoint = this.lData.get(i).getPointY(j);
                        this.iBestCivID = this.lData.get(i).getCivID();
                    }
                    if (this.lData.get(i).getPointY(j) <= this.iMinPoint) {
                        this.iMinPoint = this.lData.get(i).getPointY(j);
                        this.iWorstCivID = this.lData.get(i).getCivID();
                    }
                    tempAverage += this.lData.get(i).getPointY(j);
                }
                this.fAvaragePoint += tempAverage / this.lData.get(i).getPointsSize();
                ++tempAvarageSize;
                if (this.iMaxSize < this.lData.get(i).getPointsSize() + this.lData.get(i).getBeginTurnID()) {
                    this.iMaxSize = this.lData.get(i).getPointsSize() + this.lData.get(i).getBeginTurnID();
                }
            }
            else {
                for (int k = 0; k < this.lData.get(i).getPointsSize(); ++k) {
                    if (this.lData.get(i).getPointY(k) > this.iMaxPoint) {
                        this.iMaxPoint = this.lData.get(i).getPointY(k);
                        this.iBestCivID = this.lData.get(i).getCivID();
                    }
                    if (this.lData.get(i).getPointY(k) <= this.iMinPoint) {
                        this.iMinPoint = this.lData.get(i).getPointY(k);
                        this.iWorstCivID = this.lData.get(i).getCivID();
                    }
                }
                if (this.iMaxSize < this.lData.get(i).getPointsSize() + this.lData.get(i).getBeginTurnID()) {
                    this.iMaxSize = this.lData.get(i).getPointsSize() + this.lData.get(i).getBeginTurnID();
                }
            }
        }
        this.fAvaragePoint /= tempAvarageSize;
        try {
            if (this.iMinPoint < 0) {
                this.iFixPosY = -(int)((this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2) * (100.0f * this.getMinPoint()) / (this.iMaxPoint - this.getMinPoint()) / 100.0f);
                this.iZeroPosY = (int)(this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 - (this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2) * 0.0f / (this.iMaxPoint - this.getMinPoint()) / 100.0f);
            }
            else if (this.iMinPoint > 0) {
                this.iFixPosY = (int)(this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 - (this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2) * (100.0f * this.getMinPoint()) / (this.iMaxPoint - this.getMinPoint()) / 100.0f - (this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2));
            }
            else {
                this.iFixPosY = 0;
            }
        }
        catch (ArithmeticException ex) {
            this.iFixPosY = 0;
        }
        this.iAvaragePosY = (int)(this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2 - (this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2) * (100.0f * this.fAvaragePoint) / (this.iMaxPoint - this.getMinPoint()) / 100.0f);
        this.roundAverage();
        this.lPointsPosX.clear();
        this.lPointsPosX.add(0);
        for (int i = 1; i < this.iMaxSize - 1; ++i) {
            this.lPointsPosX.add((int)((this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2) * (100.0f * i) / (this.iMaxSize - 1) / 100.0f));
        }
        this.lPointsPosX.add(this.getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2);
        this.iPointsPosXSize = this.lPointsPosX.size();
        for (int i = 0; i < this.iDataSize; ++i) {
            this.lData.get(i).buildGraph(this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2, this.getMinPoint(), this.iMaxPoint, this.lPointsPosX);
        }
        CFG.fontMain.getData().setScale(Graph.POINTS_TEXT_SCALE);
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.iMinPoint);
        this.iMinTextWidth = (int)CFG.glyphLayout.width;
        CFG.glyphLayout.setText(CFG.fontMain, "" + this.iMaxPoint);
        this.iMaxTextWidth = (int)CFG.glyphLayout.width;
        CFG.fontMain.getData().setScale(1.0f);
        this.updateDescInfo();
    }
    
    private final void updateButtonsInView() {
        for (int i = 0; i < this.iDataSize; ++i) {
            if (this.getButtonsPosY(i) + this.iButtonsPosY >= 0 && this.getButtonsPosY(i) + this.iButtonsPosY <= this.getHeight()) {
                this.lData.get(this.lSortedData.get(i)).setVisible(true);
            }
            else if (this.getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY >= 0 && this.getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY <= this.getHeight()) {
                this.lData.get(this.lSortedData.get(i)).setVisible(true);
            }
            else {
                this.lData.get(this.lSortedData.get(i)).setVisible(false);
            }
        }
    }
    
    protected final void updateMoveable() {
        if (this.getButtonsHeight() > this.getHeight()) {
            this.moveable = true;
        }
        else {
            this.moveable = false;
            this.iButtonsPosY = 0;
        }
    }
    
    @Override
    protected final void setScrollPosY(int nPosY) {
        nPosY -= this.getPosY();
        for (int i = 0; i < this.iDataSize; ++i) {
            if (this.getButtonsPosY(i) + this.iButtonsPosY <= nPosY && this.getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY >= nPosY) {
                this.iActiveButtonID = i;
                Gdx.app.log("AoC", "" + this.iActiveButtonID);
                break;
            }
        }
    }
    
    private final void actionUp(int nPosY) {
        nPosY -= this.getPosY();
        if (this.iActiveButtonID >= 0 && this.getButtonsPosY(this.iActiveButtonID) + this.iButtonsPosY <= nPosY && this.getButtonsPosY(this.iActiveButtonID) + getGraphButtonHeight() + this.iButtonsPosY >= nPosY) {
            if (!this.lData.get(this.lSortedData.get(this.iActiveButtonID)).getDrawData()) {
                this.lData.get(this.lSortedData.get(this.iActiveButtonID)).setDrawData(!this.lData.get(this.lSortedData.get(this.iActiveButtonID)).getDrawData());
                if (this.lData.get(this.lSortedData.get(this.iActiveButtonID)).getDrawData()) {
                    this.loadData(this.lSortedData.get(this.iActiveButtonID));
                }
                this.buildGraph();
            }
            else {
                int numOfActiveDatas = 0;
                for (int j = 0; j < this.iDataSize; ++j) {
                    if (this.lData.get(j).getDrawData()) {
                        ++numOfActiveDatas;
                    }
                }
                if (numOfActiveDatas > 1) {
                    this.lData.get(this.lSortedData.get(this.iActiveButtonID)).setDrawData(!this.lData.get(this.lSortedData.get(this.iActiveButtonID)).getDrawData());
                    if (this.lData.get(this.lSortedData.get(this.iActiveButtonID)).getDrawData()) {
                        this.loadData(this.lSortedData.get(this.iActiveButtonID));
                    }
                    this.buildGraph();
                }
            }
        }
        this.iActiveButtonID = -1;
    }
    
    @Override
    protected int getCurrent() {
        return this.iButtonsPosY;
    }
    
    @Override
    protected void setCurrent(int nButtonsPosY) {
        if (nButtonsPosY >= 0) {
            nButtonsPosY = 0;
        }
        else if (nButtonsPosY <= -(this.getButtonsHeight() - (this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2))) {
            nButtonsPosY = -(this.getButtonsHeight() - (this.getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING * 2));
        }
        if (this.iButtonsPosY != nButtonsPosY) {
            this.iButtonsPosY = nButtonsPosY;
            this.updateButtonsInView();
            CFG.setRender_3(true);
        }
    }
    
    @Override
    protected boolean getMoveable() {
        return this.moveable;
    }
    
    private final int getButtonsPosY(final int i) {
        return getGraphButtonHeight() * i + CFG.PADDING * i;
    }
    
    private final int getButtonsHeight() {
        return getGraphButtonHeight() * this.iDataSize + CFG.PADDING * (this.iDataSize - 1);
    }
    
    private final void roundAverage() {
        if (this.fAvaragePoint - (int)this.fAvaragePoint != 0.0f) {
            this.bDecimal = (byte)Math.round((this.fAvaragePoint - (int)this.fAvaragePoint) * 100.0f);
            this.fAvaragePoint -= this.fAvaragePoint - (int)this.fAvaragePoint;
            this.lessThanTen = false;
            if (this.bDecimal % 10 == 0) {
                this.bDecimal /= 10;
            }
            else if (this.bDecimal < 10) {
                this.lessThanTen = true;
            }
        }
        else {
            this.bDecimal = 0;
        }
    }
    
    @Override
    protected void setVisible(final boolean isVisible) {
        if (isVisible) {
            if (this.iDescOfTurnID != 0) {
                this.updateSlider(0);
            }
            this.lTime = System.currentTimeMillis() - 1L;
            CFG.setRender_3(true);
            this.updateMoveTurnTime();
        }
        else {
            this.lTime = 0L;
            this.iButtonsPosY = 0;
        }
        super.setVisible(isVisible);
        this.setHoveredID(-1);
    }
    
    protected final int getGraphWidth() {
        return this.getWidth() - getGraphButtonWidth() - CFG.PADDING;
    }
    
    private final int getMinPoint() {
        return (this.iMinPoint > 0) ? 0 : this.iMinPoint;
    }
    
    private final void updateMoveTurnTime() {
        this.lAuto_Move_Turn_Time = System.currentTimeMillis();
    }
    
    private final void incrementTurnDescInfo() {
        ++this.iDescOfTurnID;
        if (this.iDescOfTurnID >= this.iMaxSize) {
            this.iDescOfTurnID = 0;
        }
        this.updateDescInfo();
        CFG.setRender_3(true);
    }
    
    @Override
    protected void setCheckboxState(final boolean checkboxState) {
        this.buildGraph();
        this.updateMoveable();
        this.updateButtonsInView();
    }
    
    static {
        GRAPH_BG_COLOR = new Color(0.04f, 0.02f, 0.03f, 0.4f);
        GRAPH_BORDERS_COLOR = new Color(0.95f, 0.95f, 0.95f, 0.75f);
        GRAPH_LINES_COLOR = new Color(0.9f, 0.9f, 0.9f, 0.125f);
        GRAPH_LINES_DESC = new Color(0.9f, 0.9f, 0.9f, 0.1f);
        TEXT_COLOR = new Color(0.9f, 0.9f, 0.9f, 1.0f);
        DATA_COLOR = new Color(0.8f, 0.8f, 0.8f, 1.0f);
        Graph.POINTS_TEXT_SCALE = 0.65f;
    }
}
