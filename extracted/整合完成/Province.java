// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Province
{
    private int iProvinceID;
    protected Save_Provinces_GameData saveProvinceData;
    private Province_DrawArmy drawArmy;
    private String sProvinceName;
    private int iContinentID;
    private int iRegionID;
    private int iTerrainTypeID;
    private boolean seaProvince;
    private List<City> lCities;
    private boolean drawCities;
    private int iCitiesSize;
    private List<Mountain> lMountains;
    private List<Wonder> lWonders;
    private int iWondersSize;
    protected float fPopulationGrowthRate;
    private int iPotential;
    private int iDangerLevel;
    private int iDangerLevel_WithArmy;
    private int iRecruitableArmyPoints;
    private byte iArmyWasRecruited;
    private byte iNumOfNeighboringNeutralProvinces;
    private boolean bordersWithEnemy;
    private float fProvinceStability;
    private List<Short> lNeighboringProvinces;
    private List<Short> lNeighboringSeaProvinces;
    private int iBasin;
    private int iNeighboringProvincesSize;
    private int iNeighboringSeaProvincesSize;
    private List<Province_Border> lProvinceBordersLandByLand;
    private List<Province_Border> lProvinceBordersLandBySea;
    private List<Province_Border> lProvinceBordersSeaBySea;
    private int iProvinceBordersLandByLandSize;
    private int iProvinceBordersLandBySeaSize;
    private int iProvinceBordersSeaBySeaSize;
    private int iCivRegionID;
    private Image provinceBG;
    private List<Short> lPointsX;
    private List<Short> lPointsY;
    private int iPointsSize;
    private int iMinX;
    private int iMinY;
    private int iMaxX;
    private int iMaxY;
    private int iCenterX;
    private int iCenterY;
    private int iShiftX;
    private int iShiftY;
    private List<Province_ArmyBox> lProvince_ArmyBoxes;
    private boolean belowZeroPosX;
    private int iTranslateProvincePosX;
    private boolean drawProvince;
    private Province_Port_Center provincePort;
    private int iFromCivID;
    private long lColorTime;
    private boolean updateColorTime;
    protected boolean viewBool;
    protected boolean was;
    protected float iIncome_Taxation;
    protected float iIncome_Production;
    protected float iAdministrationCost;
    protected static final float STABILITY_LARGEST_GROUP = 0.215f;
    protected static final float STABILITY_PERC_OF_TOTAL = 1.275f;
    protected static final float STABILITY_HAPPINESS = 0.3f;
    protected static final float STABILITY_HAPPINESS_MIN = 0.5f;
    protected static final float STABILITY_HAPPINESS_MIN_LOWER_STABILITY = -0.55f;
    protected static final float STABILITY_REV_RISK = 0.2f;
    protected static final float STABILITY_ARMY = 0.65f;
    protected static final float STABILITY_OCCUPIED = 0.45f;
    protected static final float STABILITY_DISEASE = 0.2f;
    protected static final float STABILITY_CORE = 0.05f;
    protected static final int MAX_DEFENSIVE_POSITION = 50;
    
    protected final int getBalance_LastTurn() {
        return (int)(this.iIncome_Taxation + this.iIncome_Production - this.iAdministrationCost);
    }
    
    protected Province(final int iProvinceID, final Province_GameData2 nProvince_GameData) {
        this.iProvinceID = 0;
        this.sProvinceName = null;
        this.seaProvince = false;
        this.drawCities = false;
        this.iCitiesSize = 0;
        this.iWondersSize = 0;
        this.iPotential = 0;
        this.iDangerLevel = 0;
        this.iDangerLevel_WithArmy = 0;
        this.iRecruitableArmyPoints = 0;
        this.iArmyWasRecruited = 0;
        this.iNumOfNeighboringNeutralProvinces = 0;
        this.bordersWithEnemy = false;
        this.fProvinceStability = 1.0f;
        this.lNeighboringProvinces = new ArrayList<Short>();
        this.lNeighboringSeaProvinces = new ArrayList<Short>();
        this.iBasin = -1;
        this.lProvinceBordersLandByLand = null;
        this.lProvinceBordersLandBySea = null;
        this.lProvinceBordersSeaBySea = null;
        this.iProvinceBordersLandByLandSize = 0;
        this.iProvinceBordersLandBySeaSize = 0;
        this.iProvinceBordersSeaBySeaSize = 0;
        this.iCivRegionID = -1;
        this.provinceBG = null;
        this.lPointsX = new ArrayList<Short>();
        this.lPointsY = new ArrayList<Short>();
        this.lProvince_ArmyBoxes = null;
        this.belowZeroPosX = false;
        this.iTranslateProvincePosX = 0;
        this.drawProvince = false;
        this.provincePort = new Province_Port_Center(0, 0);
        this.iFromCivID = -1;
        this.lColorTime = 0L;
        this.updateColorTime = false;
        this.viewBool = false;
        this.was = false;
        this.iIncome_Taxation = 1.0f;
        this.iIncome_Production = 1.0f;
        this.iAdministrationCost = 0.0f;
        this.iProvinceID = iProvinceID;
        this.saveProvinceData = new Save_Provinces_GameData();
        this.saveProvinceData.oPopulation = new Province_Population();
        for (int i = 0; i < nProvince_GameData.getNeighboringProvinces().size(); ++i) {
            this.lNeighboringProvinces.add(nProvince_GameData.getNeighboringProvinces().get(i));
        }
        this.iNeighboringProvincesSize = this.lNeighboringProvinces.size();
        for (int i = 0; i < nProvince_GameData.getNeighboringSeaProvinces().size(); ++i) {
            this.lNeighboringSeaProvinces.add(nProvince_GameData.getNeighboringSeaProvinces().get(i));
        }
        this.iNeighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size();
        final short shortValue = nProvince_GameData.getPointsX().get(0);
        this.iMaxX = shortValue;
        this.iMinX = shortValue;
        final short shortValue2 = nProvince_GameData.getPointsY().get(0);
        this.iMaxY = shortValue2;
        this.iMinY = shortValue2;
        for (int i = 0, iSize = nProvince_GameData.getPointsX().size(); i < iSize; ++i) {
            this.lPointsX.add(nProvince_GameData.getPointsX().get(i));
            this.lPointsY.add(nProvince_GameData.getPointsY().get(i));
            if (this.iMinX > nProvince_GameData.getPointsX().get(i)) {
                this.iMinX = nProvince_GameData.getPointsX().get(i);
            }
            if (this.iMaxX < nProvince_GameData.getPointsX().get(i)) {
                this.iMaxX = nProvince_GameData.getPointsX().get(i);
            }
            if (this.iMinY > nProvince_GameData.getPointsY().get(i)) {
                this.iMinY = nProvince_GameData.getPointsY().get(i);
            }
            if (this.iMaxY < nProvince_GameData.getPointsY().get(i)) {
                this.iMaxY = nProvince_GameData.getPointsY().get(i);
            }
        }
        this.lPointsX.add(nProvince_GameData.getPointsX().get(nProvince_GameData.getPointsX().size() - 1));
        this.lPointsY.add(nProvince_GameData.getPointsY().get(nProvince_GameData.getPointsY().size() - 1));
        this.iPointsSize = this.lPointsX.size();
        this.iCenterX = (short)((this.iMinX + this.iMaxX) / 2);
        this.iCenterY = (short)((this.iMinY + this.iMaxY) / 2);
        this.belowZeroPosX = (this.iMinX < 0);
        if (Game.MAX_BELOW_ZERO_POINT_X > this.iMinX) {
            Game.MAX_BELOW_ZERO_POINT_X = this.iMinX;
        }
        this.setLevelOfPort(nProvince_GameData.getLevelOfPort());
        if (nProvince_GameData.getLevelOfPort() < -1) {
            this.seaProvince = true;
        }
        if (nProvince_GameData.getProvinceBorder() != null) {
            this.lProvinceBordersLandByLand = new ArrayList<Province_Border>();
            this.lProvinceBordersLandBySea = new ArrayList<Province_Border>();
            this.lProvinceBordersSeaBySea = new ArrayList<Province_Border>();
            for (int i = 0; i < nProvince_GameData.getProvinceBorder().size(); ++i) {
                if (this.saveProvinceData.iPort < -1) {
                    this.lProvinceBordersSeaBySea.add(new Province_Border(nProvince_GameData.getProvinceBorder().get(i).getWithProvinceID(), nProvince_GameData.getProvinceBorder().get(i).getPointsX(), nProvince_GameData.getProvinceBorder().get(i).getPointsY()));
                }
                else {
                    boolean bContinue = false;
                    for (int j = 0; j < this.iNeighboringProvincesSize; ++j) {
                        if (this.lNeighboringProvinces.get(j) == nProvince_GameData.getProvinceBorder().get(i).getWithProvinceID()) {
                            this.lProvinceBordersLandByLand.add(new Province_Border(nProvince_GameData.getProvinceBorder().get(i).getWithProvinceID(), nProvince_GameData.getProvinceBorder().get(i).getPointsX(), nProvince_GameData.getProvinceBorder().get(i).getPointsY()));
                            bContinue = true;
                            break;
                        }
                    }
                    if (!bContinue) {
                        for (int j = 0; j < this.iNeighboringSeaProvincesSize; ++j) {
                            if (this.lNeighboringSeaProvinces.get(j) == nProvince_GameData.getProvinceBorder().get(i).getWithProvinceID()) {
                                this.lProvinceBordersLandBySea.add(new Province_Border(nProvince_GameData.getProvinceBorder().get(i).getWithProvinceID(), nProvince_GameData.getProvinceBorder().get(i).getPointsX(), nProvince_GameData.getProvinceBorder().get(i).getPointsY()));
                                bContinue = true;
                                break;
                            }
                        }
                        if (!bContinue) {
                            Gdx.app.log("Province CONSTRUCTOR", "PROVINCE BORDER CONNECTION ERROR: " + iProvinceID + " - " + nProvince_GameData.getProvinceBorder().get(i).getWithProvinceID());
                        }
                    }
                }
            }
            if (this.lProvinceBordersLandByLand.size() == 0) {
                this.lProvinceBordersLandByLand = null;
            }
            else {
                this.iProvinceBordersLandByLandSize = this.lProvinceBordersLandByLand.size();
            }
            if (this.lProvinceBordersLandBySea.size() == 0) {
                this.lProvinceBordersLandBySea = null;
            }
            else {
                this.iProvinceBordersLandBySeaSize = this.lProvinceBordersLandBySea.size();
            }
            if (this.lProvinceBordersSeaBySea.size() == 0) {
                this.lProvinceBordersSeaBySea = null;
            }
            else {
                this.iProvinceBordersSeaBySeaSize = this.lProvinceBordersSeaBySea.size();
            }
        }
        this.loadProvinceInfo(nProvince_GameData.provinceInfo);
        this.lCities = new ArrayList<City>();
        this.lMountains = new ArrayList<Mountain>();
        this.lWonders = new ArrayList<Wonder>();
        this.provincePort.iShiftX = (int)(nProvince_GameData.iPort_ShiftX * (float)CFG.map.getMapBG().getMapScale() / CFG.map.getMapDefaultScale(CFG.map.getActiveMapID()));
        this.provincePort.iShiftY = (int)(nProvince_GameData.iPort_ShiftY * (float)CFG.map.getMapBG().getMapScale() / CFG.map.getMapDefaultScale(CFG.map.getActiveMapID()));
        this.addCiv(0, 0);
    }
    
    protected final void loadProvinceInfo() {
        final FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + this.iProvinceID);
        try {
            this.loadProvinceInfo((Province_Info_GameData3)CFG.deserialize(file.readBytes()));
            return;
        }
        catch (ClassNotFoundException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
        }
        catch (IOException e2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e2);
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        this.iContinentID = 1;
        this.fPopulationGrowthRate = 1.0f;
        if (this.getLevelOfPort() >= -1) {
            this.iTerrainTypeID = 1;
        }
        else {
            this.iTerrainTypeID = 0;
        }
    }
    
    protected final void loadProvinceInfo(final Province_Info_GameData3 tempGameData) {
        try {
            this.fPopulationGrowthRate = tempGameData.fGrowthRate;
            this.iContinentID = tempGameData.iContinentID;
            if (this.iContinentID >= CFG.map.getMapContinents().getContinentsSize()) {
                this.iContinentID = 1;
            }
            this.iRegionID = tempGameData.iRegionID;
            this.iShiftX = tempGameData.iShiftX * CFG.map.getMapScale(CFG.map.getActiveMapID()) / CFG.map.getMapDefaultScale(CFG.map.getActiveMapID());
            this.iShiftY = tempGameData.iShiftY * CFG.map.getMapScale(CFG.map.getActiveMapID()) / CFG.map.getMapDefaultScale(CFG.map.getActiveMapID());
            if (this.getSeaProvince()) {
                this.iTerrainTypeID = 0;
                try {
                    final FileHandle fileBoxes = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "army_boxes/" + this.iProvinceID);
                    final String sFileBoxes = fileBoxes.readString();
                    final String[] tempData = sFileBoxes.split(";");
                    this.lProvince_ArmyBoxes = new ArrayList<Province_ArmyBox>();
                    for (int i = tempData.length - 4; i >= 0; i -= 4) {
                        this.lProvince_ArmyBoxes.add(new Province_ArmyBox(Integer.parseInt(tempData[i]) * CFG.map.getMapBG().getMapScale(), Integer.parseInt(tempData[i + 1]) * CFG.map.getMapBG().getMapScale(), Integer.parseInt(tempData[i + 2]) * CFG.map.getMapBG().getMapScale(), Integer.parseInt(tempData[i + 3]) * CFG.map.getMapBG().getMapScale()));
                    }
                }
                catch (GdxRuntimeException ex) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }
            else {
                this.iTerrainTypeID = CFG.terrainTypesManager.getTerrainTypeID(tempGameData.sTerrainTAG);
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
            this.iContinentID = 1;
            this.fPopulationGrowthRate = 1.0f;
            if (this.getLevelOfPort() >= -1) {
                this.iTerrainTypeID = 1;
            }
            else {
                this.iTerrainTypeID = 0;
            }
        }
    }
    
    protected final void checkLandBySeaProvinceBorders() {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getSeaProvince()) {
                if (this.lProvinceBordersLandBySea == null) {
                    this.lProvinceBordersLandBySea = new ArrayList<Province_Border>();
                }
                this.lProvinceBordersLandBySea.add(this.lProvinceBordersLandByLand.get(i));
                this.lProvinceBordersLandByLand.remove(i);
                --i;
                this.iProvinceBordersLandBySeaSize = this.lProvinceBordersLandBySea.size();
                this.iProvinceBordersLandByLandSize = this.lProvinceBordersLandByLand.size();
            }
        }
    }
    
    protected final void checkSeaBySeaProvinceBorders() {
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            if (!CFG.game.getProvince(this.lProvinceBordersSeaBySea.get(i).getWithProvinceID()).getSeaProvince()) {
                if (this.lProvinceBordersLandBySea == null) {
                    this.lProvinceBordersLandBySea = new ArrayList<Province_Border>();
                }
                this.lProvinceBordersLandBySea.add(this.lProvinceBordersSeaBySea.get(i));
                this.lProvinceBordersSeaBySea.remove(i);
                --i;
                this.iProvinceBordersLandBySeaSize = this.lProvinceBordersLandBySea.size();
                this.iProvinceBordersSeaBySeaSize = this.lProvinceBordersSeaBySea.size();
            }
        }
    }
    
    protected final void loadProvinceBG() {
        try {
            final Pixmap pixmap = PixmapIO.readCIM(Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "scales/" + "provinces/" + ((this.iContinentID == CFG.map.getMapContinents().getOceanContinentID()) ? 1 : CFG.map.getMapBG().getMapScale()) + "/" + this.iProvinceID));
            this.provinceBG = new Image(new Texture(pixmap), Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
            pixmap.dispose();
        }
        catch (GdxRuntimeException ex) {
            this.buildProvinceBG(false);
            this.loadProvinceBG();
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final Image getProvinceBG() {
        return this.provinceBG;
    }
    
    protected final void disposeProvinceBG() {
        this.provinceBG.getTexture().dispose();
    }
    
    protected final void setBG(final Pixmap pixmap) {
        this.provinceBG.getTexture().dispose();
        this.provinceBG = null;
        this.provinceBG = new Image(new Texture(pixmap), Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge);
    }
    
    protected final void buildProvinceBG(final boolean overwriteExistingFiles) {
        final int tempMapScaleBefore = CFG.map.getMapScale(CFG.map.getActiveMapID());
        final FileHandle tempFileT = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "scales/" + "provinces/" + "Age_of_Civilizations");
        final String tempT = tempFileT.readString();
        final String[] tagsSPLITED = tempT.split(";");
        final List<String> tempL = new ArrayList<String>();
        for (int i = 0; i < tagsSPLITED.length; ++i) {
            tempL.add(tagsSPLITED[i]);
        }
        boolean addStandardScale = true;
        boolean addScale1 = true;
        for (int j = 0; j < tempL.size(); ++j) {
            if (Integer.parseInt(tempL.get(j)) == CFG.map.getMapScale(CFG.map.getActiveMapID())) {
                addStandardScale = false;
                break;
            }
        }
        for (int j = 0; j < tempL.size(); ++j) {
            if (Integer.parseInt(tempL.get(j)) == 1) {
                addScale1 = false;
                break;
            }
        }
        if (addStandardScale) {
            tempL.add("" + CFG.map.getMapScale(CFG.map.getActiveMapID()));
        }
        if (addScale1 && CFG.map.getMapScale(CFG.map.getActiveMapID()) != 1) {
            tempL.add("1");
        }
        for (int j = 0; j < tempL.size(); ++j) {
            CFG.map.setMapScale(CFG.map.getActiveMapID(), Integer.parseInt(tempL.get(j)));
            if (overwriteExistingFiles || !Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "scales/" + "provinces/" + CFG.map.getMapBG().getMapScale() + "/" + this.iProvinceID).exists()) {
                final Pixmap pixmap = new Pixmap(this.iMaxX * CFG.map.getMapBG().getMapScale() - this.iMinX * CFG.map.getMapBG().getMapScale(), this.iMaxY * CFG.map.getMapBG().getMapScale() - this.iMinY * CFG.map.getMapBG().getMapScale(), Pixmap.Format.LuminanceAlpha);
                pixmap.setColor(new Color(1.0f, 1.0f, 1.0f, 1.0f));
                for (int y = 0; y < pixmap.getHeight(); ++y) {
                    for (int x = 0; x < pixmap.getWidth(); ++x) {
                        if (CFG.game.pathContains(this.iProvinceID, this.getMinX() + x, this.getMinY() + y)) {
                            boolean add = true;
                            for (int a = 0; a < this.getNeighboringProvincesSize(); ++a) {
                                if (this.iProvinceID > this.getNeighboringProvinces(a) && CFG.game.pathContains(this.getNeighboringProvinces(a), this.getMinX() + x, this.getMinY() + y)) {
                                    add = false;
                                }
                            }
                            if (add) {
                                pixmap.drawPixel(x, y);
                            }
                        }
                        else {
                            boolean add = false;
                            boolean check = false;
                            if (CFG.game.pathContains(this.iProvinceID, this.getMinX() + x + 1, this.getMinY() + y)) {
                                check = true;
                            }
                            if (CFG.game.pathContains(this.iProvinceID, this.getMinX() + x, this.getMinY() + y + 1)) {
                                check = true;
                            }
                            if (CFG.game.pathContains(this.iProvinceID, this.getMinX() + x - 1, this.getMinY() + y)) {
                                check = true;
                            }
                            if (CFG.game.pathContains(this.iProvinceID, this.getMinX() + x, this.getMinY() + y - 1)) {
                                check = true;
                            }
                            if (check) {
                                boolean edn = false;
                                for (int a2 = 0; a2 < this.getNeighboringProvincesSize(); ++a2) {
                                    if (CFG.game.pathContains(this.getNeighboringProvinces(a2), this.getMinX() + x, this.getMinY() + y)) {
                                        edn = true;
                                        break;
                                    }
                                }
                                if (!edn) {
                                    for (int a2 = 0; a2 < this.getNeighboringProvincesSize(); ++a2) {
                                        if (this.iProvinceID > this.getNeighboringProvinces(a2)) {
                                            if (CFG.game.pathContains(this.getNeighboringProvinces(a2), this.getMinX() + x + 1, this.getMinY() + y)) {
                                                add = true;
                                            }
                                            else if (CFG.game.pathContains(this.getNeighboringProvinces(a2), this.getMinX() + x, this.getMinY() + y + 1)) {
                                                add = true;
                                            }
                                            else if (CFG.game.pathContains(this.getNeighboringProvinces(a2), this.getMinX() + x - 1, this.getMinY() + y)) {
                                                add = true;
                                            }
                                            else if (CFG.game.pathContains(this.getNeighboringProvinces(a2), this.getMinX() + x, this.getMinY() + y - 1)) {
                                                add = true;
                                            }
                                        }
                                    }
                                    if (add) {
                                        pixmap.drawPixel(x, y);
                                    }
                                }
                            }
                        }
                    }
                }
                PixmapIO.writeCIM(Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "scales/" + "provinces/" + Integer.parseInt(tempL.get(j)) + "/" + this.iProvinceID), pixmap);
                pixmap.dispose();
                CFG.toast.setInView("-- PROVINCE DATA GENERATED " + this.iProvinceID + " --");
            }
        }
        CFG.map.setMapScale(CFG.map.getActiveMapID(), tempMapScaleBefore);
    }
    
    protected final void updateProvincePort(final int nX, final int nY) {
        this.provincePort = new Province_Port_Center(nX, nY);
    }
    
    protected final void setProvinceColor_FoG_Discovery(final SpriteBatch oSB) {
        try {
            if (!CFG.getMetProvince(this.getProvinceID())) {
                oSB.setColor(new Color(CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getR(), CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getG(), CFG.settingsManager.COLOR_PROVINCE_DISCOVERY.getB(), CFG.settingsManager.COLOR_PROVINCE_DISCOVERY_ALPHA));
            }
            else {
                this.setProvinceColor(oSB);
            }
        }
        catch (NullPointerException ex) {
            this.setProvinceColor(oSB);
        }
        catch (IndexOutOfBoundsException ex2) {
            oSB.setColor(1.0f, 1.0f, 1.0f, 0.0f);
        }
    }
    
    protected final void setProvinceColor(final SpriteBatch oSB) {
        try {
            if (this.iFromCivID >= 0 && this.getCivID() > 0) {
                if (this.updateColorTime) {
                    this.lColorTime = System.currentTimeMillis();
                    this.updateColorTime = false;
                }
                final int tempStepID = Math.min((int)(System.currentTimeMillis() - this.lColorTime), 725);
                if (this.iFromCivID == 0) {
                    oSB.setColor(CFG.game.getCiv(this.getCivID()).getR() / 255.0f, CFG.game.getCiv(this.getCivID()).getG() / 255.0f, CFG.game.getCiv(this.getCivID()).getB() / 255.0f, CFG.getColorStep(25, CFG.settingsManager.PROVINCE_ALPHA, tempStepID, 725));
                }
                else {
                    oSB.setColor(CFG.getColorStep(CFG.game.getCiv(this.iFromCivID).getR(), CFG.game.getCiv(this.getCivID()).getR(), tempStepID, 725), CFG.getColorStep(CFG.game.getCiv(this.iFromCivID).getG(), CFG.game.getCiv(this.getCivID()).getG(), tempStepID, 725), CFG.getColorStep(CFG.game.getCiv(this.iFromCivID).getB(), CFG.game.getCiv(this.getCivID()).getB(), tempStepID, 725), CFG.settingsManager.PROVINCE_ALPHA / 255.0f);
                }
                if (this.lColorTime + 725L <= System.currentTimeMillis()) {
                    this.iFromCivID = -1;
                }
                CFG.setRender_3(true);
            }
            else {
                this.setCivilizationProvinceColor(oSB, this.getCivID());
            }
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(1.0f, 1.0f, 1.0f, 0.0f);
        }
    }
    
    protected final void drawProvince_ActiveProvince(final SpriteBatch oSB) {
        if (this.iContinentID == CFG.map.getMapContinents().getOceanContinentID()) {
            this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX + this.iMinX * CFG.map.getMapBG().getMapScale() - this.iMinX, CFG.map.getMapCoordinates().getPosY() + this.iMinY + this.iMinY * CFG.map.getMapBG().getMapScale() - this.iMinY + this.provinceBG.getHeight() * CFG.map.getMapBG().getMapScale() - this.provinceBG.getHeight(), (float)CFG.map.getMapBG().getMapScale());
        }
        else {
            this.drawLandProvince(oSB);
        }
    }
    
    protected final void drawLandProvince(final SpriteBatch oSB) {
        this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX * CFG.map.getMapBG().getMapScale(), CFG.map.getMapCoordinates().getPosY() + this.iMinY * CFG.map.getMapBG().getMapScale());
    }
    
    protected final void drawOccupiedProvince(final SpriteBatch oSB) {
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, CFG.settingsManager.OCCUPIED_PROVINCE_ALPHA / 255.0f));
        AoCGame.shaderAlpha2.setUniformf("u_maskScale", CFG.settingsManager.OCCUPIED_STRIPES_SIZE * Math.max(this.provinceBG.getWidth() / (float)ImageManager.getImage(Images.patt2).getWidth(), this.provinceBG.getHeight() / (float)ImageManager.getImage(Images.patt2).getHeight()));
        this.provinceBG.getTexture().bind(1);
        Gdx.gl.glActiveTexture(33984);
        ImageManager.getImage(Images.patt3).draw3(oSB, this.iTranslateProvincePosX + this.iMinX * CFG.map.getMapBG().getMapScale(), CFG.map.getMapCoordinates().getPosY() + this.iMinY * CFG.map.getMapBG().getMapScale() - ImageManager.getImage(Images.patt3).getHeight(), this.provinceBG.getWidth(), this.provinceBG.getHeight());
        oSB.flush();
    }
    
    protected final void drawWastelandProvince(final SpriteBatch oSB) {
        oSB.setColor(this.getWastelandColor(CFG.settingsManager.PROVINCE_ALPHA_WASTELAND));
        this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX * CFG.map.getMapBG().getMapScale(), CFG.map.getMapCoordinates().getPosY() + this.iMinY * CFG.map.getMapBG().getMapScale());
    }
    
    protected final void drawWastelandProvince_PeaceTreaty(final SpriteBatch oSB) {
        oSB.setColor(this.getWastelandColor(CFG.settingsManager.PROVINCE_ALPHA_WASTELAND * 0.25f));
        this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX * CFG.map.getMapBG().getMapScale(), CFG.map.getMapCoordinates().getPosY() + this.iMinY * CFG.map.getMapBG().getMapScale());
    }
    
    protected final void drawWastelandProvince(final SpriteBatch oSB, final float nAlpha) {
        oSB.setColor(this.getWastelandColor(nAlpha));
        this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX * CFG.map.getMapBG().getMapScale(), CFG.map.getMapCoordinates().getPosY() + this.iMinY * CFG.map.getMapBG().getMapScale());
    }
    
    protected final void drawProvinceFlag(final SpriteBatch oSB) {
        if (this.getDrawProvince()) {
            oSB.setShader(AoCGame.shaderAlpha);
            this.provinceBG.getTexture().bind(2);
            CFG.game.getCiv(this.getCivID()).getFlag().getTexture().bind(1);
            Gdx.gl.glActiveTexture(33984);
            this.drawLandProvince(oSB);
            oSB.setShader(AoCGame.defaultShader);
        }
    }
    
    protected final void drawProvinceFlag_CreateRandomGame(final SpriteBatch oSB, final int nPlayerID) {
        if (this.getDrawProvince()) {
            oSB.setShader(AoCGame.shaderAlpha);
            this.provinceBG.getTexture().bind(2);
            CFG.randomGameManager.getPlayer(nPlayerID).getFlag().getTexture().bind(1);
            Gdx.gl.glActiveTexture(33984);
            this.drawLandProvince(oSB);
            oSB.setShader(AoCGame.defaultShader);
        }
    }
    
    protected final void drawProvinceInfo(final SpriteBatch oSB, final float nScale) {
        this.drawProvincePort(oSB, nScale);
    }
    
    protected final void drawProvincePort(final SpriteBatch oSB, final float nScale) {
        if (this.getLevelOfPort() > 0) {
            this.provincePort.draw(oSB, (int)((this.getCenterX() + this.getTranslateProvincePosX()) * nScale), (int)((this.getCenterY() + CFG.map.getMapCoordinates().getPosY()) * nScale), nScale);
        }
    }
    
    protected final void drawProvinceBorder_Timeline(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.timelapseManager.timelineOwners.get(this.getProvinceID()).equals(CFG.timelapseManager.timelineOwners.get(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()))) {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.lProvinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_Timeline_Only_CivilizationBorder(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (!CFG.timelapseManager.timelineOwners.get(this.getProvinceID()).equals(CFG.timelapseManager.timelineOwners.get(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()))) {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_PeaceTreaty(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceID()).iCivID == CFG.peaceTreatyData.drawProvinceOwners.get(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.lProvinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_PeaceTreaty_Only_CivilizationBorder(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceID()).iCivID != CFG.peaceTreatyData.drawProvinceOwners.get(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_PeaceTreaty_FogOfWarDiscovery(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                if (CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceID()).iCivID == CFG.peaceTreatyData.drawProvinceOwners.get(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
                    oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                    this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.lProvinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
                }
                else {
                    oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                    this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
                }
            }
            else if (this.getWasteland() >= 0 || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getWasteland() >= 0) {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
            else if (!CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line_33, 0, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_PeaceTreaty_FogOfWarDiscovery_Only_CivilizationBorder(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                if (CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceID()).iCivID != CFG.peaceTreatyData.drawProvinceOwners.get(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
                    oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                    this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
                }
            }
            else if (this.getWasteland() >= 0 || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getWasteland() >= 0) {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
            else if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_PeaceTreaty_Wasteland(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.getWasteland() < 0 || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getWasteland() < 0) {
                if (this.getWasteland() >= 0 || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getWasteland() >= 0) {
                    oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                    this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
                }
                else if (CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceID()).iCivID == CFG.peaceTreatyData.drawProvinceOwners.get(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).iCivID) {
                    oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                    this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, this.lProvinceBordersLandByLand.get(i).getDashedImage(), 0, this.iTranslateProvincePosX);
                }
                else {
                    oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                    this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
                }
            }
        }
    }
    
    protected final void drawProvinceBorder(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
        }
    }
    
    protected final void drawProvinceBorder_OnlyCivilizationBorder(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_OnlyCivilizationBorder_Capitals(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || this.getIsCapital() || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getIsCapital() || CFG.game.getActiveProvinceID() == this.getProvinceID() || CFG.game.getActiveProvinceID() == this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
            else if (this.getCivID() == 0 || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getCivID() == 0) {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line_33, 0, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_OnlyCivilizationBorder_Capitals_FogOfWarDiscoveryWasteland(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || this.getIsCapital() || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getIsCapital() || CFG.game.getActiveProvinceID() == this.getProvinceID() || CFG.game.getActiveProvinceID() == this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line_33, 0, this.iTranslateProvincePosX);
            }
            else if (this.getCivID() == 0 || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getCivID() == 0) {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line_33, 0, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_OnlyCivilizationBorder_Capitals_FogOfWarDiscovery(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || this.getIsCapital() || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getIsCapital() || CFG.game.getActiveProvinceID() == this.getProvinceID() || CFG.game.getActiveProvinceID() == this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) {
                    this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
                }
                else if (this.getCivID() == 0 || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getCivID() == 0) {
                    oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                    this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line_33, 0, this.iTranslateProvincePosX);
                }
            }
            else if (!CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line_33, 0, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
            }
        }
    }
    
    protected final void drawProvinceBorder_TerrainMode(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.iTerrainTypeID == CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getTerrainTypeID()) {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_ContinentMode(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.getContinent() == CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_ContinentMode_FogOfWarDiscovery(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) && this.getContinent() == CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
            else if (!CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_RegionMode(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.getRegion() == CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_RegionMode_FogOfWarDiscovery(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) && this.getRegion() == CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
            else if (!CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID()) && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID())) {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_ContinentModeWasteland(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
                if (this.getContinent() == CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getContinent()) {
                    oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                    this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
                }
                else {
                    oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
                    this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
                }
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_RegionModeWasteland(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
                if (this.getRegion() == CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getRegion()) {
                    oSB.setColor(0.04f, 0.04f, 0.04f, 0.39215687f);
                    this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
                }
                else {
                    oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
                    this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.fTerrainMode_LinePercentage / 100.0f, this.iTranslateProvincePosX);
                }
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_CreateRandomGame(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (CFG.game.getActiveProvinceID() == this.getProvinceID() || CFG.game.getActiveProvinceID() == this.lProvinceBordersLandByLand.get(i).getWithProvinceID() || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getWasteland() >= 0) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder(oSB, Images.line_32, 0, this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_CreateRandomGameWasteland(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || CFG.game.getActiveProvinceID() == this.getProvinceID() || CFG.game.getActiveProvinceID() == this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_PrintAMap(final SpriteBatch oSB) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 1.0f));
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            this.lProvinceBordersLandByLand.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        for (int i = 0; i < this.iProvinceBordersLandBySeaSize; ++i) {
            this.lProvinceBordersLandBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder(oSB, this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorderInStartGame(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
                oSB.setColor(0.0f, 0.0f, 0.0f, 1.0f);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.startTheGameData.getStraightLinePercentage(), this.iTranslateProvincePosX);
            }
            else {
                oSB.setColor(0.04f, 0.04f, 0.04f, 0.627451f);
                this.lProvinceBordersLandByLand.get(i).drawDashedBorder_PercentageWidth(oSB, Images.line_32, 0, CFG.startTheGameData.getDashedLinePercentage(), this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(0.94f, 0.94f, 0.95f, 0.07f);
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.startTheGameData.getStraightLinePercentage(), this.iTranslateProvincePosX);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorderInStartGame_Wasteland(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder()) {
                oSB.setColor(0.0f, 0.0f, 0.0f, 1.0f);
                this.lProvinceBordersLandByLand.get(i).drawStraightBorder_PercentageWidth(oSB, CFG.startTheGameData.getStraightLinePercentage(), this.iTranslateProvincePosX);
            }
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawProvinceBorder_NextPlayerTurn(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || this.getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
        }
    }
    
    protected final void drawProvinceBorder_CivilizationView(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || this.getCivID() != Menu_InGame_CivilizationView.iCivID || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getCivID() != Menu_InGame_CivilizationView.iCivID) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
        }
    }
    
    protected final void drawProvinceBorder_LoadAI_RTO(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || !CFG.game.getCiv(this.getCivID()).getControlledByPlayer() || !CFG.game.getCiv(CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getCivID()).getControlledByPlayer()) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
        }
    }
    
    protected final void drawProvinceBorder_LoadAI_RTO_FogOfWarDiscovery(final SpriteBatch oSB) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (this.lProvinceBordersLandByLand.get(i).getIsCivilizationBorder() || this.getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.game.getProvince(this.lProvinceBordersLandByLand.get(i).getWithProvinceID()).getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                this.lProvinceBordersLandByLand.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
            }
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            this.lProvinceBordersSeaBySea.get(i).drawProvince_Border.draw(oSB, this.iTranslateProvincePosX);
        }
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float scale, final int nAlpha) {
        this.setCivilizationProvinceColor(oSB, this.saveProvinceData.lArmies.get(0).getCivID(), nAlpha / 255.0f);
        this.provinceBG.draw(oSB, nPosX + this.iMinX + (int)Math.floor(this.iMinX * scale * CFG.map.getMapBG().getMapScale()) - this.iMinX, nPosY + this.iMinY + (int)Math.floor(this.iMinY * scale * CFG.map.getMapBG().getMapScale()) - this.iMinY + (int)(this.provinceBG.getHeight() * scale) - this.provinceBG.getHeight(), scale);
    }
    
    protected final void draw_FogOfWarDiscovery(final SpriteBatch oSB, final int nPosX, final int nPosY, final float scale, final int nAlpha) {
        try {
            if (CFG.getMetProvince(this.getProvinceID())) {
                this.setCivilizationProvinceColor(oSB, this.saveProvinceData.lArmies.get(0).getCivID(), nAlpha / 255.0f);
                this.provinceBG.draw(oSB, nPosX + this.iMinX + (int)Math.floor(this.iMinX * scale * CFG.map.getMapBG().getMapScale()) - this.iMinX, nPosY + this.iMinY + (int)Math.floor(this.iMinY * scale * CFG.map.getMapBG().getMapScale()) - this.iMinY + (int)(this.provinceBG.getHeight() * scale) - this.provinceBG.getHeight(), scale);
            }
        }
        catch (NullPointerException ex) {
            this.draw(oSB, nPosX, nPosY, scale, nAlpha);
        }
    }
    
    protected final void drawWasteland(final SpriteBatch oSB, final int nPosX, final int nPosY, final float scale, final int nAlpha) {
        oSB.setColor(this.getWastelandColor(nAlpha / 255.0f));
        this.provinceBG.draw(oSB, nPosX + this.iMinX + (int)Math.floor(this.iMinX * scale * CFG.map.getMapBG().getMapScale()) - this.iMinX, nPosY + this.iMinY + (int)Math.floor(this.iMinY * scale * CFG.map.getMapBG().getMapScale()) - this.iMinY + (int)(this.provinceBG.getHeight() * scale) - this.provinceBG.getHeight(), scale);
    }
    
    private final Color getWastelandColor(final float fAlpha) {
        return new Color(CFG.settingsManager.COLOR_PROVINCE_BG_WASTELAND.getR() - 0.0627f * this.getWasteland(), CFG.settingsManager.COLOR_PROVINCE_BG_WASTELAND.getG() - 0.0529f * this.getWasteland(), CFG.settingsManager.COLOR_PROVINCE_BG_WASTELAND.getB() - 0.0443f * this.getWasteland(), fAlpha);
    }
    
    protected final void setCivilizationProvinceColor(final SpriteBatch oSB, final int nCivID) {
        this.setCivilizationProvinceColor(oSB, nCivID, (nCivID == 0) ? 0.039215688f : (CFG.settingsManager.PROVINCE_ALPHA / 255.0f));
    }
    
    protected final void setCivilizationProvinceColor(final SpriteBatch oSB, final int nCivID, final float nAlpha) {
        oSB.setColor(new Color(CFG.game.getCiv(nCivID).getR() / 255.0f, CFG.game.getCiv(nCivID).getG() / 255.0f, CFG.game.getCiv(nCivID).getB() / 255.0f, nAlpha));
    }
    
    protected final void updateDrawArmy() {
        try {
            if (CFG.FOG_OF_WAR > 0 && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getFogOfWar(this.getProvinceID()) && CFG.game.getCivRelation_OfCivB(CFG.game.getProvince(this.getProvinceID()).getCivID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) < 44.0f) {
                if (this.getIsCapital()) {
                    if (CFG.FOG_OF_WAR == 2) {
                        try {
                            if (CFG.getMetProvince(this.getProvinceID())) {
                                if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                                    if (this.getLevelOfArmoury() > 0) {
                                        this.drawArmy = new Province_DrawArmy() {
                                            @Override
                                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                                CFG.game.drawProvinceFlag_Capital_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                            }
                                        };
                                    }
                                    else {
                                        this.drawArmy = new Province_DrawArmy() {
                                            @Override
                                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                                CFG.game.drawProvinceFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                            }
                                        };
                                    }
                                }
                                else if (this.getLevelOfFort() > 0) {
                                    if (this.getLevelOfArmoury() > 0) {
                                        this.drawArmy = new Province_DrawArmy() {
                                            @Override
                                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                                CFG.game.drawProvinceFlag_Capital_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                            }
                                        };
                                    }
                                    else {
                                        this.drawArmy = new Province_DrawArmy() {
                                            @Override
                                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                                CFG.game.drawProvinceFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                            }
                                        };
                                    }
                                }
                                else if (this.getLevelOfWatchTower() > 0) {
                                    if (this.getLevelOfArmoury() > 0) {
                                        this.drawArmy = new Province_DrawArmy() {
                                            @Override
                                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                                CFG.game.drawProvinceFlag_Capital_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                            }
                                        };
                                    }
                                    else {
                                        this.drawArmy = new Province_DrawArmy() {
                                            @Override
                                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                                CFG.game.drawProvinceFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                            }
                                        };
                                    }
                                }
                                else if (this.getLevelOfArmoury() > 0) {
                                    this.drawArmy = new Province_DrawArmy() {
                                        @Override
                                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                            CFG.game.drawProvinceFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                        }
                                    };
                                }
                                else {
                                    this.drawArmy = new Province_DrawArmy() {
                                        @Override
                                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                            CFG.game.drawProvinceFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                        }
                                    };
                                }
                            }
                            else {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    }
                                };
                            }
                        }
                        catch (NullPointerException ex) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceFlag_Capital_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceFlag_Capital_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceFlag_Capital_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (CFG.FOG_OF_WAR == 2 && !CFG.getMetProvince(this.getProvinceID())) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                        }
                    };
                }
                else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmy_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                        }
                    };
                }
            }
            else if (this.getSeaProvince()) {
                if (this.getProvinceID() == CFG.game.getActiveProvinceID()) {
                    this.updateArmyWidth_ALL();
                    if (this.getProvinceArmyBoxes() == null) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                final int tCenterX = (int)((Province.this.getCenterX() + Province.this.getShiftX() + Province.this.getTranslateProvincePosX()) * nScale);
                                final int tCenterY = (int)((Province.this.getCenterY() + Province.this.getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
                                CFG.game.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA_ACTIVE, nScale, tCenterX, tCenterY);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                int tCenterX = 0;
                                int tCenterY = 0;
                                final Point_XY tempCenter = CFG.game.updateSeaProvince_CenterArmyPostion(Province.this.iProvinceID, nScale);
                                tCenterX = tempCenter.getPosX();
                                tCenterY = tempCenter.getPosY();
                                CFG.game.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA_ACTIVE, nScale, tCenterX, tCenterY);
                            }
                        };
                    }
                }
                else if (this.getProvinceArmyBoxes() == null) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            final int tCenterX = (int)((Province.this.getCenterX() + Province.this.getShiftX() + Province.this.getTranslateProvincePosX()) * nScale);
                            final int tCenterY = (int)((Province.this.getCenterY() + Province.this.getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
                            CFG.game.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA, nScale, tCenterX, tCenterY);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            int tCenterX = 0;
                            int tCenterY = 0;
                            final Point_XY tempCenter = CFG.game.updateSeaProvince_CenterArmyPostion(Province.this.iProvinceID, nScale);
                            tCenterX = tempCenter.getPosX();
                            tCenterY = tempCenter.getPosY();
                            CFG.game.drawProvinceArmy_Sea(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA, nScale, tCenterX, tCenterY);
                        }
                    };
                }
            }
            else if (this.getIsCapital()) {
                if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 && this.getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && CFG.game.getCiv(this.getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()) {
                    if (this.iProvinceID == CFG.game.getActiveProvinceID()) {
                        this.updateArmyWidth_ALL();
                        if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                            if (this.getLevelOfArmoury() > 0) {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                            else {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                        }
                        else if (this.getLevelOfFort() > 0) {
                            if (this.getLevelOfArmoury() > 0) {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                            else {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                        }
                        else if (this.getLevelOfWatchTower() > 0) {
                            if (this.getLevelOfArmoury() > 0) {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                            else {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                        }
                        else if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        };
                    }
                }
                else if (this.getCivID() > 0 && (int)CFG.game.getCivRelation_OfCivB(this.getCivID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) == -100) {
                    this.updateArmyWidth_ALL();
                    if (this.iProvinceID == CFG.game.getActiveProvinceID()) {
                        if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                            if (this.getLevelOfArmoury() > 0) {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                            else {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                        }
                        else if (this.getLevelOfFort() > 0) {
                            if (this.getLevelOfArmoury() > 0) {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                            else {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                        }
                        else if (this.getLevelOfWatchTower() > 0) {
                            if (this.getLevelOfArmoury() > 0) {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                            else {
                                this.drawArmy = new Province_DrawArmy() {
                                    @Override
                                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                        CFG.game.drawProvinceArmyWithFlag_Capital_Active_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                    }
                                };
                            }
                        }
                        else if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                }
                else if (this.iProvinceID == CFG.game.getActiveProvinceID()) {
                    this.updateArmyWidth_ALL();
                    if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Capital_Active_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Active_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Active(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_ARMY_TEXT_CAPITAL_ACTIVE, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_TowerFortArmoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Capital_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Capital_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Capital(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_CAPITAL_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
            }
            else if (this.iProvinceID == CFG.game.getActiveProvinceID()) {
                this.updateArmyWidth_ALL();
                if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Active_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Active_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Active_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Active_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Active_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Active_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Active_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Active(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
            }
            else if (this.iProvinceID == CFG.chosenProvinceID) {
                if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
                        }
                    };
                }
            }
            else if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == this.getCivID()) {
                if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
                else if (this.getCivID() == 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
            }
            else if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 && this.getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && CFG.game.getCiv(this.getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()) {
                if (this.getCivsSize() > 1) {
                    if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        }
                    };
                }
            }
            else if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() != this.getCivID() && CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == CFG.game.getCiv(this.getCivID()).getPuppetOfCivID()) {
                if (this.getCivsSize() > 1) {
                    if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfFort() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfWatchTower() > 0) {
                        if (this.getLevelOfArmoury() > 0) {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                        else {
                            this.drawArmy = new Province_DrawArmy() {
                                @Override
                                public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                    CFG.game.drawProvinceArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            };
                        }
                    }
                    else if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                if (Province.this.getArmy(0) > 0) {
                                    CFG.game.drawProvinceArmy_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                                else {
                                    CFG.game.drawProvinceArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                                }
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG_ALLIANCE, CFG.COLOR_ARMY_TEXT, nScale);
                            }
                        }
                    };
                }
            }
            else if (this.getCivID() > 0 && (int)CFG.game.getCivRelation_OfCivB(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), this.getCivID()) == -100) {
                if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2, nScale);
                        }
                    };
                }
            }
            else if (this.getCivsSize() > 1) {
                if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfFort() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfWatchTower() > 0) {
                    if (this.getLevelOfArmoury() > 0) {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                    else {
                        this.drawArmy = new Province_DrawArmy() {
                            @Override
                            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                                CFG.game.drawProvinceArmyWithFlag_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        };
                    }
                }
                else if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    };
                }
            }
            else if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
            }
            else if (this.getLevelOfFort() > 0) {
                if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
            }
            else if (this.getLevelOfWatchTower() > 0) {
                if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
            }
            else if (this.getLevelOfArmoury() > 0) {
                this.drawArmy = new Province_DrawArmy() {
                    @Override
                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                        if (Province.this.getArmy(0) > 0) {
                            CFG.game.drawProvinceArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    }
                };
            }
            else if (this.getCivID() == 0) {
                this.drawArmy = new Province_DrawArmy() {
                    @Override
                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                        if (Province.this.getArmy(0) > 0) {
                            CFG.game.drawProvinceArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    }
                };
            }
            else {
                this.drawArmy = new Province_DrawArmy() {
                    @Override
                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                        if (Province.this.getArmy(0) > 0) {
                            CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    }
                };
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (this.getLevelOfFort() > 0 && this.getLevelOfWatchTower() > 0) {
                if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_TowerFort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_TowerFort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_TowerFort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_TowerFort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
            }
            else if (this.getLevelOfFort() > 0) {
                if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Fort_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Fort_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Fort(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Fort_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
            }
            else if (this.getLevelOfWatchTower() > 0) {
                if (this.getLevelOfArmoury() > 0) {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Tower_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Tower_NoArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
                else {
                    this.drawArmy = new Province_DrawArmy() {
                        @Override
                        public void drawArmy(final SpriteBatch oSB, final float nScale) {
                            if (Province.this.getArmy(0) > 0) {
                                CFG.game.drawProvinceArmy_Tower(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                            else {
                                CFG.game.drawProvinceArmy_Tower_NoArmy(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                            }
                        }
                    };
                }
            }
            else if (this.getLevelOfArmoury() > 0) {
                this.drawArmy = new Province_DrawArmy() {
                    @Override
                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                        if (Province.this.getArmy(0) > 0) {
                            CFG.game.drawProvinceArmy_Armoury(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    }
                };
            }
            else {
                this.drawArmy = new Province_DrawArmy() {
                    @Override
                    public void drawArmy(final SpriteBatch oSB, final float nScale) {
                        if (Province.this.getArmy(0) > 0) {
                            CFG.game.drawProvinceArmyWithFlag(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
                        }
                    }
                };
            }
        }
    }
    
    protected final void updateDrawArmy_ShowsIDs() {
        this.drawArmy = new Province_DrawArmy() {
            @Override
            public void drawArmy(final SpriteBatch oSB, final float nScale) {
                CFG.game.drawProvinceID(oSB, Province.this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
            }
        };
    }
    
    protected final void drawArmy(final SpriteBatch oSB, final float nScale) {
        this.drawArmy.drawArmy(oSB, nScale);
    }
    
    protected final void drawBuildings(final SpriteBatch oSB, final float nScale) {
        final int tCenterX = (int)((this.getCenterX() + this.getShiftX() + this.getTranslateProvincePosX()) * nScale);
        final int tCenterY = (int)((this.getCenterY() + this.getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        CFG.game.drawProvinceBuildings(oSB, tCenterX, tCenterY, this.iProvinceID);
    }
    
    protected final void drawArmy_SetUpArmy_Sea(final SpriteBatch oSB, final float nScale) {
        final int tCenterX = (int)((this.getCenterX() + this.getShiftX() + this.getTranslateProvincePosX()) * nScale);
        final int tCenterY = (int)((this.getCenterY() + this.getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        CFG.game.drawProvinceArmy_Sea(oSB, this.iProvinceID, CFG.COLOR_ARMY_TEXT_SEA, nScale, tCenterX, tCenterY);
    }
    
    protected final void drawArmy_SetUpArmy(final SpriteBatch oSB, final float nScale) {
        if (this.getCivsSize() > 1 || this.getIsCapital()) {
            CFG.game.drawProvinceArmyWithFlag(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
        }
        else if (this.getArmy(0) > 0) {
            CFG.game.drawProvinceArmy(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
        }
    }
    
    protected final void drawGrowthRate(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_GrowthRate(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawTechnologyLevels(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_TechnologyLevels(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawPotential(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_Potential(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawDanger(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_Danger(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawHappiness(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_Happiness(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawStartingMoney(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_StartingMoney(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawArmyPosition_Active(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_ArmyPosition(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG_ACTIVE, CFG.COLOR_ARMY_TEXT_ACTIVE, nScale);
    }
    
    protected final void drawArmyPosition(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_ArmyPosition(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawArmyPositionSea(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_ArmyPosition(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG_SEA, CFG.COLOR_ARMY_TEXT_SEA, nScale);
    }
    
    protected final void drawArmyOptimizationRegions(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_OptimizationRegions(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final void drawArmySeaProvincesLevels(final SpriteBatch oSB, final float nScale) {
        CFG.game.drawProvince_SeaProvincesLevels(oSB, this.iProvinceID, CFG.COLOR_ARMY_BG, CFG.COLOR_TEXT_MODIFIER_NEUTRAL2, nScale);
    }
    
    protected final int getTrueOwnerOfProvince() {
        return this.saveProvinceData.iTrueOwnerOfProvince;
    }
    
    protected final void setTrueOwnerOfProvince(final int iTrueOwnerOfProvince) {
        this.saveProvinceData.iTrueOwnerOfProvince = iTrueOwnerOfProvince;
    }
    
    protected final boolean isOccupied() {
        return this.getCivID() != this.getTrueOwnerOfProvince();
    }
    
    protected final int getCivID() {
        try {
            return this.saveProvinceData.lArmies.get(0).getCivID();
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return 0;
        }
    }
    
    protected final int getCivID(final int i) {
        try {
            return this.saveProvinceData.lArmies.get(i).getCivID();
        }
        catch (IndexOutOfBoundsException ex) {
            return 0;
        }
    }
    
    protected final void setCivID_Just(final int nCivID) {
        this.saveProvinceData.lArmies.get(0).setCivID(nCivID);
        this.saveProvinceData.iTrueOwnerOfProvince = nCivID;
        this.iFromCivID = -1;
    }
    
    protected final void setCivID_LoadScenario(final int nCivID) {
        if (nCivID != 0) {
            this.iFromCivID = this.saveProvinceData.lArmies.get(0).getCivID();
            this.updateColorTime = true;
        }
        this.saveProvinceData.lArmies.get(0).setCivID(nCivID);
        this.saveProvinceData.iTrueOwnerOfProvince = nCivID;
    }
    
    protected final void setCivID(final int nCivID, final boolean conquered) {
        this.setCivID(nCivID, conquered, true);
    }
    
    protected final void setCivID(final int nCivID, final boolean conquered, final boolean isInGame) {
        if (nCivID == this.getCivID()) {
            return;
        }
        Gdx.app.log("AoC", "SET CIVID: 111");
        try {
            if (CFG.FOG_OF_WAR == 2 && !CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceID())) {
                this.iFromCivID = -1;
            }
            else if (nCivID != 0) {
                this.iFromCivID = this.saveProvinceData.lArmies.get(0).getCivID();
                this.updateColorTime = true;
            }
        }
        catch (NullPointerException ex) {
            if (nCivID != 0) {
                this.iFromCivID = this.saveProvinceData.lArmies.get(0).getCivID();
                this.updateColorTime = true;
            }
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        Gdx.app.log("AoC", "SET CIVID: 222");
        final int oldCivID = this.saveProvinceData.lArmies.get(0).getCivID();
        this.saveProvinceData.lArmies.get(0).setCivID(nCivID);
        if (oldCivID != 0) {
            CFG.game.getCiv(oldCivID).removeProvince(this.getProvinceID());
            CFG.game.getCiv(oldCivID).setUpdateRegions(true);
        }
        else {
            this.setTrueOwnerOfProvince(nCivID);
        }
        Gdx.app.log("AoC", "SET CIVID: 333");
        if (nCivID != 0) {
            CFG.game.getCiv(nCivID).addProvince(this.getProvinceID());
            CFG.game.getCiv(nCivID).setUpdateRegions(true);
        }
        Gdx.app.log("AoC", "SET CIVID: 444");
        this.updateProvinceBorder_OwnerAnimation();
        Gdx.app.log("AoC", "SET CIVID: 555");
        this.updateDrawArmy();
        Gdx.app.log("AoC", "SET CIVID: 666");
        if (isInGame) {
            if (oldCivID != this.getCivID() && CFG.ideologiesManager.getIdeology(CFG.game.getCiv(oldCivID).getIdeologyID()).REVOLUTIONARY) {
                if (CFG.game.getCiv(oldCivID).getNumOfProvinces() == 0) {
                    if (CFG.game.getCiv(oldCivID).getCapitalProvinceID() >= 0 && CFG.game.getCiv(oldCivID).getCapitalProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getCiv(oldCivID).getCapitalProvinceID()).getCivID() != oldCivID) {
                        for (int i = 0; i < CFG.game.getProvince(CFG.game.getCiv(oldCivID).getCapitalProvinceID()).getCitiesSize(); ++i) {
                            if (CFG.game.getProvince(CFG.game.getCiv(oldCivID).getCapitalProvinceID()).getCity(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                                CFG.game.getProvince(CFG.game.getCiv(oldCivID).getCapitalProvinceID()).getCity(i).setCityLevel(CFG.getEditorCityLevel(1));
                            }
                        }
                    }
                    for (int i = 0; i < CFG.game.getCivsSize(); ++i) {
                        if (CFG.game.getCivsAtWar(oldCivID, i)) {
                            CFG.game.whitePeace(oldCivID, i);
                        }
                    }
                }
                else {
                    CFG.game.getCiv(oldCivID).civGameData.iRevolt_LastTurnLostProvince = Game_Calendar.TURN_ID;
                }
            }
            if (CFG.FOG_OF_WAR > 0) {
                final List<Integer> updateView = this.getUpdateView_SetCivID(oldCivID);
                for (int j = 0; j < updateView.size(); ++j) {
                    this.updateFogOfWar(updateView.get(j));
                }
            }
            CFG.timelapseManager.addChange(this.getProvinceID(), nCivID, this.isOccupied());
        }
        Gdx.app.log("AoC", "SET CIVID: 777");
        if (conquered && oldCivID != this.getCivID()) {
            this.saveProvinceData.neighbooringProvinceOfCivWasLost = 0;
            if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(oldCivID).getIdeologyID()).REVOLUTIONARY) {
                this.setHappiness(this.getHappiness() * (0.96241f - CFG.oR.nextInt(92) / 1000.0f));
            }
            else {
                this.saveProvinceData.wasConquered = (byte)((this.getCivID() == this.getTrueOwnerOfProvince()) ? 3 : 4);
                final Save_Civ_GameData civGameData = CFG.game.getCiv(oldCivID).civGameData;
                --civGameData.moveAtWar_ProvincesLostAndConquered_LastTurn;
                final Save_Civ_GameData civGameData2 = CFG.game.getCiv(this.getCivID()).civGameData;
                ++civGameData2.moveAtWar_ProvincesLostAndConquered_LastTurn;
                if (this.isOccupied()) {
                    final Save_Civ_GameData civGameData3 = CFG.game.getCiv(this.getCivID()).civGameData;
                    ++civGameData3.iNumOfConqueredProvinces;
                    if (CFG.game.getCiv(this.getCivID()).getControlledByPlayer()) {
                        int i = 0;
                        while (i < CFG.game.getPlayersSize()) {
                            if (CFG.game.getPlayer(i).getCivID() == this.getCivID()) {
                                try {
                                    CFG.game.getPlayer(i).statistics_Civ_GameData.setConqueredProvinces(CFG.game.getPlayer(i).statistics_Civ_GameData.getConqueredProvinces() + 1);
                                }
                                catch (NullPointerException ex2) {
                                    CFG.game.getPlayer(i).statistics_Civ_GameData = CFG.serviceRibbon_Manager.loadStatistics_Civ(CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getCivTag());
                                    if (CFG.LOGS) {
                                        CFG.exceptionStack(ex2);
                                    }
                                }
                                if (CFG.serviceRibbon_Manager.check_Request_ConquredProvinces(CFG.game.getPlayer(i).statistics_Civ_GameData.getConqueredProvinces())) {
                                    CFG.achievement_Data = new Achievement_Data(CFG.game.getPlayer(i).getCivID(), CFG.game.getPlayer(i).statistics_Civ_GameData.sTag, CFG.langManager.get("ConqueredProvinces") + ": ", "" + CFG.game.getPlayer(i).statistics_Civ_GameData.getConqueredProvinces(), CFG.serviceRibbon_Manager.getRequestProvinces_Level(CFG.game.getPlayer(i).statistics_Civ_GameData.getConqueredProvinces()) - 1);
                                    CFG.achievement_Data = new Achievement_Data(CFG.game.getPlayer(i).getCivID(), CFG.game.getPlayer(i).statistics_Civ_GameData.sTag, CFG.langManager.get("ConqueredProvinces") + ": ", "" + CFG.game.getPlayer(i).statistics_Civ_GameData.getConqueredProvinces(), CFG.serviceRibbon_Manager.getRequestProvinces_Level(CFG.game.getPlayer(i).statistics_Civ_GameData.getConqueredProvinces()) - 1);
                                    SaveManager.saveRequest = true;
                                    break;
                                }
                                break;
                            }
                            else {
                                ++i;
                            }
                        }
                        if (CFG.isDesktop() && AoCGame.steamGame != null) {
                            AoCGame.steamGame.uploadScore();
                        }
                    }
                }
                for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                    if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID() == oldCivID) {
                        this.saveProvinceData.neighbooringProvinceOfCivWasLost = 2;
                    }
                }
            }
        }
        Gdx.app.log("AoC", "SET CIVID: 888 END");
    }
    
    private final List<Integer> getUpdateView_SetCivID(final int oldOwner) {
        final List<Integer> tPlayers = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
            if (CFG.game.getPlayer(i).getCivID() == this.getCivID() || CFG.game.getPlayer(i).getCivID() == CFG.game.getCiv(this.getCivID()).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getPuppetOfCivID() == this.getCivID() || (CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getAllianceID() == CFG.game.getCiv(this.getCivID()).getAllianceID()) || CFG.game.getPlayer(i).getCivID() == oldOwner || CFG.game.getPlayer(i).getCivID() == CFG.game.getCiv(oldOwner).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getPuppetOfCivID() == oldOwner || (CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getAllianceID() == CFG.game.getCiv(oldOwner).getAllianceID())) {
                tPlayers.add(i);
            }
        }
        return tPlayers;
    }
    
    protected final void updateFogOfWar(final int nPlayerID) {
        try {
            boolean bProvinceView = false;
            if (this.getSeaProvince()) {
                if (CFG.game.haveArmy_FogOfWarCheck(this.getProvinceID(), CFG.game.getPlayer(nPlayerID).getCivID())) {
                    bProvinceView = true;
                    for (int j = 0; j < this.getNeighboringProvincesSize(); ++j) {
                        if (CFG.game.getProvince(this.getNeighboringProvinces(j)).getSeaProvince()) {
                            CFG.game.getPlayer(nPlayerID).setFogOfWar(this.getNeighboringProvinces(j), true);
                        }
                        CFG.game.getPlayer(nPlayerID).setMetProvince(this.getNeighboringProvinces(j), true);
                        CFG.game.getProvince(this.getNeighboringProvinces(j)).updateProvinceBorder();
                        for (int k = 0; k < CFG.game.getProvince(this.getNeighboringProvinces(j)).getNeighboringProvincesSize(); ++k) {
                            CFG.game.getPlayer(nPlayerID).setMetProvince(CFG.game.getProvince(this.getNeighboringProvinces(j)).getNeighboringProvinces(k), true);
                            CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(j)).getNeighboringProvinces(k)).updateProvinceBorder();
                            for (int o = 0; o < CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(j)).getNeighboringProvinces(k)).getCivsSize(); ++o) {
                                CFG.game.getPlayer(nPlayerID).setMetCivilization(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(j)).getNeighboringProvinces(k)).getCivID(o), true);
                            }
                        }
                    }
                }
                if (!bProvinceView) {
                    for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                        if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getSeaProvince()) {
                            boolean nState = CFG.game.haveArmy_FogOfWarCheck(this.getNeighboringProvinces(i), CFG.game.getPlayer(nPlayerID).getCivID());
                            for (int l = 0; l < CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvincesSize(); ++l) {
                                if (CFG.game.haveArmy_FogOfWarCheck(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(l), CFG.game.getPlayer(nPlayerID).getCivID())) {
                                    nState = true;
                                    break;
                                }
                            }
                            CFG.game.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getNeighboringProvinces(i), nState);
                        }
                    }
                }
            }
            else {
                for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                    boolean nState = false;
                    if (CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID() || CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getCiv(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID()).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID() || (CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID()).getAllianceID()) || CFG.game.haveArmy_FogOfWarCheck(this.getNeighboringProvinces(i), CFG.game.getPlayer(nPlayerID).getCivID())) {
                        if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getLevelOfWatchTower() > 0 && this.getLevelOfFort() < 1) {
                            bProvinceView = true;
                        }
                        nState = true;
                    }
                    else {
                        for (int l = 0; l < CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvincesSize(); ++l) {
                            if (CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(l)).getLevelOfWatchTower() > 0 && CFG.game.getProvince(this.getNeighboringProvinces(i)).getLevelOfFort() < 1 && (CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(l)).getCivID() || CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(l)).getCivID()).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(l)).getCivID() || (CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(l)).getCivID()).getAllianceID()) || CFG.game.haveArmy_FogOfWarCheck(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(l), CFG.game.getPlayer(nPlayerID).getCivID()))) {
                                nState = true;
                                break;
                            }
                        }
                    }
                    if (CFG.game.getPlayer(nPlayerID).getFogOfWar(this.getNeighboringProvinces(i)) != nState) {
                        CFG.game.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getNeighboringProvinces(i), nState);
                        if (nPlayerID == CFG.PLAYER_TURNID) {
                            CFG.game.getProvince(this.getNeighboringProvinces(i)).updateDrawArmy();
                        }
                    }
                }
                for (int i = 0; i < this.getNeighboringSeaProvincesSize(); ++i) {
                    boolean nState = false;
                    if (CFG.game.getPlayer(nPlayerID).getCivID() == this.getCivID() || CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getCiv(this.getCivID()).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getPuppetOfCivID() == this.getCivID() || (CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() == CFG.game.getCiv(this.getCivID()).getAllianceID())) {
                        nState = true;
                    }
                    else {
                        for (int l = 0; l < CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvincesSize(); ++l) {
                            if (CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getSeaProvince()) {
                                for (int m = 0; m < CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivsSize(); ++m) {
                                    if (CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID(m) || CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID(m)).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID(m) || (CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID(m)).getAllianceID())) {
                                        nState = true;
                                        l = CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvincesSize();
                                        break;
                                    }
                                }
                            }
                            else if (CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID() || CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID()).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID() || (CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvinces(l)).getCivID()).getAllianceID())) {
                                nState = true;
                                l = CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).getNeighboringProvincesSize();
                                break;
                            }
                        }
                    }
                    if (CFG.game.getPlayer(nPlayerID).getFogOfWar(this.getNeighboringSeaProvinces(i)) != nState) {
                        CFG.game.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getNeighboringSeaProvinces(i), nState);
                        if (nPlayerID == CFG.PLAYER_TURNID) {
                            CFG.game.getProvince(this.getNeighboringSeaProvinces(i)).updateDrawArmy();
                        }
                    }
                }
            }
            bProvinceView = (bProvinceView || CFG.game.getPlayer(nPlayerID).getCivID() == this.getCivID() || CFG.game.getPlayer(nPlayerID).getCivID() == CFG.game.getCiv(this.getCivID()).getPuppetOfCivID() || CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getPuppetOfCivID() == this.getCivID() || (CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(nPlayerID).getCivID()).getAllianceID() == CFG.game.getCiv(this.getCivID()).getAllianceID()) || CFG.game.haveArmy_FogOfWarCheck(this.getProvinceID(), CFG.game.getPlayer(nPlayerID).getCivID()));
            CFG.game.getPlayer(nPlayerID).setFogOfWar_ExtraCheck(this.getProvinceID(), bProvinceView);
            if (bProvinceView) {
                for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                    CFG.game.getPlayer(nPlayerID).setMetProvince(this.getNeighboringProvinces(i), true);
                    CFG.game.getProvince(this.getNeighboringProvinces(i)).updateProvinceBorder();
                    for (int k = 0; k < CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvincesSize(); ++k) {
                        CFG.game.getPlayer(nPlayerID).setMetProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(k), true);
                        CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(k)).updateProvinceBorder();
                        for (int o = 0; o < CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(k)).getCivsSize(); ++o) {
                            CFG.game.getPlayer(nPlayerID).setMetCivilization(CFG.game.getProvince(CFG.game.getProvince(this.getNeighboringProvinces(i)).getNeighboringProvinces(k)).getCivID(o), true);
                        }
                    }
                    for (int k = 0; k < CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivsSize(); ++k) {
                        CFG.game.getPlayer(nPlayerID).setMetCivilization(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(k), true);
                    }
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
    }
    
    protected final void updateProvinceBorder() {
        if (CFG.FOG_OF_WAR == 2) {
            for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                try {
                    if (CFG.getMetProvince(this.getProvinceID()) && CFG.getMetProvince(this.getNeighboringProvinces(i))) {
                        if (this.getWasteland() >= 0 || CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() >= 0) {
                            this.setWasteland(this.getWasteland());
                            CFG.game.getProvince(this.getNeighboringProvinces(i)).setWasteland(CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland());
                        }
                        else if (this.getProvinceID() < this.getNeighboringProvinces(i)) {
                            this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
                        }
                        else {
                            CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
                        }
                    }
                    else if (this.getWasteland() < 0) {
                        if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() < 0) {
                            if (this.getProvinceID() < this.getNeighboringProvinces(i)) {
                                this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder(CFG.getMetProvince(this.getProvinceID()) || CFG.getMetProvince(this.getNeighboringProvinces(i)), this.getProvinceID());
                            }
                            else {
                                CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder(CFG.getMetProvince(this.getProvinceID()) || CFG.getMetProvince(this.getNeighboringProvinces(i)), this.getProvinceID());
                            }
                        }
                        else if (this.getProvinceID() < this.getNeighboringProvinces(i)) {
                            this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder(CFG.getMetProvince(this.getProvinceID()) || CFG.getMetProvince(this.getNeighboringProvinces(i)), this.getProvinceID());
                        }
                        else {
                            CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder(CFG.getMetProvince(this.getProvinceID()) || CFG.getMetProvince(this.getNeighboringProvinces(i)), this.getProvinceID());
                        }
                    }
                    else {
                        this.setWasteland(this.getWasteland());
                        if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() >= 0) {
                            CFG.game.getProvince(this.getNeighboringProvinces(i)).setWasteland(CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland());
                        }
                    }
                }
                catch (NullPointerException ex) {
                    if (this.getProvinceID() < this.getNeighboringProvinces(i)) {
                        this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
                    }
                    else {
                        CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
                    }
                    CFG.exceptionStack(ex);
                }
            }
        }
        else {
            for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                if (this.getProvinceID() < this.getNeighboringProvinces(i)) {
                    this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
                }
                else {
                    CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
                }
            }
        }
    }
    
    protected final void updateProvinceBorder_OwnerAnimation() {
        for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
            if (this.getProvinceID() < this.getNeighboringProvinces(i)) {
                this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder_OwnerAnimation(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
            }
            else {
                CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder_OwnerAnimation(this.getCivID() != CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID(), this.getProvinceID());
            }
        }
    }
    
    protected final void addCiv(final int iCivID, final int iArmy) {
        this.saveProvinceData.lArmies.add(new Province_Army(iCivID, iArmy, this.getProvinceID()));
        this.saveProvinceData.iCivsSize = this.saveProvinceData.lArmies.size();
        if (this.getCivsSize() > 1 && iArmy > 0) {
            CFG.game.getCiv(iCivID).addArmyInAnotherProvince(this.getProvinceID());
            for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                if (CFG.game.isPlayerAlly_FogOfWarCheck(CFG.game.getPlayer(i).getCivID(), iCivID)) {
                    this.updateFogOfWar(i);
                }
            }
            this.updateDrawArmy();
        }
    }
    
    protected final void removeCiv(final int i) {
        this.saveProvinceData.lArmies.remove(i);
        this.saveProvinceData.iCivsSize = this.saveProvinceData.lArmies.size();
        this.updateDrawArmy();
    }
    
    protected final void build_ArmyInAnotherProvince() {
        if (this.getCivsSize() > 1) {
            for (int i = 1; i < this.getCivsSize(); ++i) {
                CFG.game.getCiv(this.getCivID(i)).addArmyInAnotherProvince(this.getProvinceID());
            }
        }
    }
    
    protected final void addArmy(final int iCivID, final int iArmy) {
        this.addCiv(iCivID, iArmy);
    }
    
    protected final void resetArmies(final int iArmy) {
        final int nCivID = this.getCivID();
        for (int i = 0; i < this.saveProvinceData.lArmies.size(); ++i) {
            CFG.game.getCiv(this.saveProvinceData.lArmies.get(i).getCivID()).setNumOfUnits(CFG.game.getCiv(this.saveProvinceData.lArmies.get(i).getCivID()).getNumOfUnits() - this.saveProvinceData.lArmies.get(i).getArmy());
        }
        this.saveProvinceData.lArmies.clear();
        this.saveProvinceData.lArmies.add(new Province_Army(nCivID, iArmy, this.getProvinceID()));
        this.saveProvinceData.iCivsSize = this.saveProvinceData.lArmies.size();
        this.saveProvinceData.iDefensivePosition = -1;
    }
    
    protected final void resetArmies_NewGame(final int iArmy) {
        final int nCivID = this.getCivID();
        this.saveProvinceData.lArmies.clear();
        this.saveProvinceData.lArmies.add(new Province_Army(nCivID, iArmy, this.getProvinceID()));
        this.saveProvinceData.iCivsSize = this.saveProvinceData.lArmies.size();
        this.saveProvinceData.iDefensivePosition = -1;
    }
    
    protected final void updateArmy(final int iArmy) {
        this.saveProvinceData.lArmies.get(0).setArmy(iArmy, this.getProvinceID());
        this.saveProvinceData.iDefensivePosition = -1;
    }
    
    protected final void updateArmy(final int iCivID, final int iArmy) {
        if (iArmy <= 0 && iCivID != this.saveProvinceData.lArmies.get(0).getCivID()) {
            this.removeArmy(iCivID);
            return;
        }
        for (int i = 0; i < this.saveProvinceData.iCivsSize; ++i) {
            if (this.saveProvinceData.lArmies.get(i).getCivID() == iCivID) {
                this.saveProvinceData.lArmies.get(i).setArmy(iArmy, this.getProvinceID());
                if (i == 0) {
                    this.saveProvinceData.iDefensivePosition = -1;
                }
                return;
            }
        }
        this.addArmy(iCivID, iArmy);
    }
    
    protected final int getArmyCivID(final int nCivID) {
        for (int i = 0; i < this.saveProvinceData.iCivsSize; ++i) {
            if (this.saveProvinceData.lArmies.get(i).getCivID() == nCivID) {
                return this.saveProvinceData.lArmies.get(i).getArmy();
            }
        }
        return 0;
    }
    
    protected final void removeArmy(final int iCivID) {
        for (int i = 0; i < this.saveProvinceData.iCivsSize; ++i) {
            if (this.saveProvinceData.lArmies.get(i).getCivID() == iCivID) {
                this.removeCiv(i);
                CFG.game.getCiv(iCivID).removeArmyInAnotherProvince(this.iProvinceID);
                for (int j = 0; j < CFG.game.getPlayersSize(); ++j) {
                    if (CFG.game.isPlayerAlly_FogOfWarCheck(CFG.game.getPlayer(j).getCivID(), iCivID)) {
                        this.updateFogOfWar(j);
                    }
                }
                break;
            }
        }
    }
    
    protected final void removeArmy_ID(final int nID) {
        try {
            CFG.game.getCiv(this.getCivID(nID)).removeArmyInAnotherProvince(this.iProvinceID);
            this.removeCiv(nID);
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final void addCity(final City oCity) {
        this.lCities.add(oCity);
        this.iCitiesSize = this.lCities.size();
    }
    
    protected final City getCity(final int i) {
        return this.lCities.get(i);
    }
    
    protected final int getCitiesSize() {
        return this.iCitiesSize;
    }
    
    protected final void clearCities() {
        this.lCities = new ArrayList<City>();
        this.iCitiesSize = 0;
    }
    
    protected final boolean getDrawCities() {
        return this.drawCities;
    }
    
    protected final void setDrawCities(final boolean drawCities) {
        this.drawCities = drawCities;
    }
    
    protected final void addMountain(final Mountain oMountain) {
        this.lMountains.add(oMountain);
    }
    
    protected final Mountain getMountain(final int i) {
        return this.lMountains.get(i);
    }
    
    protected final int getMountainsSize() {
        return this.lMountains.size();
    }
    
    protected final void addWonder(final Wonder oWonder) {
        this.lWonders.add(oWonder);
        this.iWondersSize = this.lWonders.size();
    }
    
    protected final Wonder getWonder(final int i) {
        return this.lWonders.get(i);
    }
    
    protected final int getWonderSize() {
        return this.iWondersSize;
    }
    
    protected final int getMinX() {
        return this.iMinX * CFG.map.getMapBG().getMapScale();
    }
    
    protected final int getMaxX() {
        return this.iMaxX * CFG.map.getMapBG().getMapScale();
    }
    
    protected final int getMinY() {
        return this.iMinY * CFG.map.getMapBG().getMapScale();
    }
    
    protected final int getMaxY() {
        return this.iMaxY * CFG.map.getMapBG().getMapScale();
    }
    
    protected final int getPointsX(final int i) {
        return this.lPointsX.get(i) * CFG.map.getMapBG().getMapScale();
    }
    
    protected final int getPointsY(final int i) {
        return this.lPointsY.get(i) * CFG.map.getMapBG().getMapScale();
    }
    
    protected final void setPoints(final List<Short> nPointsX, final List<Short> nPointsY) {
        this.lPointsX.clear();
        this.lPointsY.clear();
        for (int i = 0; i < nPointsX.size(); ++i) {
            this.lPointsX.add((short)nPointsX.get(i));
            this.lPointsY.add((short)nPointsY.get(i));
        }
        this.iPointsSize = this.lPointsX.size();
        final short shortValue = this.lPointsX.get(0);
        this.iMaxX = shortValue;
        this.iMinX = shortValue;
        final short shortValue2 = this.lPointsY.get(0);
        this.iMaxY = shortValue2;
        this.iMinY = shortValue2;
        for (int i = 0, iSize = this.lPointsX.size(); i < iSize; ++i) {
            if (this.iMinX > this.lPointsX.get(i)) {
                this.iMinX = this.lPointsX.get(i);
            }
            if (this.iMaxX < this.lPointsX.get(i)) {
                this.iMaxX = this.lPointsX.get(i);
            }
            if (this.iMinY > this.lPointsY.get(i)) {
                this.iMinY = this.lPointsY.get(i);
            }
            if (this.iMaxY < this.lPointsY.get(i)) {
                this.iMaxY = this.lPointsY.get(i);
            }
        }
    }
    
    protected final int getCenterX() {
        return this.iCenterX * CFG.map.getMapBG().getMapScale();
    }
    
    protected final int getCenterY() {
        return this.iCenterY * CFG.map.getMapBG().getMapScale();
    }
    
    protected final int getCenterX_Real() {
        return this.iCenterX;
    }
    
    protected final int getCenterY_Real() {
        return this.iCenterY;
    }
    
    protected final int getShiftX() {
        return this.iShiftX;
    }
    
    protected final int getShiftY() {
        return this.iShiftY;
    }
    
    protected final int getPointsSize() {
        return this.iPointsSize;
    }
    
    protected final int getNeighboringProvincesSize() {
        return this.iNeighboringProvincesSize;
    }
    
    protected final int getNeighboringSeaProvincesSize() {
        return this.iNeighboringSeaProvincesSize;
    }
    
    protected final void addNeighboringProvince(final int nProvinceID) {
        this.lNeighboringProvinces.add((short)nProvinceID);
        this.iNeighboringProvincesSize = this.lNeighboringProvinces.size();
    }
    
    protected final void removeNeighboringProvince(final int nProvinceID) {
        for (int i = 0; i < this.iNeighboringProvincesSize; ++i) {
            if (nProvinceID == this.getNeighboringProvinces(i)) {
                this.lNeighboringProvinces.remove(i);
                this.iNeighboringProvincesSize = this.lNeighboringProvinces.size();
                return;
            }
        }
    }
    
    protected final int getBasinID() {
        return this.iBasin;
    }
    
    protected final void setBasin(final int iBasin) {
        this.iBasin = iBasin;
    }
    
    protected final void addNeighboringSeaProvince(final int nProvinceID) {
        this.lNeighboringSeaProvinces.add((short)nProvinceID);
        this.iNeighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size();
    }
    
    protected final void removeNeighboringSeaProvince(final int nProvinceID) {
        for (int i = 0; i < this.iNeighboringSeaProvincesSize; ++i) {
            if (nProvinceID == this.getNeighboringSeaProvinces(i)) {
                this.lNeighboringSeaProvinces.remove(i);
                this.iNeighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size();
                return;
            }
        }
    }
    
    protected final int getNeighboringProvinces(final int i) {
        return this.lNeighboringProvinces.get(i);
    }
    
    protected final int getNeighboringSeaProvinces(final int i) {
        return this.lNeighboringSeaProvinces.get(i);
    }
    
    protected final boolean getBelowZero() {
        return this.belowZeroPosX;
    }
    
    protected final List<Province_Border> getProvinceBordersLandByLand() {
        return this.lProvinceBordersLandByLand;
    }
    
    protected final Province_Border getProvinceBordersLandByLand(final int withProvinceID) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (withProvinceID == this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) {
                return this.lProvinceBordersLandByLand.get(i);
            }
        }
        return new Province_Border(0, new ArrayList<Short>(), new ArrayList<Short>());
    }
    
    protected final List<Province_Border> getProvinceBordersLandBySea() {
        return this.lProvinceBordersLandBySea;
    }
    
    protected final void addProvinceBorder(final int withProvinceID, final List<Short> nPointsX, final List<Short> nPointsY) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (withProvinceID == this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) {
                return;
            }
        }
        for (int i = 0; i < this.iProvinceBordersLandBySeaSize; ++i) {
            if (withProvinceID == this.lProvinceBordersLandBySea.get(i).getWithProvinceID()) {
                return;
            }
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            if (withProvinceID == this.lProvinceBordersSeaBySea.get(i).getWithProvinceID()) {
                return;
            }
        }
        if (this.lProvinceBordersLandByLand == null) {
            this.lProvinceBordersLandByLand = new ArrayList<Province_Border>();
        }
        this.lProvinceBordersLandByLand.add(new Province_Border(withProvinceID, nPointsX, nPointsY));
        this.iProvinceBordersLandByLandSize = this.lProvinceBordersLandByLand.size();
        this.lProvinceBordersLandByLand.get(this.iProvinceBordersLandByLandSize - 1).updateDrawProvinceBorder(this.getProvinceID());
    }
    
    protected final void removeProvinceBorder(final int withProvinceID) {
        for (int i = 0; i < this.iProvinceBordersLandByLandSize; ++i) {
            if (withProvinceID == this.lProvinceBordersLandByLand.get(i).getWithProvinceID()) {
                this.lProvinceBordersLandByLand.remove(i);
                this.iProvinceBordersLandByLandSize = this.lProvinceBordersLandByLand.size();
                return;
            }
        }
        for (int i = 0; i < this.iProvinceBordersLandBySeaSize; ++i) {
            if (withProvinceID == this.lProvinceBordersLandBySea.get(i).getWithProvinceID()) {
                this.lProvinceBordersLandBySea.remove(i);
                this.iProvinceBordersLandBySeaSize = this.lProvinceBordersLandBySea.size();
                return;
            }
        }
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            if (withProvinceID == this.lProvinceBordersSeaBySea.get(i).getWithProvinceID()) {
                this.lProvinceBordersSeaBySea.remove(i);
                this.iProvinceBordersSeaBySeaSize = this.lProvinceBordersSeaBySea.size();
                return;
            }
        }
    }
    
    protected final Province_Border getProvinceBordersLandBySea(final int withProvinceID) {
        for (int i = 0; i < this.iProvinceBordersLandBySeaSize; ++i) {
            if (withProvinceID == this.lProvinceBordersLandBySea.get(i).getWithProvinceID()) {
                return this.lProvinceBordersLandBySea.get(i);
            }
        }
        Gdx.app.error("AoC - Province", "lProvinceBordersLandBySea: " + this.iProvinceID + " - " + withProvinceID);
        return new Province_Border(0, new ArrayList<Short>(), new ArrayList<Short>());
    }
    
    protected final int getProvinceBordersLandBySea_ID(final int withProvinceID) {
        for (int i = 0; i < this.iProvinceBordersLandBySeaSize; ++i) {
            if (withProvinceID == this.lProvinceBordersLandBySea.get(i).getWithProvinceID()) {
                return i;
            }
        }
        Gdx.app.error("AoC - Province", "getProvinceBordersLandBySea_ID: " + this.iProvinceID + " - " + withProvinceID);
        return -1;
    }
    
    protected final List<Province_Border> getProvinceBordersSeaBySea() {
        return this.lProvinceBordersSeaBySea;
    }
    
    protected final Province_Border getProvinceBordersSeaBySea(final int withProvinceID) {
        for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; ++i) {
            if (withProvinceID == this.lProvinceBordersSeaBySea.get(i).getWithProvinceID()) {
                return this.lProvinceBordersSeaBySea.get(i);
            }
        }
        Gdx.app.error("AoC - Province", "getProvinceBordersSeaBySea: " + this.iProvinceID + " - " + withProvinceID);
        return new Province_Border(0, new ArrayList<Short>(), new ArrayList<Short>());
    }
    
    protected final int getTranslateProvincePosX() {
        return this.iTranslateProvincePosX;
    }
    
    protected final void setTranslateProvincePosX(final int iTranslateProvincePosX) {
        this.iTranslateProvincePosX = iTranslateProvincePosX;
    }
    
    protected final boolean getDrawProvince() {
        return this.drawProvince;
    }
    
    protected final void setDrawProvince(final boolean drawProvince) {
        this.drawProvince = drawProvince;
    }
    
    protected final int getCivsSize() {
        return this.saveProvinceData.iCivsSize;
    }
    
    protected final int getArmyWidth(final int i) {
        return this.saveProvinceData.lArmies.get(i).getArmyWidth();
    }
    
    protected final void updateArmyWidth(final int i) {
        this.saveProvinceData.lArmies.get(i).updateArmyWidth_Just(i);
    }
    
    protected final void updateArmyWidth_ALL() {
        try {
            if (CFG.menuManager.getInGameView()) {
                CFG.game.addLoadArmiesWidth_ErrorIDs(this.getProvinceID());
            }
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final Province_Army getArmy_Obj(final int i) {
        return this.saveProvinceData.lArmies.get(i);
    }
    
    protected final int getArmy(final int i) {
        return this.saveProvinceData.lArmies.get(i).getArmy();
    }
    
    protected final int getProvinceBordersLandByLandSize() {
        return this.iProvinceBordersLandByLandSize;
    }
    
    protected final int getProvinceBordersLandBySeaSize() {
        return this.iProvinceBordersLandBySeaSize;
    }
    
    protected final int getProvinceBordersSeaBySeaSize() {
        return this.iProvinceBordersSeaBySeaSize;
    }
    
    protected final void setShiftArmyX(final int iShiftArmyX) {
        this.iShiftX = iShiftArmyX;
    }
    
    protected final void setShiftArmyY(final int iShiftArmyY) {
        this.iShiftY = iShiftArmyY;
    }
    
    protected final boolean getSeaProvince() {
        return this.seaProvince;
    }
    
    protected final void setFromCivID(final int iFromCivID) {
        this.iFromCivID = iFromCivID;
        this.updateColorTime = true;
    }
    
    protected final int getContinent() {
        return this.iContinentID;
    }
    
    protected final void setContinent(final int iContinentID) {
        this.iContinentID = iContinentID;
    }
    
    protected final int getRegion() {
        return this.iRegionID;
    }
    
    protected final void setRegion(final int iRegionID) {
        this.iRegionID = iRegionID;
    }
    
    protected final int getWasteland() {
        return this.saveProvinceData.wastelandLevel;
    }
    
    protected final void setWasteland(final int wastelandLevel) {
        this.saveProvinceData.wastelandLevel = wastelandLevel;
        for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
            if (this.getProvinceID() < this.getNeighboringProvinces(i)) {
                if (!CFG.getMetProvince(this.getProvinceID()) || !CFG.getMetProvince(this.getNeighboringProvinces(i))) {
                    if (CFG.getMetProvince(this.getProvinceID()) || CFG.getMetProvince(this.getNeighboringProvinces(i))) {
                        this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder_Just(true, this.getNeighboringProvinces(i));
                    }
                    else {
                        this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder_Just(false, this.getNeighboringProvinces(i));
                    }
                }
                else if (wastelandLevel >= 0) {
                    this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder_Just(CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() < 0, this.getNeighboringProvinces(i));
                }
                else if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() >= 0) {
                    this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder_Just(true, this.getNeighboringProvinces(i));
                }
                else {
                    this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsCivilizationBorder_Just(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID() != CFG.game.getProvince(this.getProvinceID()).getCivID(), this.getNeighboringProvinces(i));
                }
                if (!CFG.getMetProvince(this.getProvinceID()) || !CFG.getMetProvince(this.getNeighboringProvinces(i))) {
                    this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsWastelandBorder(false, this.getProvinceID());
                }
                else {
                    this.getProvinceBordersLandByLand(this.getNeighboringProvinces(i)).setIsWastelandBorder(wastelandLevel >= 0 || CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() >= 0, this.getProvinceID());
                }
            }
            else {
                if (!CFG.getMetProvince(this.getProvinceID()) || !CFG.getMetProvince(this.getNeighboringProvinces(i))) {
                    if (CFG.getMetProvince(this.getProvinceID()) || CFG.getMetProvince(this.getNeighboringProvinces(i))) {
                        CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder_Just(true, this.getNeighboringProvinces(i));
                    }
                    else {
                        CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder_Just(false, this.getNeighboringProvinces(i));
                    }
                }
                else if (wastelandLevel >= 0) {
                    CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder_Just(CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() < 0, this.getNeighboringProvinces(i));
                }
                else if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() >= 0) {
                    CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder_Just(true, this.getNeighboringProvinces(i));
                }
                else {
                    CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsCivilizationBorder_Just(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID() != CFG.game.getProvince(this.getProvinceID()).getCivID(), this.getNeighboringProvinces(i));
                }
                if (!CFG.getMetProvince(this.getProvinceID()) || !CFG.getMetProvince(this.getNeighboringProvinces(i))) {
                    CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsWastelandBorder(false, this.getProvinceID());
                }
                else {
                    CFG.game.getProvince(this.getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getProvinceID()).setIsWastelandBorder(wastelandLevel >= 0 || CFG.game.getProvince(this.getNeighboringProvinces(i)).getWasteland() >= 0, this.getProvinceID());
                }
            }
        }
        CFG.game.setUpdateProvincesInView(true);
    }
    
    protected final String getName() {
        if (this.sProvinceName.length() == 0 && this.getCitiesSize() > 0) {
            return this.getCity(0).getCityName();
        }
        return this.sProvinceName;
    }
    
    protected final void setName(final String sProvinceName) {
        this.sProvinceName = sProvinceName;
    }
    
    protected final void setLevelOfPort(final int iPort) {
        this.saveProvinceData.iPort = iPort;
        if (iPort > 0) {
            this.setDrawCities(true);
            if (this.getCivRegionID() >= 0 && this.getCivID() > 0) {
                try {
                    CFG.game.getCiv(this.getCivID()).getCivRegion(this.getCivRegionID()).setSeaAccess_HavePort(true);
                }
                catch (IndexOutOfBoundsException ex) {}
            }
        }
    }
    
    protected final int getLevelOfFarm() {
        return this.saveProvinceData.iFarm;
    }
    
    protected final void setLevelOfFarm(final int iFarm) {
        this.saveProvinceData.iFarm = iFarm;
    }
    
    protected final int getLevelOfWorkshop() {
        return this.saveProvinceData.iWorkshop;
    }
    
    protected final void setLevelOfWorkshop(final int iWorkshop) {
        this.saveProvinceData.iWorkshop = iWorkshop;
    }
    
    protected final int getLevelOfLibrary() {
        return this.saveProvinceData.iLibrary;
    }
    
    protected final void setLevelOfLibrary(final int iLibrary) {
        this.saveProvinceData.iLibrary = iLibrary;
    }
    
    protected final int getLevelOfArmoury() {
        return this.saveProvinceData.iArmoury;
    }
    
    protected final void setLevelOfArmoury(final int iArmoury) {
        this.saveProvinceData.iArmoury = iArmoury;
        if (this.saveProvinceData.iArmoury > 0) {
            this.setDrawCities(true);
        }
    }
    
    protected final int getLevelOfSupply() {
        return this.saveProvinceData.iSupply;
    }
    
    protected final void setLevelOfSupply(final int iSupply) {
        this.saveProvinceData.iSupply = iSupply;
    }
    
    protected final int getPortShiftX() {
        try {
            return this.provincePort.getShiftX();
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
            return 0;
        }
    }
    
    protected final int getPortShiftY() {
        try {
            return this.provincePort.getShiftY();
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
            return 0;
        }
    }
    
    protected final int getLevelOfPort() {
        return this.saveProvinceData.iPort;
    }
    
    protected final void setLevelOfFort(final int iFort) {
        this.saveProvinceData.iFort = iFort;
    }
    
    protected final void setLevelOfWatchTower(final int iWatchTower) {
        this.saveProvinceData.iWatchTower = iWatchTower;
    }
    
    protected final int getLevelOfWatchTower() {
        return this.saveProvinceData.iWatchTower;
    }
    
    protected final int getLevelOfFort() {
        return this.saveProvinceData.iFort;
    }
    
    protected final boolean getIsCapital() {
        return this.saveProvinceData.isCapital && CFG.game.getCiv(this.getCivID()).getCapitalProvinceID() == this.getProvinceID();
    }
    
    protected final boolean getIsCapital_Just() {
        return this.saveProvinceData.isCapital;
    }
    
    protected final void setIsCapital(final boolean isCapital) {
        this.saveProvinceData.isCapital = isCapital;
    }
    
    protected final void removeCapitalCityIcon() {
        for (int i = 0; i < this.getCitiesSize(); ++i) {
            if (this.getCity(i).getCityLevel() == CFG.getEditorCityLevel(0)) {
                this.getCity(i).setCityLevel(CFG.getEditorCityLevel(1));
            }
        }
    }
    
    protected final Province_Population getPopulationData() {
        return this.saveProvinceData.oPopulation;
    }
    
    protected final void setPopulationData(final Province_Population nProvince_Population) {
        this.saveProvinceData.oPopulation = nProvince_Population;
    }
    
    protected final void buildProvinceCore() {
        this.saveProvinceData.oProvinceCore = null;
        this.saveProvinceData.oProvinceCore = new Province_Core();
        if (this.getCivID() > 0) {
            this.saveProvinceData.oProvinceCore.addNewCore(this.getCivID(), Game_Calendar.TURN_ID);
            this.saveProvinceData.oProvinceCore.increaseOwnership(this.getCivID(), this.getProvinceID());
        }
    }
    
    protected final void resetCore() {
        this.saveProvinceData.oProvinceCore = null;
        this.saveProvinceData.oProvinceCore = new Province_Core();
    }
    
    protected final Province_Core getCore() {
        return this.saveProvinceData.oProvinceCore;
    }
    
    protected final void updateProvincePopulationLosses(int nLosses, final float fLossesModifier) {
        nLosses = (int)Math.ceil(nLosses * fLossesModifier);
        final int nStartPopulation = this.getPopulationData().getPopulation();
        if (this.getPopulationData().getPopulation() > 92) {
            for (int i = 0; i < this.getPopulationData().getNationalitiesSize(); ++i) {
                this.getPopulationData().setPopulationOfCivID(this.getPopulationData().getCivID(i), (int)Math.ceil(this.getPopulationData().getPopulationID(i) - this.getPopulationData().getPopulationID(i) / (float)nStartPopulation * nLosses));
            }
        }
    }
    
    protected final void updateProvinceEconomyLosses(int nLosses, final float fLossesModifier) {
        nLosses = (int)Math.ceil(nLosses * fLossesModifier);
        this.setEconomy(this.getEconomy() - nLosses);
    }
    
    protected final int getEconomy() {
        return this.saveProvinceData.iEconomy;
    }
    
    protected final void setEconomy(final int iEconomy) {
        this.saveProvinceData.iEconomy = iEconomy;
        if (this.saveProvinceData.iEconomy < 99) {
            this.saveProvinceData.iEconomy = 99;
        }
    }
    
    protected final int getProvinceID() {
        return this.iProvinceID;
    }
    
    protected final void initProvinceArmyBoxes() {
        if (this.lProvince_ArmyBoxes == null) {
            this.lProvince_ArmyBoxes = new ArrayList<Province_ArmyBox>();
        }
    }
    
    protected final List<Province_ArmyBox> getProvinceArmyBoxes() {
        return this.lProvince_ArmyBoxes;
    }
    
    protected final void setProvinceArmyBoxes(final List<Province_ArmyBox> nSet) {
        this.lProvince_ArmyBoxes = nSet;
    }
    
    protected final boolean getIsSupplied() {
        try {
            return CFG.game.getCiv(this.getCivID()).getCivRegion(this.getCivRegionID()).getIsSupplied();
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
            return true;
        }
        catch (NullPointerException ex2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
            return true;
        }
    }
    
    protected final int getCivRegionID() {
        return this.iCivRegionID;
    }
    
    protected final void setCivRegionID(final int iCivRegionID) {
        this.iCivRegionID = iCivRegionID;
    }
    
    protected final void setTerrainTypeID(final int iTerrainTypeID) {
        this.iTerrainTypeID = iTerrainTypeID;
    }
    
    protected final int getTerrainTypeID() {
        return this.iTerrainTypeID;
    }
    
    protected final float getGrowthRate_Population() {
        return this.fPopulationGrowthRate;
    }
    
    protected final float getGrowthRate_Population_WithFarm() {
        return this.fPopulationGrowthRate + BuildingsManager.getFarm_GrowthRateBonus(this.getLevelOfFarm());
    }
    
    protected final float getGrowthRate_NewColony() {
        return this.saveProvinceData.iNewColonyBonus * (0.005f + 0.0125f * this.getGrowthRate_Population());
    }
    
    protected final float getGrowthRate_Population_WithFarm_WithTerrain() {
        return Math.max(this.fPopulationGrowthRate + BuildingsManager.getFarm_GrowthRateBonus(this.getLevelOfFarm()) + CFG.terrainTypesManager.getPopulationGrowth(this.getTerrainTypeID()) + this.getGrowthRate_NewColony(), 0.02f);
    }
    
    protected final void setGrowthRate_Population(final float fPopulationGrowthRate) {
        this.fPopulationGrowthRate = fPopulationGrowthRate;
    }
    
    protected final float getDevelopmentLevel() {
        return this.saveProvinceData.fDevelopmentLevel;
    }
    
    protected final void setDevelopmentLevel(final float nDevelopmentLevel) {
        this.saveProvinceData.fDevelopmentLevel = nDevelopmentLevel;
        if (this.saveProvinceData.fDevelopmentLevel > CFG.game.getCiv(this.getCivID()).getTechnologyLevel()) {
            this.saveProvinceData.fDevelopmentLevel = CFG.game.getCiv(this.getCivID()).getTechnologyLevel();
        }
        else if (this.saveProvinceData.fDevelopmentLevel < 0.01f) {
            this.saveProvinceData.fDevelopmentLevel = 0.01f;
        }
    }
    
    protected final float getHappiness() {
        return this.saveProvinceData.fHappiness;
    }
    
    protected final void setHappiness(final float nHappiness) {
        this.saveProvinceData.fHappiness = nHappiness;
        if (this.saveProvinceData.fHappiness > 1.0f) {
            this.saveProvinceData.fHappiness = 1.0f;
        }
        else if (this.saveProvinceData.fHappiness < 0.0f) {
            this.saveProvinceData.fHappiness = 0.0f;
        }
    }
    
    protected final float getRevolutionaryRisk() {
        return this.saveProvinceData.fRevolutionaryRisk;
    }
    
    protected final void setRevolutionaryRisk(final float nRevolutionaryRisk) {
        if (nRevolutionaryRisk > 0.99f) {
            this.saveProvinceData.fRevolutionaryRisk = 0.99f;
        }
        else if (nRevolutionaryRisk < 0.0f) {
            this.saveProvinceData.fRevolutionaryRisk = 0.0f;
        }
        else {
            this.saveProvinceData.fRevolutionaryRisk = nRevolutionaryRisk;
        }
    }
    
    protected final int getPotential() {
        return this.iPotential;
    }
    
    protected final int getPotentialRegion() {
        try {
            return CFG.game.getCiv(this.getCivID()).getCivRegion(this.getCivRegionID()).iAveragePotential;
        }
        catch (IndexOutOfBoundsException ex) {
            return this.getPotential();
        }
        catch (NullPointerException ex2) {
            return this.getPotential();
        }
    }
    
    protected final int getRegion_NumOfProvinces() {
        try {
            return CFG.game.getCiv(this.getCivID()).getCivRegion(this.getCivRegionID()).getProvincesSize();
        }
        catch (IndexOutOfBoundsException ex) {
            return 1;
        }
        catch (NullPointerException ex2) {
            return 1;
        }
    }
    
    protected final int getPotentialModified(final int nCivID) {
        return (int)(this.iPotential * ((this.getTrueOwnerOfProvince() == nCivID) ? CFG.game.getCiv(nCivID).civGameData.civPersonality.VALUABLE_POTENTIAL_MODIFIED_OWN_LOST_PROVINCE : 1.0f));
    }
    
    protected final int getPotentialModified_WAR_MoveFrom(final int nCivID) {
        int nProvinces = 0;
        int nPotential = 0;
        boolean rebels = false;
        try {
            for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                if (CFG.game.getCivsAtWar(nCivID, CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID())) {
                    if (CFG.game.getCiv(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID()).getCivRegion(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivRegionID()).getProvincesSize() < CFG.game.getCiv(nCivID).civGameData.civPersonality.WAR_CLOSE_REGION_PROVINCES) {
                        nPotential += (int)(CFG.game.getProvince(this.getNeighboringProvinces(i)).getPotential() * CFG.game.getCiv(nCivID).civGameData.civPersonality.WAR_CLOSE_REGION_EXTRA_SCORE * ((CFG.game.getProvince(this.getNeighboringProvinces(i)).getTrueOwnerOfProvince() == nCivID) ? CFG.game.getCiv(nCivID).civGameData.civPersonality.VALUABLE_POTENTIAL_MODIFIED_OWN_LOST_PROVINCE : 1.0f));
                        ++nProvinces;
                    }
                    if (CFG.game.getProvince(this.getNeighboringProvinces(i)).isOccupied() && CFG.game.getCiv(CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID()).getIdeologyID() == CFG.ideologiesManager.REBELS_ID) {
                        rebels = true;
                    }
                }
            }
        }
        catch (NullPointerException ex) {
            return this.iPotential * (rebels ? 10 : 1);
        }
        catch (IndexOutOfBoundsException ex2) {
            return this.iPotential * (rebels ? 10 : 1);
        }
        if (nProvinces > 0) {
            return (this.iPotential + nPotential / nProvinces) * (rebels ? 10 : 1);
        }
        return this.iPotential * (rebels ? 10 : 1);
    }
    
    protected final int getPotentialModified_WAR_MoveTo(final int nCivID) {
        try {
            if (CFG.game.getCiv(this.getCivID()).getCivRegion(this.getCivRegionID()).getProvincesSize() < CFG.game.getCiv(nCivID).civGameData.civPersonality.WAR_CLOSE_REGION_PROVINCES) {
                return (int)(this.getPotential() * CFG.game.getCiv(nCivID).civGameData.civPersonality.WAR_CLOSE_REGION_EXTRA_SCORE * ((CFG.game.getCiv(this.getCivID()).getIdeologyID() == CFG.ideologiesManager.REBELS_ID) ? 10 : 1));
            }
            int ownProvinces = 0;
            int enemyProvinces = 0;
            for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
                if (CFG.game.isAlly(nCivID, CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID())) {
                    ++ownProvinces;
                }
                else if (CFG.game.getCivsAtWar(nCivID, CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID())) {
                    ++enemyProvinces;
                }
            }
            if (enemyProvinces > 1 && ownProvinces == 1) {
                return (int)(this.iPotential * 0.25f) * ((CFG.game.getCiv(this.getCivID()).getIdeologyID() == CFG.ideologiesManager.REBELS_ID) ? 10 : 1);
            }
            return this.iPotential * ((CFG.game.getCiv(this.getCivID()).getIdeologyID() == CFG.ideologiesManager.REBELS_ID) ? 10 : 1);
        }
        catch (NullPointerException ex) {
            return this.iPotential * ((CFG.game.getCiv(this.getCivID()).getIdeologyID() == CFG.ideologiesManager.REBELS_ID) ? 10 : 1);
        }
        catch (IndexOutOfBoundsException ex2) {
            return this.iPotential * ((CFG.game.getCiv(this.getCivID()).getIdeologyID() == CFG.ideologiesManager.REBELS_ID) ? 10 : 1);
        }
    }
    
    protected final void setPotential(final int iPotential) {
        this.iPotential = iPotential;
    }
    
    protected final void addPotential(final int iPotential) {
        this.iPotential += iPotential;
    }
    
    protected final int getDangerLevel() {
        return this.iDangerLevel;
    }
    
    protected final void setDangerLevel(final int iDangerLevel) {
        this.iDangerLevel = iDangerLevel;
    }
    
    protected final int getDangerLevel_WithArmy() {
        return this.iDangerLevel_WithArmy;
    }
    
    protected final void setDangerLevel_WithArmy(final int iDangerLevel_WithArmy) {
        this.iDangerLevel_WithArmy = iDangerLevel_WithArmy;
    }
    
    protected final void addDangerLevel(final int iDangerLevel) {
        this.iDangerLevel += iDangerLevel;
    }
    
    protected final int getRecruitableArmyPoints() {
        return this.iRecruitableArmyPoints;
    }
    
    protected final void buildRecruitableArmyPoints() {
        if (this.getCivID() == 0 || this.isOccupied()) {
            this.iRecruitableArmyPoints = 0;
        }
        else {
            this.iRecruitableArmyPoints = CFG.gameAction.getRecruitableArmy(this.getProvinceID(), this.getCivID());
            if (this.getLevelOfArmoury() > 0) {
                this.iRecruitableArmyPoints *= (int)1.25f;
            }
        }
    }
    
    protected final int getArmyWasRecruited() {
        return this.iArmyWasRecruited;
    }
    
    protected final void setArmyWasRecruited(final int iArmyWasRecruited) {
        this.iArmyWasRecruited = (byte)iArmyWasRecruited;
    }
    
    protected final int getNumOfNeighboringNeutralProvinces() {
        return this.iNumOfNeighboringNeutralProvinces;
    }
    
    protected final void setNumOfNeighboringNeutralProvinces(final int iNumOfNeighboringNeutralProvinces) {
        this.iNumOfNeighboringNeutralProvinces = (byte)iNumOfNeighboringNeutralProvinces;
    }
    
    protected final void incNumOfNeighboringNeutralProvinces() {
        ++this.iNumOfNeighboringNeutralProvinces;
    }
    
    protected final boolean getBordersWithEnemy() {
        return this.bordersWithEnemy;
    }
    
    protected final void setBordersWithEnemy(final boolean bordersWithEnemy) {
        this.bordersWithEnemy = bordersWithEnemy;
    }
    
    protected final int getWasAttacked() {
        return this.saveProvinceData.wasAttacked;
    }
    
    protected final void setWasAttacked(final int wasAttacked) {
        this.saveProvinceData.wasAttacked = (byte)Math.max(0, wasAttacked);
    }
    
    protected final int getWasConquered() {
        return this.saveProvinceData.wasConquered;
    }
    
    protected final void setWasConquered(final byte wasConquered) {
        if (wasConquered < 0) {
            this.saveProvinceData.wasConquered = 0;
        }
        else {
            this.saveProvinceData.wasConquered = wasConquered;
        }
    }
    
    protected final int getNeighbooringProvinceOfCivWasLost() {
        return this.saveProvinceData.neighbooringProvinceOfCivWasLost;
    }
    
    protected final void setNeighbooringProvinceOfCivWasLost(final byte neighbooringProvinceOfCivWasLost) {
        if (neighbooringProvinceOfCivWasLost < 0) {
            this.saveProvinceData.neighbooringProvinceOfCivWasLost = 0;
        }
        else {
            this.saveProvinceData.neighbooringProvinceOfCivWasLost = neighbooringProvinceOfCivWasLost;
        }
    }
    
    protected final boolean getIsPartOfHolyRomanEmpire() {
        return this.saveProvinceData.isPartOfHolyRomaEmpire;
    }
    
    protected final void setIsPartOfHolyRomanEmpire(final boolean isPartOfHolyRomaEmpire) {
        this.saveProvinceData.isPartOfHolyRomaEmpire = isPartOfHolyRomaEmpire;
    }
    
    protected final float getProvinceStability() {
        return this.fProvinceStability;
    }

    protected final void setProvinceStability(final float nProvinceStability) {
        this.fProvinceStability = nProvinceStability;
    }

    protected final void updateProvinceStability() {
        if (this.getCivID() == 0) {
            this.fProvinceStability = 1.0f;
            return;
        }
        this.fProvinceStability = 0.0f;
        this.fProvinceStability += this.updateStability_Score_Population();
        this.fProvinceStability -= this.updateStability_Score_RevRisk();
        this.fProvinceStability += this.updateStability_Score_Core();
        this.fProvinceStability += this.updateStability_Score_Occupied();
        if (this.fProvinceStability < 1.0f) {
            this.fProvinceStability += this.updateStability_Score_Army();
        }
        this.fProvinceStability = Math.min(this.fProvinceStability, 1.0f);
        this.fProvinceStability -= this.updateStability_Score_Disease();
        this.fProvinceStability = Math.max(this.fProvinceStability, 0.01f);
        if (!this.isOccupied() && CFG.game.getCiv(this.getCivID()).civGameData.civPersonality.MIN_PROVINCE_STABILITY > this.fProvinceStability && CFG.game.getCiv(this.getCivID()).civGameData.civPersonality.MIN_HAPPINESS_TO_ASSMILIATE_PROVINCE < this.getHappiness()) {
            CFG.game.getCiv(this.getCivID()).lProvincesWithLowStability.add(this.getProvinceID());
        }
    }
    
    protected final float updateStability_Score_Core() {
        if (this.getCore().getHaveACore(this.getCivID())) {
            return 0.05f;
        }
        return 0.0f;
    }
    
    protected final float updateStability_Score_Occupied() {
        if (this.isOccupied()) {
            return 0.45f * (0.85f + 0.2f * CFG.game.getCiv(this.getCivID()).getTechnologyLevel());
        }
        return 0.0f;
    }
    
    protected final float updateStability_Score_Disease() {
        if (this.saveProvinceData.provincePlague != null) {
            return 0.2f;
        }
        return 0.0f;
    }
    
    protected final float updateStability_Score_RevRisk() {
        return 0.2f * this.getRevolutionaryRisk() + ((this.saveProvinceData.iSupportRebelsSize > 0) ? 0.05f : 0.0f);
    }
    
    protected final float updateStability_Score_Happiness() {
        if (this.getHappiness() < 0.5f) {
            if (this.isOccupied()) {
                return 0.0f;
            }
            return -0.55f * (0.5f - this.getHappiness());
        }
        else {
            if (this.isOccupied()) {
                return 0.3f * this.getHappiness() / 2.0f;
            }
            return 0.3f * this.getHappiness();
        }
    }
    
    protected final float updateStability_Score_Army() {
        int tempNeighbooringArmy = 0;
        for (int i = 0; i < this.getNeighboringProvincesSize(); ++i) {
            if (CFG.game.getProvince(this.getNeighboringProvinces(i)).getCivID() == this.getCivID()) {
                tempNeighbooringArmy += CFG.game.getProvinceArmy(this.getNeighboringProvinces(i));
            }
        }
        return 0.65f * Math.min((CFG.game.getProvinceArmy(this.getProvinceID()) + tempNeighbooringArmy * 0.185f) / (this.getPopulationData().getPopulation() / 15.97254f), 1.0f);
    }
    
    protected final float updateStability_Score_Population() {
        float out = 0.0f;
        int nOurPeople = 0;
        int largestGroup = 0;
        int totalPop = 0;
        for (int j = 0; j < this.getPopulationData().getNationalitiesSize(); ++j) {
            if (this.getPopulationData().getCivID(j) == this.getCivID()) {
                nOurPeople += this.getPopulationData().getPopulationID(j);
            }
            else if (this.getPopulationData().getCivID(j) == 0) {
                nOurPeople += (int)(this.getPopulationData().getPopulationID(j) * 0.75f);
            }
            else if (largestGroup < this.getPopulationData().getPopulationID(j)) {
                largestGroup = this.getPopulationData().getPopulationID(j);
            }
            totalPop += this.getPopulationData().getPopulationID(j);
        }
        if (nOurPeople < largestGroup) {
            out += 0.215f * (nOurPeople / (float)largestGroup);
        }
        else {
            out += 0.215f * (largestGroup / (float)nOurPeople);
        }
        out += 1.275f * (nOurPeople / (float)totalPop) * (0.725f + 0.275f * this.getHappiness());
        return out;
    }
    
    protected final int getIsNotSuppliedForXTurns() {
        return this.saveProvinceData.isNotSuppliedForXTurns;
    }
    
    protected final void setIsNotSuppliedForXTurns(final int isNotSuppliedForXTurns) {
        this.saveProvinceData.isNotSuppliedForXTurns = isNotSuppliedForXTurns;
    }
    
    protected final void updateIsNotSuppliedForXTurns() {
        if (this.getIsSupplied() || CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.getCivID()).getIdeologyID()).REVOLUTIONARY) {
            this.saveProvinceData.isNotSuppliedForXTurns = -1;
        }
        else {
            final Save_Provinces_GameData saveProvinceData = this.saveProvinceData;
            ++saveProvinceData.isNotSuppliedForXTurns;
            CFG.game.getCiv(this.getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_ProvincesNotSupplied(this.getCivID(), this.getProvinceID()));
            if (this.saveProvinceData.isNotSuppliedForXTurns > 2) {
                for (int i = this.getCivsSize() - 1; i >= 0; --i) {
                    if (this.getArmy(i) > 0) {
                        int armyStrave = (int)Math.max(Math.ceil(this.getArmy(i) * 0.04f * (this.saveProvinceData.isNotSuppliedForXTurns - 2)), 10.0);
                        armyStrave = Math.min(armyStrave, this.getArmy(i));
                        if (armyStrave > 0) {
                            CFG.game.getCiv(this.getCivID(i)).setNumOfUnits(CFG.game.getCiv(this.getCivID(i)).getNumOfUnits() - armyStrave);
                            this.updateArmy(this.getCivID(i), this.getArmy(i) - armyStrave);
                            CFG.game.getCiv(this.getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_ProvincesNotSupplied_Straves(this.getCivID(), this.getProvinceID(), armyStrave));
                        }
                    }
                }
            }
            if (this.saveProvinceData.isNotSuppliedForXTurns >= 10 && this.isOccupied() && CFG.game.getProvinceArmy(this.getProvinceID()) <= 0) {
                CFG.game.getCiv(this.getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_ProvincesNotSupplied_LostControl(this.getCivID(), this.getProvinceID()));
                CFG.game.getCiv(this.getTrueOwnerOfProvince()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_ProvincesNotSupplied_LostControl_EnemyLost(this.getCivID(), this.getProvinceID()));
                this.resetArmies(0);
                this.setCivID(this.getTrueOwnerOfProvince(), false, true);
                this.saveProvinceData.isNotSuppliedForXTurns = -1;
            }
        }
    }
    
    protected final void updateDefensivePosition() {
        if (this.isOccupied() || !this.getIsSupplied()) {
            this.saveProvinceData.iDefensivePosition = 0;
        }
        else if (this.getArmy(0) > 0) {
            final Save_Provinces_GameData saveProvinceData = this.saveProvinceData;
            ++saveProvinceData.iDefensivePosition;
            if (this.saveProvinceData.iDefensivePosition > 50) {
                this.saveProvinceData.iDefensivePosition = 50;
            }
        }
        else {
            this.saveProvinceData.iDefensivePosition = 0;
        }
    }
    
    protected final int getDefensivePosition() {
        return Math.max(this.saveProvinceData.iDefensivePosition, 0);
    }
    
    protected final void updateNewColony() {
        if (this.saveProvinceData.iNewColonyBonus > 0) {
            final Save_Provinces_GameData saveProvinceData = this.saveProvinceData;
            --saveProvinceData.iNewColonyBonus;
        }
    }
    
    protected final boolean civSupportsRebels(final int nCivID) {
        for (int i = this.saveProvinceData.iSupportRebelsSize - 1; i >= 0; --i) {
            if (this.saveProvinceData.lSupportRebels.get(i).iByCivID == nCivID) {
                return true;
            }
        }
        return false;
    }
    
    protected final Province_SupportRebels_Help addSupportRebels(final Province_SupportRebels nData) {
        int i = this.saveProvinceData.iSupportRebelsSize - 1;
        while (i >= 0) {
            if (this.saveProvinceData.lSupportRebels.get(i).iByCivID == nData.iByCivID && this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID == nData.iRebelsCivID) {
                if (this.saveProvinceData.lSupportRebels.get(i).iTurnsLeft + nData.iTurnsLeft > 35) {
                    final int out = 35 - this.saveProvinceData.lSupportRebels.get(i).iTurnsLeft;
                    this.saveProvinceData.lSupportRebels.get(i).iTurnsLeft = 35;
                    return new Province_SupportRebels_Help(out, true);
                }
                final Province_SupportRebels province_SupportRebels = this.saveProvinceData.lSupportRebels.get(i);
                province_SupportRebels.iTurnsLeft += nData.iTurnsLeft;
                return new Province_SupportRebels_Help(nData.iTurnsLeft, true);
            }
            else {
                --i;
            }
        }
        this.saveProvinceData.lSupportRebels.add(nData);
        this.saveProvinceData.iSupportRebelsSize = this.saveProvinceData.lSupportRebels.size();
        return new Province_SupportRebels_Help(nData.iTurnsLeft, nData.iTurnsLeft >= 35);
    }
    
    protected final void runSupportRebels() {
        final List<Integer> runCivs = new ArrayList<Integer>();
        for (int i = this.saveProvinceData.iSupportRebelsSize - 1; i >= 0; --i) {
            if (CFG.game.getCiv(this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID).getNumOfProvinces() > 0) {
                this.saveProvinceData.lSupportRebels.remove(i);
                this.saveProvinceData.iSupportRebelsSize = this.saveProvinceData.lSupportRebels.size();
            }
            else {
                final Province_SupportRebels province_SupportRebels = this.saveProvinceData.lSupportRebels.get(i);
                --province_SupportRebels.iTurnsLeft;
                boolean alreadyDone = false;
                for (int k = runCivs.size() - 1; k >= 0; --k) {
                    if (this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID == runCivs.get(k)) {
                        alreadyDone = true;
                        break;
                    }
                }
                if (!alreadyDone) {
                    runCivs.add(this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID);
                    int iNumOfSupporters = 0;
                    for (int j = this.saveProvinceData.iSupportRebelsSize - 1; j >= 0; --j) {
                        if (this.saveProvinceData.lSupportRebels.get(j).iRebelsCivID == this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID) {
                            ++iNumOfSupporters;
                        }
                    }
                    int popToAssimilate = 0;
                    final int ownerPop = 1 + this.getPopulationData().getPopulationOfCivID(this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID);
                    for (int l = 0; l < this.getPopulationData().getNationalitiesSize(); ++l) {
                        if (this.getPopulationData().getCivID(l) != this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID) {
                            popToAssimilate += this.getPopulationData().getPopulationID(l);
                        }
                    }
                    int assimilatedPop = 0;
                    int m = this.getPopulationData().getNationalitiesSize() - 1;
                    int tCurrentPopChange = 0;
                    while (m >= 0) {
                        if (this.getPopulationData().getCivID(m) != this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID) {
                            float tPerc = (0.00425f + (0.04971f + CFG.oR.nextInt(1087) / 10000.0f) * (ownerPop / (float)(popToAssimilate + ownerPop)) * this.getHappiness() * Math.min(1.0f - this.getDevelopmentLevel() / 3.75f, 1.0f)) * (1.0f + 0.025f * this.getRevolutionaryRisk()) * 0.8f;
                            tPerc *= DiplomacyManager.getSUPPORT_REBELS_ASSIMILATE_PERC(iNumOfSupporters);
                            tCurrentPopChange = (int)(this.getPopulationData().getPopulationID(m) * tPerc);
                            if (tCurrentPopChange == 0) {
                                tCurrentPopChange = CFG.oR.nextInt(2);
                            }
                            assimilatedPop += tCurrentPopChange;
                            this.getPopulationData().setPopulationOfCivID(this.getPopulationData().getCivID(m), this.getPopulationData().getPopulationID(m) - tCurrentPopChange);
                        }
                        --m;
                    }
                    this.getPopulationData().setPopulationOfCivID(this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID, this.getPopulationData().getPopulationOfCivID(this.saveProvinceData.lSupportRebels.get(i).iRebelsCivID) + assimilatedPop);
                }
                if (this.saveProvinceData.lSupportRebels.get(i).iTurnsLeft <= 0) {
                    this.saveProvinceData.lSupportRebels.remove(i);
                    this.saveProvinceData.iSupportRebelsSize = this.saveProvinceData.lSupportRebels.size();
                }
            }
        }
    }

    private boolean drawNuclearExplosion;

    protected void setDrawNuclearExplosion(boolean drawNE) {
        this.drawNuclearExplosion = drawNE;
    }

    protected boolean getDrawNuclearExplosion() {
        return this.drawNuclearExplosion;
    }

    protected final int getLevelOfNuclearReactor() {
        return this.saveProvinceData.iReactor;
    }

    protected final void setLevelOfNuclearReactor(int iReactor) {
        this.saveProvinceData.iReactor = iReactor;
    }

    protected final int getLevelOfBunker() {
        return this.saveProvinceData.iBunker;
    }

    protected final void setLevelOfBunker(int iBunker) {
        this.saveProvinceData.iBunker = iBunker;
    }
}
