// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MenuElement
{
    protected TypeOfElement typeOfElement;
    private int iPosX;
    private int iPosY;
    private int iWidth;
    private int iHeight;
    private boolean isClickable;
    private boolean isVisible;
    private boolean isInView;
    private boolean isHovered;
    protected MenuElement_Hover menuElementHover;
    
    protected void buildElementHover() {
    }
    
    protected void resetElementHover() {
        this.menuElementHover = null;
    }
    
    protected void drawMenuElementHover2(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (this.menuElementHover != null) {
            if (CFG.isAndroid()) {
                this.menuElementHover.drawAlwaysOver_Mobile(oSB, Touch.getMousePosX(), Touch.getMousePosY() - CFG.menuManager.getHover_ExtraPosY());
            }
            else {
                this.menuElementHover.draw(oSB, Touch.getMousePosX() + CFG.menuManager.getHover_ExtraPosX(), Touch.getMousePosY() + CFG.menuManager.getHover_ExtraPosY());
            }
        }
    }
    
    protected boolean getMenuElement_Hover_IsNull() {
        return this.menuElementHover == null;
    }
    
    protected void updateHover(final int nPosX, final int nPosY, final int menuPosX, final int menuPosY) {
    }
    
    protected MenuElement() {
        this.isClickable = true;
        this.isVisible = true;
        this.isInView = false;
        this.isHovered = false;
    }
    
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY) {
    }
    
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
    }
    
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final int flagPixelID) {
    }
    
    protected void setText(final String sText) {
    }
    
    protected boolean getCheckboxState() {
        return false;
    }
    
    protected void setCheckboxState(final boolean checkboxState) {
    }
    
    protected void updateSlider(final int nPosX) {
    }
    
    protected void setCurrent(final int nCurrent) {
    }
    
    protected int getCurrent() {
        return 0;
    }
    
    protected void setMin(final int iMin) {
    }
    
    protected void setMax(final int iMax) {
    }
    
    protected boolean getMoveable() {
        return false;
    }
    
    protected boolean getAnotherView() {
        return false;
    }
    
    protected void setAnotherView(final boolean inAnotherView) {
    }
    
    protected void setScrollPosY(final int iScrollPosY) {
    }
    
    protected void scrollTheMenu() {
    }
    
    protected void srollByWheel(final int nScoll) {
    }
    
    protected boolean getIsScrollable() {
        return false;
    }
    
    protected void addText(final String sText, final int extraHeight) {
    }
    
    protected void setData(final List<GraphData> nData) {
    }
    
    protected void addData(final GraphData nData) {
    }
    
    protected void removeData(final int iCivID) {
    }
    
    protected void actionElement(final int iID) {
    }
    
    protected final TypeOfElement getTypeOfElement() {
        return this.typeOfElement;
    }
    
    protected void setTypeOfButton(final Button.TypeOfButton typeOfButton) {
    }
    
    protected boolean getClickable() {
        return this.isClickable;
    }
    
    protected final void setClickable(final boolean isClickable) {
        this.isClickable = isClickable;
    }
    
    protected boolean getVisible() {
        return this.isVisible;
    }
    
    protected void setVisible(final boolean isVisible) {
        this.isVisible = isVisible;
    }
    
    protected int getPosX() {
        return this.iPosX;
    }
    
    protected final void setPosX(final int iPosX) {
        this.iPosX = iPosX;
    }
    
    protected int getPosY() {
        return this.iPosY;
    }
    
    protected final void setPosY(final int iPosY) {
        this.iPosY = iPosY;
    }
    
    protected int getWidth() {
        return this.iWidth;
    }
    
    protected void setWidth(final int iWidth) {
        this.iWidth = iWidth;
    }
    
    protected int getHeight() {
        return this.iHeight;
    }
    
    protected final void setHeight(final int iHeight) {
        this.iHeight = iHeight;
    }
    
    protected String getTextToDraw() {
        return "";
    }
    
    protected String getText() {
        return "";
    }
    
    protected int getTextWidth() {
        return 0;
    }
    
    protected int getTextHeight() {
        return 0;
    }
    
    protected int getTextPos() {
        return 0;
    }
    
    protected final boolean getIsInView() {
        return this.isInView;
    }
    
    protected final void setIsInView(final boolean isInView) {
        this.isInView = isInView;
    }
    
    protected final boolean getIsHovered() {
        return this.isHovered;
    }
    
    protected void setIsHovered(final boolean isHovered) {
        this.isHovered = isHovered;
    }
    
    protected int getSFX() {
        return SoundsManager.SOUND_CLICK;
    }
    
    protected enum TypeOfElement
    {
        BUTTON, 
        BUTTON_FLAG, 
        BUTTON_TRANSPARENT, 
        SLIDER, 
        SLIDE, 
        TEXT, 
        TEXT_SLIDER, 
        MINIMAP, 
        MINIMAPINFO, 
        FLAG_PIXEL, 
        SPACE, 
        DIPLOMACY_INFO, 
        GRAPH, 
        GRAPH_VERTICAL, 
        GRAPH_CIRCLE;
    }
}
