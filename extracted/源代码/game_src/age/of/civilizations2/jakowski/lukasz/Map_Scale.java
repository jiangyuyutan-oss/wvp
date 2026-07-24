// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Map_Scale
{
    protected static float MINSCALE;
    private static final float MAXSCALE = 500.0f;
    protected static float STANDARD_SCALE;
    private float currentScale;
    private float newScale;
    private float startScale;
    private boolean scaleByYAxis;
    private int iStartScalePosY;
    private int iStartScalePosY2;
    private int iStartScalePosX;
    private int iStartScalePosX2;
    private int iStartScaleMapPosX;
    private int iStartScaleMapPosY;
    private boolean scaleMode;
    private float fMinimapScaleX;
    private float fMinimapScaleY;
    private static final short REQUIRED_TIME_TO_RESET_SCALE = 175;
    private float fScaleBeforeReset;
    private float fDiffrenceScale;
    private boolean scaleChangeByTouch;
    protected static int SCALE_ANIMATION_TIME;
    private long iScaleAnimationTime;
    private float fStartScaling_Scale;
    private float fScaleAnimation_PercX;
    private float fScaleAnimation_PercY;
    
    protected Map_Scale() {
        this.currentScale = 1.0f;
        this.newScale = -1.0f;
        this.startScale = -1.0f;
        this.scaleByYAxis = true;
        this.iStartScaleMapPosX = -1;
        this.iStartScaleMapPosY = -1;
        this.scaleMode = false;
        this.fScaleBeforeReset = 1.5f;
        this.scaleChangeByTouch = true;
        this.iScaleAnimationTime = 0L;
        this.fStartScaling_Scale = 1.0f;
        this.fScaleAnimation_PercX = 1.0f;
        this.fScaleAnimation_PercY = 1.0f;
    }
    
    protected final void update() {
        if (this.fDiffrenceScale != 0.0f) {
            this.updateScale();
        }
    }
    
    protected final void startScaleTheMap2(final int nX, final int nX2, final int nY, final int nY2) {
        this.scaleMode = true;
        this.iStartScalePosX = nX;
        this.iStartScalePosX2 = nX2;
        this.iStartScalePosY = nY;
        this.iStartScalePosY2 = nY2;
    }
    
    protected final void scaleTheMap2(final int nX, final int nX2, final int nY, final int nY2) {
        if (this.iStartScalePosX != nX || this.iStartScalePosY != nY) {
            float fScaleDifference = 0.0f;
            if (this.iStartScalePosX != nX) {
                fScaleDifference += (this.iStartScalePosX - nX) / 150.0f / CFG.GUI_SCALE;
            }
            else if (this.iStartScalePosY != nY) {
                fScaleDifference += (this.iStartScalePosY - nY) / 150.0f / CFG.GUI_SCALE;
            }
            this.setNewScale_ByTouch2(fScaleDifference, nX2, nY2);
        }
        else if (this.iStartScalePosX2 != nX2 || this.iStartScalePosY2 != nY2) {
            float fScaleDifference = 0.0f;
            if (this.iStartScalePosX2 != nX2) {
                this.iStartScalePosX2 += (int)((this.iStartScalePosX2 - nX) / 150.0f / CFG.GUI_SCALE);
            }
            else if (this.iStartScalePosY2 != nY) {
                fScaleDifference += (this.iStartScalePosY2 - nY) / 150.0f / CFG.GUI_SCALE;
            }
            this.setNewScale_ByTouch2(fScaleDifference, nX2, nY2);
        }
        this.iStartScalePosX = nX;
        this.iStartScalePosX2 = nX2;
        this.iStartScalePosY = nY;
        this.iStartScalePosY2 = nY2;
        CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
        CFG.map.getMapTouchManager().setUpdateStartMovePosY(true);
        this.resetScaleAnimation();
    }
    
    protected final void setNewScale_ByTouch2(final float nDifference, final int nXCenter, final int nYCenter) {
        if (nDifference == 0.0f) {
            return;
        }
        this.newScale = this.currentScale + nDifference;
        if (this.newScale > 500.0f) {
            this.newScale = 500.0f;
        }
        else if (this.newScale < Map_Scale.MINSCALE) {
            this.newScale = Map_Scale.MINSCALE;
        }
        this.scaleChangeByTouch = true;
        if (this.newScale > 0.0f) {
            if (this.currentScale != this.newScale) {
                this.currentScale = this.newScale;
                this.newScale = 0.0f;
            }
            CFG.map.getMapCoordinates().checkPositionOfMapY();
            CFG.map.getMapCoordinates().checkPositionOfMapX();
            CFG.map.getMapCoordinates().updateSecondSideOfMap();
        }
    }
    
    protected final void startScaleTheMap(final int nX, final int nX2, final int nY, final int nY2) {
        this.scaleMode = true;
        if (Math.max(nX, nX2) - Math.min(nX, nX2) > Math.max(nY, nY2) - Math.min(nY, nY2)) {
            this.scaleByYAxis = false;
            this.iStartScalePosY = nX;
            this.iStartScalePosY2 = nX2;
        }
        else {
            this.scaleByYAxis = true;
            this.iStartScalePosY = nY;
            this.iStartScalePosY2 = nY2;
        }
    }
    
    protected final void scaleTheMap(final int nX, final int nX2, final int nY, final int nY2) {
        if (this.scaleByYAxis) {
            this.scaleTheMap(nY, nY2, Math.abs((nX + nX2) / 2.0f), Math.abs((nY + nY2) / 2.0f));
        }
        else {
            this.scaleTheMap(nX, nX2, Math.abs((nX + nX2) / 2.0f), Math.abs((nY + nY2) / 2.0f));
        }
    }
    
    private final void scaleTheMap(final int nY, final int nY2, final float fCenterX, final float fCenterY) {
        if (this.startScale < 0.0f) {
            this.iStartScaleMapPosX = CFG.map.getMapCoordinates().getPosX();
            this.iStartScaleMapPosY = CFG.map.getMapCoordinates().getPosY();
            this.startScale = this.currentScale;
        }
        if (this.iStartScalePosY != nY) {
            this.setNewCurrentScaleByTouch(this.currentScale + ((nY < nY2) ? (this.iStartScalePosY - nY) : (nY - this.iStartScalePosY)) / 150.0f / CFG.GUI_SCALE, fCenterX, fCenterY);
            this.iStartScalePosY = nY;
            CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
            CFG.map.getMapTouchManager().setUpdateStartMovePosY(true);
            this.resetScaleAnimation();
        }
        if (this.iStartScalePosY2 != nY2) {
            this.setNewCurrentScaleByTouch(this.currentScale + ((nY > nY2) ? (this.iStartScalePosY2 - nY2) : (nY2 - this.iStartScalePosY2)) / 150.0f / CFG.GUI_SCALE, fCenterX, fCenterY);
            this.iStartScalePosY2 = nY2;
            CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
            CFG.map.getMapTouchManager().setUpdateStartMovePosY(true);
            this.resetScaleAnimation();
        }
    }
    
    protected final void resetScaleOfMap(final long nActionDownTime) {
        if (nActionDownTime > 0L && this.fDiffrenceScale == 0.0f && System.currentTimeMillis() < CFG.map.getMapTouchManager().getActionDownTime() + 175L && !CFG.map.getMapCoordinates().getDisableMovingMap()) {
            this.resetScaleAnimation();
            this.scaleChangeByTouch = true;
            this.fStartScaling_Scale = this.currentScale;
            if (this.currentScale != Map_Scale.STANDARD_SCALE) {
                this.fScaleBeforeReset = this.currentScale;
                this.fDiffrenceScale = Map_Scale.STANDARD_SCALE - this.currentScale;
            }
            else {
                this.fDiffrenceScale = this.fScaleBeforeReset - this.currentScale;
                this.fScaleBeforeReset = Map_Scale.STANDARD_SCALE;
            }
            this.iScaleAnimationTime = System.currentTimeMillis();
            this.updateScaleAnimation_PercXY(Touch.getMousePosX(), Touch.getMousePosY());
            Map_Scale.SCALE_ANIMATION_TIME = 135;
            CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
            CFG.map.getMapTouchManager().setUpdateStartMovePosY(true);
            CFG.map.getMapScroll().resetScrollInfo();
        }
        CFG.map.getMapTouchManager().setActionDownTime(nActionDownTime);
    }
    
    protected final void resetStartScalePosition() {
        final int n = -1;
        this.iStartScalePosY2 = n;
        this.iStartScalePosY = n;
    }
    
    protected final void resetScaleInfo() {
        this.resetStartScalePosition();
        this.scaleMode = false;
        this.startScale = -1.0f;
    }
    
    protected final void setNewCurrentScaleByTouch(final float nCurrentScale, final float fCenterX, final float fCenterY) {
        if (nCurrentScale > 500.0f) {
            this.newScale = 500.0f;
        }
        else if (nCurrentScale < Map_Scale.MINSCALE) {
            this.newScale = Map_Scale.MINSCALE;
        }
        else {
            this.newScale = nCurrentScale;
        }
        this.scaleChangeByTouch = true;
        if (this.newScale > 0.0f) {
            if (this.currentScale != this.newScale) {
                this.fScaleAnimation_PercX = fCenterX / CFG.GAME_WIDTH;
                this.fScaleAnimation_PercY = fCenterY / CFG.GAME_HEIGHT;
                if (this.startScale < this.currentScale) {
                    CFG.map.getMapCoordinates().setNewPosX(this.iStartScaleMapPosX - (int)((CFG.GAME_WIDTH / this.startScale - CFG.GAME_WIDTH / this.newScale) * this.fScaleAnimation_PercX));
                    CFG.map.getMapCoordinates().setNewPosY(this.iStartScaleMapPosY - (int)((CFG.GAME_HEIGHT / this.startScale - CFG.GAME_HEIGHT / this.newScale) * this.fScaleAnimation_PercY));
                }
                else {
                    CFG.map.getMapCoordinates().setNewPosX(this.iStartScaleMapPosX - (int)((CFG.GAME_WIDTH / this.startScale - CFG.GAME_WIDTH / this.newScale) / 2.0f));
                    CFG.map.getMapCoordinates().setNewPosY(this.iStartScaleMapPosY - (int)((CFG.GAME_HEIGHT / this.startScale - CFG.GAME_HEIGHT / this.newScale) / 2.0f));
                }
                this.currentScale = this.newScale;
                this.newScale = 0.0f;
            }
            CFG.map.getMapCoordinates().checkPositionOfMapY();
            CFG.map.getMapCoordinates().checkPositionOfMapX();
            CFG.map.getMapCoordinates().updateSecondSideOfMap();
        }
    }
    
    protected final void setNewCurrentScaleByButton2(float newScale) {
        if (this.fDiffrenceScale != 0.0f) {
            newScale += this.fDiffrenceScale;
        }
        newScale += this.currentScale;
        if (newScale >= 0.995f && newScale <= 1.005f) {
            newScale = 1.0f;
        }
        if (newScale != this.currentScale && newScale >= Map_Scale.MINSCALE) {
            if (System.currentTimeMillis() - this.iScaleAnimationTime > Map_Scale.SCALE_ANIMATION_TIME) {
                this.resetScaleAnimation();
                this.scaleChangeByTouch = false;
                Map_Scale.SCALE_ANIMATION_TIME = 50;
                this.fStartScaling_Scale = this.currentScale;
                this.fDiffrenceScale = newScale - this.currentScale;
                this.fScaleBeforeReset = newScale;
                this.iScaleAnimationTime = System.currentTimeMillis();
                this.updateScaleAnimation_PercXY(Touch.getMousePosX(), Touch.getMousePosY());
            }
            CFG.map.getMapScroll().resetScrollInfo();
        }
    }
    
    protected final void updateScaleAnimation_PercXY(final int nPosX, final int nPosY) {
        this.fScaleAnimation_PercX = nPosX / (float)CFG.GAME_WIDTH;
        this.fScaleAnimation_PercY = nPosY / (float)CFG.GAME_HEIGHT;
    }
    
    private final void updateScale() {
        final float tempScale = this.currentScale;
        this.setCurrentScale(this.fStartScaling_Scale + this.fDiffrenceScale * (System.currentTimeMillis() - this.iScaleAnimationTime) / Map_Scale.SCALE_ANIMATION_TIME);
        if (System.currentTimeMillis() - this.iScaleAnimationTime > Map_Scale.SCALE_ANIMATION_TIME) {
            if (this.fScaleBeforeReset != Map_Scale.STANDARD_SCALE && this.scaleChangeByTouch) {
                this.setCurrentScale(Map_Scale.STANDARD_SCALE);
            }
            this.resetScaleAnimation();
        }
        if (this.fStartScaling_Scale < this.currentScale) {
            CFG.map.getMapCoordinates().setNewPosX(CFG.map.getMapCoordinates().getPosX() - (int)((CFG.GAME_WIDTH / tempScale - CFG.GAME_WIDTH / this.currentScale) * this.fScaleAnimation_PercX));
            CFG.map.getMapCoordinates().setNewPosY(CFG.map.getMapCoordinates().getPosY() - (int)((CFG.GAME_HEIGHT / tempScale - CFG.GAME_HEIGHT / this.currentScale) * this.fScaleAnimation_PercY));
        }
        else {
            CFG.map.getMapCoordinates().setNewPosX(CFG.map.getMapCoordinates().getPosX() - (int)((CFG.GAME_WIDTH / tempScale - CFG.GAME_WIDTH / this.currentScale) / 2.0f));
            CFG.map.getMapCoordinates().setNewPosY(CFG.map.getMapCoordinates().getPosY() - (int)((CFG.GAME_HEIGHT / tempScale - CFG.GAME_HEIGHT / this.currentScale) / 2.0f));
        }
    }
    
    private final void resetScaleAnimation() {
        this.fDiffrenceScale = 0.0f;
        this.iScaleAnimationTime = 0L;
    }
    
    protected final void setCurrentScale(float currentScale) {
        if (500.0f < currentScale) {
            currentScale = 500.0f;
        }
        else if (Map_Scale.MINSCALE > currentScale) {
            currentScale = Map_Scale.MINSCALE;
        }
        this.currentScale = currentScale;
        CFG.setRender_3(true);
        CFG.game.setUpdateProvincesInView(true);
    }
    
    protected final float getCurrentScale() {
        return this.currentScale;
    }
    
    protected final float getMinimapScaleX() {
        return this.fMinimapScaleX;
    }
    
    protected final float getMinimapScaled_ScaleX() {
        return CFG.map.getMapBG().iMinimapScaled_Width / (CFG.map.getMapBG().getMinimapWidth() - 2.0f);
    }
    
    protected final float getMinimapScaled_ScaleY() {
        return CFG.map.getMapBG().iMinimapScaled_Height / (CFG.map.getMapBG().getMinimapHeight() - 2.0f);
    }
    
    protected final void updateMinimapScaleXY() {
        this.fMinimapScaleX = CFG.map.getMapBG().getWidth() / (CFG.map.getMapBG().getMinimapWidth() - 2.0f);
        this.fMinimapScaleY = CFG.map.getMapBG().getHeight() / (CFG.map.getMapBG().getMinimapHeight() - 2.0f);
    }
    
    protected final float getMinimapScaleY() {
        return this.fMinimapScaleY;
    }
    
    protected final boolean getScaleMode() {
        return this.scaleMode;
    }
    
    protected final void setScaleMode(final boolean scaleMode) {
        this.scaleMode = scaleMode;
    }
    
    protected final int getStartScalePosY() {
        return this.iStartScalePosY;
    }
    
    protected final void setScaleBeforeReset(final float fScaleBeforeReset) {
        this.fScaleBeforeReset = fScaleBeforeReset;
    }
    
    static {
        Map_Scale.MINSCALE = 0.25f;
        Map_Scale.STANDARD_SCALE = 1.0f;
        Map_Scale.SCALE_ANIMATION_TIME = 125;
    }
}
