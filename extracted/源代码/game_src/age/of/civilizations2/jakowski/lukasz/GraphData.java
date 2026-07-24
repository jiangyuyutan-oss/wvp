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

class GraphData
{
    private static final float ALPHA_CIV_LINE = 0.8f;
    private int iCivID;
    private List<Integer> lPointsY;
    private int iPointsSize;
    private List<GraphLine> lGraphLines;
    private int iBeginTurnID;
    private boolean drawData;
    private boolean visible;
    private boolean backAnimation;
    protected static final int ANIMATION_TIME = 750;
    private long lTime;
    
    protected GraphData(final int iCivID, final List<Integer> nPointsY, final int iBeginTurnID) {
        this.iPointsSize = 0;
        this.drawData = true;
        this.visible = true;
        this.backAnimation = false;
        this.lTime = 0L;
        this.iCivID = iCivID;
        this.iPointsSize = nPointsY.size();
        this.lPointsY = new ArrayList<Integer>();
        this.lGraphLines = new ArrayList<GraphLine>();
        for (int i = 0; i < this.iPointsSize; ++i) {
            this.lPointsY.add(nPointsY.get(i));
        }
        this.iBeginTurnID = iBeginTurnID;
        this.drawData = false;
    }
    
    protected final void draw(final SpriteBatch oSB, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final List<Integer> nPointsPosX, final int id, final boolean active, final int iFixPosY) {
        if (this.lTime + 750L >= System.currentTimeMillis()) {
            this.drawAnimation(oSB, iPosX, iPosY, iWidth, iHeight, nPointsPosX, id, active, iFixPosY);
        }
        else {
            this.drawGraphData(oSB, iPosX, iPosY - iFixPosY, nPointsPosX, id, active);
        }
    }
    
    protected final void drawAnimation(final SpriteBatch oSB, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final List<Integer> nPointsPosX, final int id, final boolean active, final int iFixPosY) {
        Rectangle clipBounds;
        if (this.backAnimation) {
            clipBounds = new Rectangle((float)iPosX, (float)(CFG.GAME_HEIGHT - iPosY), (float)(iWidth - (int)(iWidth * ((System.currentTimeMillis() - this.lTime) / 750.0f))), (float)(-iHeight));
        }
        else {
            clipBounds = new Rectangle((float)iPosX, (float)(CFG.GAME_HEIGHT - iPosY), (float)(int)(iWidth * ((System.currentTimeMillis() - this.lTime) / 750.0f)), (float)(-iHeight));
        }
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        this.drawGraphData(oSB, iPosX, iPosY - iFixPosY, nPointsPosX, id, true);
        CFG.setRender_3(true);
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex) {}
    }
    
    private final void drawGraphData(final SpriteBatch oSB, final int iPosX, final int iPosY, final List<Integer> nPointsPosX, final int id, final boolean active) {
        try {
            oSB.setColor(new Color(CFG.game.getCiv(this.iCivID).getR() / 255.0f, CFG.game.getCiv(this.iCivID).getG() / 255.0f, CFG.game.getCiv(this.iCivID).getB() / 255.0f, active ? 1.0f : 0.8f));
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(new Color(0.05882353f, 0.05882353f, 0.05882353f, active ? 1.0f : 0.8f));
        }
        for (int i = 0; i < this.iPointsSize - 1; ++i) {
            this.lGraphLines.get(i).draw(oSB, iPosX + nPointsPosX.get(this.iBeginTurnID + i), iPosY, id);
        }
    }
    
    protected final void drawCivButton(final SpriteBatch oSB, final int iPosX, final int iPosY, final boolean active) {
        oSB.setColor(new Color(Graph.GRAPH_BG_COLOR.r, Graph.GRAPH_BG_COLOR.g, Graph.GRAPH_BG_COLOR.b, active ? (Graph.GRAPH_BG_COLOR.a * 2.0f) : (this.drawData ? Graph.GRAPH_BG_COLOR.a : (Graph.GRAPH_BG_COLOR.a / 4.0f))));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, iPosX, iPosY, Graph.getGraphButtonWidth(), Graph.getGraphButtonHeight());
        oSB.setColor(new Color(Graph.GRAPH_BORDERS_COLOR.r, Graph.GRAPH_BORDERS_COLOR.g, Graph.GRAPH_BORDERS_COLOR.b, this.drawData ? Graph.GRAPH_BORDERS_COLOR.a : 0.25f));
        try {
            oSB.setColor(new Color(CFG.game.getCiv(this.iCivID).getR() / 255.0f, CFG.game.getCiv(this.iCivID).getG() / 255.0f, CFG.game.getCiv(this.iCivID).getB() / 255.0f, this.drawData ? 0.8f : 0.4f));
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(new Color(0.05882353f, 0.05882353f, 0.05882353f, this.drawData ? 0.8f : 0.4f));
        }
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, iPosX, iPosY, CFG.CIV_COLOR_WIDTH, Graph.getGraphButtonHeight());
        oSB.setColor(this.drawData ? Color.WHITE : new Color(1.0f, 1.0f, 1.0f, 0.25f));
        try {
            CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, iPosX + Graph.getGraphButtonWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2, iPosY + Graph.getGraphButtonHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - CFG.game.getCiv(this.iCivID).getFlag().getHeight(), CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        }
        catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, iPosX + Graph.getGraphButtonWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2, iPosY + Graph.getGraphButtonHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - ImageManager.getImage(Images.randomCivilizationFlag).getHeight(), CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        }
        ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX + Graph.getGraphButtonWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2, iPosY + Graph.getGraphButtonHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2);
        oSB.setColor(Color.WHITE);
    }
    
    protected final void buildGraph(final int iHeight, final int nMinPoint, final int nMaxPoint, final List<Integer> nPointsPosX) {
        this.lGraphLines.clear();
        for (int i = 0; i < this.iPointsSize - 1; ++i) {
            this.lGraphLines.add(new GraphLine(nPointsPosX.get(this.iBeginTurnID + i), (int)(iHeight - iHeight * (100.0f * this.lPointsY.get(i)) / (nMaxPoint - nMinPoint) / 100.0f), nPointsPosX.get(this.iBeginTurnID + i + 1), (int)(iHeight - iHeight * (100.0f * this.lPointsY.get(i + 1)) / (nMaxPoint - nMinPoint) / 100.0f)));
        }
    }
    
    protected final int getPointY(final int i) {
        try {
            return this.lPointsY.get(i);
        }
        catch (IndexOutOfBoundsException ex) {
            return 0;
        }
    }
    
    protected final int getPointsSize() {
        return this.iPointsSize;
    }
    
    protected final int getCivID() {
        return this.iCivID;
    }
    
    protected final int getBeginTurnID() {
        return this.iBeginTurnID;
    }
    
    protected final boolean getDrawData() {
        return this.drawData;
    }
    
    protected final void setDrawData(final boolean drawData) {
        if (drawData != this.drawData) {
            if (this.lTime > System.currentTimeMillis() - 750L && (this.drawData || this.backAnimation)) {
                this.lTime = System.currentTimeMillis() - (750L - (System.currentTimeMillis() - this.lTime));
            }
            else {
                this.lTime = System.currentTimeMillis();
            }
            CFG.setRender_3(true);
            this.backAnimation = !drawData;
        }
        this.drawData = drawData;
    }
    
    protected final boolean getVisible() {
        return this.visible;
    }
    
    protected final void setVisible(final boolean visible) {
        this.visible = visible;
    }
    
    protected final boolean getBackAnimation() {
        return this.backAnimation;
    }
    
    protected final void setBackAnimation(final boolean backAnimation) {
        this.backAnimation = backAnimation;
    }
    
    protected final long getTime() {
        return this.lTime;
    }
}
