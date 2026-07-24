// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Map_Coordinates
{
    private int iPosX;
    private int iPosY;
    private int iNewPosX;
    private int iNewPosY;
    private boolean secondSideOfMap;
    private int iSecondSideOfMap_TranslateX;
    private boolean disableMovingTheMap;
    private int iMinPosY;
    private int iMaxPosY;
    private int iMinPosScaledY;
    private int iMaxPosScaledY;
    private int iMinPosScaledX;
    private WorldMap worldMap;
    
    Map_Coordinates() {
        this.iPosX = 0;
        this.iPosY = 0;
        this.iNewPosX = 0;
        this.iNewPosY = 0;
        this.secondSideOfMap = false;
        this.iSecondSideOfMap_TranslateX = 0;
        this.disableMovingTheMap = false;
    }
    
    protected final void updateWorldMap() {
        if (CFG.map.getMapWorldMap(CFG.map.getActiveMapID())) {
            this.worldMap = new WorldMap() {
                @Override
                public void updateSecondSideOfMap() {
                    Map_Coordinates.this.secondSideOfMap = (-Map_Coordinates.this.iPosX + CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= CFG.map.getMapBG().getWidth());
                    if (Map_Coordinates.this.secondSideOfMap) {
                        Map_Coordinates.this.iSecondSideOfMap_TranslateX = CFG.map.getMapBG().getWidth();
                    }
                    else {
                        Map_Coordinates.this.iSecondSideOfMap_TranslateX = 0;
                    }
                }
                
                @Override
                public void updateMapPosX() {
                    if (Math.abs(Map_Coordinates.this.iNewPosX) > CFG.map.getMapBG().getWidth()) {
                        Map_Coordinates.this.iPosX = CFG.map.getMapBG().getWidth() + Map_Coordinates.this.iNewPosX;
                        CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
                    }
                    else if (Map_Coordinates.this.iNewPosX > 0) {
                        Map_Coordinates.this.iPosX = -CFG.map.getMapBG().getWidth() + Map_Coordinates.this.iNewPosX;
                        CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
                    }
                    else {
                        Map_Coordinates.this.iPosX = Map_Coordinates.this.iNewPosX;
                    }
                    Map_Coordinates.this.checkPositionOfMapX();
                    this.updateSecondSideOfMap();
                }
            };
        }
        else {
            this.worldMap = new WorldMap() {
                @Override
                public void updateSecondSideOfMap() {
                    Map_Coordinates.this.secondSideOfMap = false;
                    Map_Coordinates.this.iSecondSideOfMap_TranslateX = 0;
                }
                
                @Override
                public void updateMapPosX() {
                    if (Math.abs(Map_Coordinates.this.iNewPosX) >= CFG.map.getMapBG().getWidth() - CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() + Map_Coordinates.this.iMinPosScaledX) {
                        Map_Coordinates.this.iPosX = (int)(-CFG.map.getMapBG().getWidth() - Map_Coordinates.this.iMinPosScaledX + CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale());
                        CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
                    }
                    else if (Map_Coordinates.this.iNewPosX >= Map_Coordinates.this.iMinPosScaledX) {
                        Map_Coordinates.this.iPosX = Map_Coordinates.this.iMinPosScaledX;
                        CFG.map.getMapTouchManager().setUpdateStartMovePosX(true);
                    }
                    else {
                        Map_Coordinates.this.iPosX = Map_Coordinates.this.iNewPosX;
                    }
                    if (Map_Coordinates.this.iPosX >= Map_Coordinates.this.iMinPosScaledX) {
                        Map_Coordinates.this.iPosX = (Map_Coordinates.this.iNewPosX = Map_Coordinates.this.iMinPosScaledX);
                    }
                    Map_Coordinates.this.checkPositionOfMapX();
                }
            };
        }
    }
    
    protected final void update() {
        this.updateMapPos();
    }
    
    protected final void updateMapPos() {
        if (this.iPosX != this.iNewPosX) {
            CFG.setRender_3(true);
            CFG.game.setUpdateProvincesInView(true);
            this.worldMap.updateMapPosX();
        }
        if (this.iPosY != this.iNewPosY) {
            CFG.setRender_3(true);
            CFG.game.setUpdateProvincesInView(true);
            if (this.iNewPosY > (int)((this.iMinPosY + this.iMinPosScaledY * CFG.map.getMapScale().getCurrentScale()) / CFG.map.getMapScale().getCurrentScale())) {
                this.iPosY = (int)((this.iMinPosY + this.iMinPosScaledY * CFG.map.getMapScale().getCurrentScale()) / CFG.map.getMapScale().getCurrentScale());
                CFG.map.getMapTouchManager().setUpdateStartMovePosY(true);
            }
            else if (-this.iNewPosY + CFG.GAME_HEIGHT / CFG.map.getMapScale().getCurrentScale() > CFG.map.getMapBG().getHeight() + (this.iMaxPosY + this.iMaxPosScaledY * CFG.map.getMapScale().getCurrentScale()) / CFG.map.getMapScale().getCurrentScale()) {
                this.iPosY = -(int)(CFG.map.getMapBG().getHeight() - CFG.GAME_HEIGHT / CFG.map.getMapScale().getCurrentScale() + (this.iMaxPosY + this.iMaxPosScaledY * CFG.map.getMapScale().getCurrentScale()) / CFG.map.getMapScale().getCurrentScale());
                CFG.map.getMapTouchManager().setUpdateStartMovePosY(true);
            }
            else {
                this.iPosY = this.iNewPosY;
            }
            this.checkPositionOfMapY();
        }
    }
    
    protected final void checkPositionOfMapX() {
        if (-this.iNewPosX > CFG.map.getMapBG().getWidth()) {
            this.iPosX %= CFG.map.getMapBG().getWidth();
            this.iNewPosX = this.iPosX;
        }
        else if (this.iPosX > 0) {
            this.iPosX %= CFG.map.getMapBG().getWidth();
            this.iNewPosX = this.iPosX;
        }
    }
    
    protected final void checkPositionOfMapY() {
        if (-this.iPosY > CFG.map.getMapBG().getHeight()) {
            this.iPosY %= CFG.map.getMapBG().getHeight();
            this.iNewPosY = this.iPosY;
        }
        else if (this.iPosY > (this.iMinPosY + this.iMinPosScaledY * CFG.map.getMapScale().getCurrentScale()) / CFG.map.getMapScale().getCurrentScale()) {
            this.iPosY = (int)((this.iMinPosY + this.iMinPosScaledY * CFG.map.getMapScale().getCurrentScale()) / CFG.map.getMapScale().getCurrentScale());
            this.iNewPosY = this.iPosY;
        }
    }
    
    protected final void updateMinMaxPosY() {
        if (CFG.menuManager.getInGameView()) {
            this.iMinPosY = ImageManager.getImage(Images.top_left).getHeight();
            this.iMaxPosY = CFG.BUTTON_HEIGHT + CFG.PADDING * 2;
        }
        else if (CFG.menuManager.getInCreateScenario_WastelandMap() || CFG.menuManager.getInCreateScenario_Assign() || CFG.menuManager.getInCreateScenario_Available_Provinces() || CFG.menuManager.getInCreateScenario_Civilizations()) {
            this.iMinPosY = CFG.BUTTON_HEIGHT + CFG.PADDING * 2;
            this.iMaxPosY = CFG.BUTTON_HEIGHT + CFG.PADDING * 2;
        }
        else if (CFG.menuManager.getInCreateNewGame()) {
            this.iMinPosY = 0;
            this.iMaxPosY = CFG.BUTTON_HEIGHT + CFG.PADDING * 2;
        }
        else if (CFG.menuManager.getInSelectCiv()) {
            this.iMinPosY = CFG.BUTTON_HEIGHT / 2;
            this.iMaxPosY = CFG.BUTTON_HEIGHT + CFG.PADDING * 2;
        }
        else if (CFG.menuManager.getInMapEditor_ArmySeaBoxes() || CFG.menuManager.getInMapEditor_ArmySeaBoxes_Edit() || CFG.menuManager.getInMapEditor_ArmySeaBoxes_Add()) {
            this.iMinPosY = CFG.BUTTON_HEIGHT + CFG.PADDING * 2;
            this.iMaxPosY = CFG.BUTTON_HEIGHT + CFG.PADDING * 2;
        }
        else {
            this.iMinPosY = 0;
            this.iMaxPosY = 0;
        }
        if (CFG.menuManager.getInMainMenu() || CFG.menuManager.getInNextPlayerTurn() || CFG.menuManager.getInVictory() || CFG.menuManager.getInGame_CivlizationView() || CFG.menuManager.getInGame_Formable_Civ_Provinces() || CFG.menuManager.getInGame_FormAnimation()) {
            this.iMinPosScaledY = 0;
            this.iMaxPosScaledY = 0;
            this.iMinPosScaledX = 0;
        }
        else {
            this.iMinPosScaledY = ImageManager.getImage(Images.map_border).getHeight();
            this.iMaxPosScaledY = ImageManager.getImage(Images.map_border).getHeight();
            if (!CFG.map.getMapWorldMap(CFG.map.getActiveMapID())) {
                this.iMinPosScaledX = ImageManager.getImage(Images.map_border).getHeight();
            }
            else {
                this.iMinPosScaledX = 0;
            }
        }
    }
    
    protected final void updateSecondSideOfMap() {
        this.worldMap.updateSecondSideOfMap();
    }
    
    protected final void centerToMinimapClick(final int nX, final int nY) {
        final float tempScaleX = (float)(CFG.map.getMapBG().iMinimapScaled_Width / CFG.map.getMapBG().getMinimapWidth());
        final float tempScaleY = (float)(CFG.map.getMapBG().iMinimapScaled_Height / CFG.map.getMapBG().getMinimapHeight());
        CFG.map.getMapScroll().stopScrollingTheMap();
        CFG.map.getMapScroll().setScrollEvent_ToPosition(CFG.map.getMapBG().iMinimapScaled_PosX + (int)(nX * tempScaleX), CFG.map.getMapBG().iMinimapScaled_PosY + (int)(nY * tempScaleY));
    }
    
    protected final void centerToCapital_OrMetProvinceCivID(final int nCivID) {
        try {
            int nProvinceID = CFG.game.getCiv(nCivID).getCapitalProvinceID();
            if (nProvinceID >= 0 && CFG.FOG_OF_WAR == 2 && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(nProvinceID)) {
                nProvinceID = -1;
                for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                    if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(nCivID).getProvinceID(i))) {
                        nProvinceID = CFG.game.getCiv(nCivID).getProvinceID(i);
                        break;
                    }
                }
            }
            if (nProvinceID >= 0) {
                CFG.game.setActiveProvinceID(nProvinceID);
                this.centerToProvinceID(nProvinceID);
            }
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final void centerToProvinceID(final int i) {
        try {
            CFG.map.getMapScroll().stopScrollingTheMap();
            CFG.map.getMapScroll().setScrollEvent(i);
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final void centerToCivilizationBox(final int nCivID, final boolean nScroll) {
        this.centerToCivilizationBox(nCivID, nScroll, true);
    }
    
    protected final void centerToCivilizationBox(final int nCivID, final boolean nScroll, final boolean scaleLowerThanOneZero) {
        final Point_XY min_XY = new Point_XY(CFG.map.getMapBG().getWidth() * 2, CFG.map.getMapBG().getHeight() * 2);
        final Point_XY max_XY = new Point_XY(-CFG.map.getMapBG().getWidth() * 2, -CFG.map.getMapBG().getHeight() * 2);
        for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
            if (min_XY.getPosX() > CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinX()) {
                min_XY.setPosX(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinX());
            }
            if (min_XY.getPosY() > CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinY()) {
                min_XY.setPosY(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinY());
            }
            if (max_XY.getPosX() < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxX()) {
                max_XY.setPosX(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxX());
            }
            if (max_XY.getPosY() < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxY()) {
                max_XY.setPosY(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxY());
            }
        }
        if (CFG.game.getCiv(nCivID).getNumOfProvinces() > 0) {
            this.centerToBox(min_XY, max_XY, nScroll, scaleLowerThanOneZero);
        }
    }
    
    protected final void centerToCivilizationBox_Timeline(final int nCivID, final boolean nScroll) {
        final Point_XY min_XY = new Point_XY(CFG.map.getMapBG().getWidth() * 2, CFG.map.getMapBG().getHeight() * 2);
        final Point_XY max_XY = new Point_XY(-CFG.map.getMapBG().getWidth() * 2, -CFG.map.getMapBG().getHeight() * 2);
        int numOfProvinces = 0;
        for (int i = CFG.timelapseManager.timelineOwners.size() - 1; i >= 0; --i) {
            if (CFG.timelapseManager.timelineOwners.get(i) == nCivID) {
                if (min_XY.getPosX() > CFG.game.getProvince(i).getMinX()) {
                    min_XY.setPosX(CFG.game.getProvince(i).getMinX());
                }
                if (min_XY.getPosY() > CFG.game.getProvince(i).getMinY()) {
                    min_XY.setPosY(CFG.game.getProvince(i).getMinY());
                }
                if (max_XY.getPosX() < CFG.game.getProvince(i).getMaxX()) {
                    max_XY.setPosX(CFG.game.getProvince(i).getMaxX());
                }
                if (max_XY.getPosY() < CFG.game.getProvince(i).getMaxY()) {
                    max_XY.setPosY(CFG.game.getProvince(i).getMaxY());
                }
                ++numOfProvinces;
            }
        }
        if (numOfProvinces > 0) {
            this.centerToBox(min_XY, max_XY, nScroll, true);
        }
    }
    
    protected final void centerToCivilizationBox_FogOfWar(final int nCivID, final boolean nScroll) {
        final Point_XY min_XY = new Point_XY(CFG.map.getMapBG().getWidth() * 2, CFG.map.getMapBG().getHeight() * 2);
        final Point_XY max_XY = new Point_XY(-CFG.map.getMapBG().getWidth() * 2, -CFG.map.getMapBG().getHeight() * 2);
        for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(nCivID).getProvinceID(i))) {
                if (min_XY.getPosX() > CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinX()) {
                    min_XY.setPosX(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinX());
                }
                if (min_XY.getPosY() > CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinY()) {
                    min_XY.setPosY(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMinY());
                }
                if (max_XY.getPosX() < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxX()) {
                    max_XY.setPosX(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxX());
                }
                if (max_XY.getPosY() < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxY()) {
                    max_XY.setPosY(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getMaxY());
                }
            }
        }
        if (CFG.game.getCiv(nCivID).getNumOfProvinces() > 0) {
            this.centerToBox(min_XY, max_XY, nScroll);
        }
    }
    
    protected final void centerToBox(final Point_XY min_XY, final Point_XY max_XY, final boolean nScroll) {
        this.centerToBox(min_XY, max_XY, nScroll, true);
    }
    
    protected final void centerToBox(final Point_XY min_XY, final Point_XY max_XY, final boolean nScroll, final boolean scaleLowerThanOneZero) {
        final float nXScale = CFG.GAME_WIDTH * 0.95f / (max_XY.getPosX() - min_XY.getPosX());
        final float nYScale = (CFG.GAME_HEIGHT * 0.95f - (this.iMinPosY + this.iMinPosScaledY * CFG.map.getMapScale().getCurrentScale()) - (this.iMaxPosY + this.iMaxPosScaledY * CFG.map.getMapScale().getCurrentScale())) / (max_XY.getPosY() - min_XY.getPosY());
        if (scaleLowerThanOneZero || CFG.map.getMapScale().getCurrentScale() > 1.0f) {
            if (nXScale < nYScale) {
                if (nXScale < Map_Scale.STANDARD_SCALE) {
                    CFG.map.getMapScale().setCurrentScale(nXScale);
                }
                else {
                    CFG.map.getMapScale().setCurrentScale(Map_Scale.STANDARD_SCALE);
                }
            }
            else if (nYScale < Map_Scale.STANDARD_SCALE) {
                CFG.map.getMapScale().setCurrentScale(nYScale);
            }
            else {
                CFG.map.getMapScale().setCurrentScale(Map_Scale.STANDARD_SCALE);
            }
        }
        if (nScroll) {
            CFG.map.getMapScroll().stopScrollingTheMap();
            CFG.map.getMapScroll().setScrollEvent_ToPosition((min_XY.getPosX() + max_XY.getPosX()) / 2, (min_XY.getPosY() + max_XY.getPosY()) / 2);
        }
        else {
            CFG.map.getMapCoordinates().setNewPosX(-(int)((min_XY.getPosX() + max_XY.getPosX()) / 2 - CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() / 2.0f));
            CFG.map.getMapCoordinates().setNewPosY(-(int)((min_XY.getPosY() + max_XY.getPosY()) / 2 - CFG.GAME_HEIGHT / CFG.map.getMapScale().getCurrentScale() / 2.0f));
        }
    }
    
    protected final void centerToRandomMapPosition() {
        CFG.map.getMapScroll().stopScrollingTheMap();
        CFG.map.getMapScale().setCurrentScale(Map_Scale.STANDARD_SCALE);
        final Point_XY tempPointToCenterTheMap = CFG.getRandomPointToCenterTheMap();
        this.setNewPosX(-(tempPointToCenterTheMap.getPosX() * CFG.map.getMapBG().getMapScale() - CFG.GAME_WIDTH / 2));
        this.setNewPosY(-(tempPointToCenterTheMap.getPosY() * CFG.map.getMapBG().getMapScale() - CFG.GAME_HEIGHT / 2));
        this.updateMapPos();
    }
    
    protected final void setStartingPosX(final int iPosX) {
        this.iPosX = iPosX;
        this.iNewPosX = iPosX;
        CFG.setRender_3(true);
        CFG.game.setUpdateProvincesInView(true);
    }
    
    protected final void setStartingPosY(final int iPosY) {
        this.iPosY = iPosY;
        this.iNewPosY = iPosY;
        CFG.setRender_3(true);
        CFG.game.setUpdateProvincesInView(true);
    }
    
    protected final int getPosX() {
        return this.iPosX;
    }
    
    protected final int getPosY() {
        return this.iPosY;
    }
    
    protected final int getNewPosX() {
        return this.iNewPosX;
    }
    
    protected final void setNewPosX(final int iNewPosX) {
        this.iNewPosX = iNewPosX;
    }
    
    protected final int getNewPosY() {
        return this.iNewPosY;
    }
    
    protected final void setNewPosY(final int iNewPosY) {
        this.iNewPosY = iNewPosY;
    }
    
    protected final boolean getSecondSideOfMap() {
        return this.secondSideOfMap;
    }
    
    protected final int getSecondSideOfMap_MoveX() {
        return this.iSecondSideOfMap_TranslateX;
    }
    
    protected final boolean getDisableMovingMap() {
        return this.disableMovingTheMap;
    }
    
    protected final void setDisableMovingMap(final boolean disableMovingTheMap) {
        this.disableMovingTheMap = disableMovingTheMap;
    }
    
    private interface WorldMap
    {
        void updateSecondSideOfMap();
        
        void updateMapPosX();
    }
}
