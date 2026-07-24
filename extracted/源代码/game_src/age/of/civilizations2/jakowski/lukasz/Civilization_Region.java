// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.CatmullRomSpline;
import com.badlogic.gdx.math.Vector2;
import java.util.ArrayList;
import java.util.List;

class Civilization_Region
{
    private int iRegionID;
    private List<Integer> lProvinces;
    private int iProvincesSize;
    private boolean isSupplied;
    private boolean seaAccess;
    private boolean seaAccess_HavePort;
    private boolean haveNotOccupiedProvince;
    protected boolean isKeyRegion;
    protected int iAveragePotential;
    protected List<Integer> lCostalineProvinces;
    private List<Integer> shortestLine;
    private int iMinX;
    private int iMaxX;
    private int iMinY;
    private int iMaxY;
    private float fontScale;
    private float fAngle;
    private int iCharMaxWidth;
    private int iCharMaxHeight;
    private List<Point_XY> lPoints;
    private List<Float> lPointsAngle;
    protected boolean drawName;
    private int iAvaragePointPosX;
    private int iAvaragePointPosY;
    private List<Boolean> triedToUse;
    
    protected Civilization_Region() {
        this.isSupplied = false;
        this.seaAccess = false;
        this.seaAccess_HavePort = false;
        this.haveNotOccupiedProvince = false;
        this.isKeyRegion = false;
        this.iAveragePotential = 0;
        this.shortestLine = null;
        this.iMinX = 0;
        this.iMaxX = 0;
        this.iMinY = 0;
        this.iMaxY = 0;
        this.fontScale = 1.0f;
        this.fAngle = 0.0f;
        this.iCharMaxWidth = 0;
        this.iCharMaxHeight = 0;
        this.lPoints = new ArrayList<Point_XY>();
        this.lPointsAngle = new ArrayList<Float>();
        this.drawName = true;
        this.iAvaragePointPosX = 0;
        this.iAvaragePointPosY = 0;
        this.triedToUse = new ArrayList<Boolean>();
    }
    
    protected Civilization_Region(final int nProvinceID, final int iRegionID) {
        this.isSupplied = false;
        this.seaAccess = false;
        this.seaAccess_HavePort = false;
        this.haveNotOccupiedProvince = false;
        this.isKeyRegion = false;
        this.iAveragePotential = 0;
        this.shortestLine = null;
        this.iMinX = 0;
        this.iMaxX = 0;
        this.iMinY = 0;
        this.iMaxY = 0;
        this.fontScale = 1.0f;
        this.fAngle = 0.0f;
        this.iCharMaxWidth = 0;
        this.iCharMaxHeight = 0;
        this.lPoints = new ArrayList<Point_XY>();
        this.lPointsAngle = new ArrayList<Float>();
        this.drawName = true;
        this.iAvaragePointPosX = 0;
        this.iAvaragePointPosY = 0;
        this.triedToUse = new ArrayList<Boolean>();
        this.lProvinces = new ArrayList<Integer>();
        this.shortestLine = new ArrayList<Integer>();
        this.lCostalineProvinces = new ArrayList<Integer>();
        this.iRegionID = iRegionID;
        this.addProvince(nProvinceID);
    }
    
    protected final boolean checkRegionBordersWithEnemy(final int nCivID) {
        for (int i = 0; i < this.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(this.getProvince(i)).getBordersWithEnemy()) {
                return true;
            }
        }
        return false;
    }
    
    protected final void addProvince(final int nProvinceID) {
        this.lProvinces.add(nProvinceID);
        this.iProvincesSize = this.lProvinces.size();
        if (CFG.game.getProvince(nProvinceID).getNeighboringSeaProvincesSize() > 0) {
            this.lCostalineProvinces.add(nProvinceID);
        }
        if (CFG.game.getProvince(nProvinceID).getIsCapital()) {
            this.isKeyRegion = true;
        }
        CFG.game.getProvince(nProvinceID).setCivRegionID(this.iRegionID);
        if (!this.seaAccess) {
            for (int i = 0; i < CFG.game.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); ++i) {
                if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringSeaProvinces(i)).getLevelOfPort() == -2) {
                    this.seaAccess = true;
                    break;
                }
            }
        }
        if (this.seaAccess && !this.seaAccess_HavePort && CFG.game.getProvince(nProvinceID).getLevelOfPort() > 0) {
            this.seaAccess_HavePort = true;
        }
        if (!this.haveNotOccupiedProvince && !CFG.game.getProvince(nProvinceID).isOccupied()) {
            this.haveNotOccupiedProvince = true;
        }
    }
    
    protected final void removeProvinceID(final int nProvinceID) {
        for (int i = 0; i < this.iProvincesSize; ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                this.lProvinces.remove(i);
                this.iProvincesSize = this.lProvinces.size();
                for (int j = 0; j < this.lCostalineProvinces.size(); ++j) {
                    if (this.lCostalineProvinces.get(j) == nProvinceID) {
                        this.lCostalineProvinces.remove(j);
                        break;
                    }
                }
                CFG.game.getProvince(nProvinceID).setCivRegionID(-1);
                break;
            }
        }
        if (this.seaAccess) {
            this.seaAccess = false;
            for (int k = 0; k < this.iProvincesSize; ++k) {
                for (int l = 0; l < CFG.game.getProvince(this.getProvince(k)).getNeighboringSeaProvincesSize(); ++l) {
                    if (CFG.game.getProvince(CFG.game.getProvince(this.getProvince(k)).getNeighboringSeaProvinces(l)).getLevelOfPort() == -2) {
                        this.seaAccess = true;
                        k = this.iProvincesSize;
                        break;
                    }
                }
            }
            if (!this.seaAccess) {
                this.seaAccess_HavePort = false;
            }
            else if (this.seaAccess_HavePort) {
                this.seaAccess_HavePort = false;
                for (int k = 0; k < this.iProvincesSize; ++k) {
                    if (CFG.game.getProvince(this.getProvince(k)).getLevelOfPort() > 0) {
                        this.seaAccess_HavePort = true;
                        break;
                    }
                }
            }
        }
        if (this.haveNotOccupiedProvince && !CFG.game.getProvince(nProvinceID).isOccupied()) {
            this.haveNotOccupiedProvince = false;
            for (int k = 0; k < this.iProvincesSize; ++k) {
                if (!CFG.game.getProvince(this.getProvince(k)).isOccupied()) {
                    this.haveNotOccupiedProvince = true;
                    break;
                }
            }
        }
    }
    
    protected final void removeProvince(final int i) {
        CFG.game.getProvince(this.lProvinces.get(i)).setCivRegionID(-1);
        for (int j = 0; j < this.lCostalineProvinces.size(); ++j) {
            if (this.lCostalineProvinces.get(j) == this.lProvinces.get(i)) {
                this.lCostalineProvinces.remove(j);
                break;
            }
        }
        this.lProvinces.remove(i);
        this.iProvincesSize = this.lProvinces.size();
    }
    
    protected final boolean containsProvince(final int nProvinceID) {
        for (int i = 0; i < this.iProvincesSize; ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                return true;
            }
        }
        return false;
    }
    
    private final boolean canBeUsedInPath(final int id) {
        int iNumOfCivProvinces = 0;
        int iNumOfNonCivProvinces = 0;
        for (int i = 0; i < CFG.game.getProvince(this.lProvinces.get(id)).getNeighboringProvincesSize(); ++i) {
            if (CFG.game.getProvince(this.lProvinces.get(id)).getCivID() == CFG.game.getProvince(CFG.game.getProvince(this.lProvinces.get(id)).getNeighboringProvinces(i)).getCivID()) {
                ++iNumOfCivProvinces;
            }
            else {
                ++iNumOfNonCivProvinces;
            }
        }
        return iNumOfNonCivProvinces <= 0 || iNumOfCivProvinces > 1;
    }
    
    protected final boolean buildRegionPath() {
        this.drawName = false;
        this.buildMinMaxBounds();
        if (this.lProvinces.size() == 1) {
            return false;
        }
        if (this.lProvinces.size() > 2) {
            if (!CFG.settingsManager.DRAW_CIVILIZATIONS_NAMES_OVER_PRPOVINCES_IN_GAME) {
                return false;
            }
            if (this.triedToUse.size() == 0) {
                for (int i = 0; i < this.iProvincesSize; ++i) {
                    this.triedToUse.add(false);
                }
            }
            for (int i = 0; i < this.iProvincesSize; ++i) {
                if (CFG.game.getProvince(this.lProvinces.get(i)).getBelowZero()) {
                    return false;
                }
            }
            int startID = -1;
            for (int j = 0; j < this.iProvincesSize; ++j) {
                if (!this.triedToUse.get(j)) {
                    startID = j;
                    break;
                }
            }
            if (startID == -1) {
                return false;
            }
            int fromProvinceID_LEFTRIGHT = startID;
            int toProvinceID_LEFTRIGHT = startID;
            int fromProvinceID_RIGHTLEFT = startID;
            int toProvinceID_RIGHTLEFT = startID;
            int fromProvinceID_BOTTOM = startID;
            int toProvinceID_TOP = startID;
            int fromProvinceID_LR = startID;
            int toProvinceID_LR = startID;
            int leftBottomDistance = (int)Math.sqrt(Math.pow(this.iMinX - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterX(), 2.0) + Math.pow(this.iMaxY - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterY(), 2.0));
            int rightTopDistance = (int)Math.sqrt(Math.pow(this.iMaxX - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterX(), 2.0) + Math.pow(this.iMinY - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterY(), 2.0));
            int rightBottomDistance = (int)Math.sqrt(Math.pow(this.iMaxX - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterX(), 2.0) + Math.pow(this.iMaxY - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterY(), 2.0));
            int leftTopDistance = (int)Math.sqrt(Math.pow(this.iMinX - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterX(), 2.0) + Math.pow(this.iMinY - CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LEFTRIGHT)).getCenterY(), 2.0));
            for (int k = startID + 1; k < this.iProvincesSize; ++k) {
                if (!this.triedToUse.get(k)) {
                    int tempDistance = this.getLineWidth(this.iMinX, this.iMaxY, CFG.game.getProvince(this.lProvinces.get(k)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftX(), CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY());
                    if (tempDistance < leftBottomDistance) {
                        leftBottomDistance = tempDistance;
                        fromProvinceID_LEFTRIGHT = k;
                    }
                    tempDistance = this.getLineWidth(this.iMaxX, this.iMinY, CFG.game.getProvince(this.lProvinces.get(k)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftX(), CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY());
                    if (tempDistance < rightTopDistance) {
                        rightTopDistance = tempDistance;
                        toProvinceID_LEFTRIGHT = k;
                    }
                    tempDistance = this.getLineWidth(this.iMaxX, this.iMaxY, CFG.game.getProvince(this.lProvinces.get(k)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftX(), CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY());
                    if (tempDistance < rightBottomDistance) {
                        rightBottomDistance = tempDistance;
                        fromProvinceID_RIGHTLEFT = k;
                    }
                    tempDistance = this.getLineWidth(this.iMinX, this.iMinY, CFG.game.getProvince(this.lProvinces.get(k)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftX(), CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY());
                    if (tempDistance < leftTopDistance) {
                        leftTopDistance = tempDistance;
                        toProvinceID_RIGHTLEFT = k;
                    }
                    if (CFG.game.getProvince(this.lProvinces.get(fromProvinceID_BOTTOM)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(fromProvinceID_BOTTOM)).getShiftY() < CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY()) {
                        fromProvinceID_BOTTOM = k;
                    }
                    if (CFG.game.getProvince(this.lProvinces.get(toProvinceID_TOP)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(toProvinceID_TOP)).getShiftY() > CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY()) {
                        toProvinceID_TOP = k;
                    }
                    if (CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LR)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(fromProvinceID_LR)).getShiftX() > CFG.game.getProvince(this.lProvinces.get(k)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftX() && CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY() >= this.iMinY + (this.iMaxY - this.iMinY) / 2) {
                        fromProvinceID_LR = k;
                    }
                    if (CFG.game.getProvince(this.lProvinces.get(toProvinceID_LR)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(toProvinceID_LR)).getShiftX() < CFG.game.getProvince(this.lProvinces.get(k)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftX() && CFG.game.getProvince(this.lProvinces.get(k)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(k)).getShiftY() <= this.iMinY + (this.iMaxY - this.iMinY) / 2) {
                        toProvinceID_LR = k;
                    }
                }
            }
            if (this.getLineWidth(fromProvinceID_LEFTRIGHT, toProvinceID_LEFTRIGHT) > this.getLineWidth(fromProvinceID_RIGHTLEFT, toProvinceID_RIGHTLEFT)) {
                if (this.getLineWidth(fromProvinceID_LEFTRIGHT, toProvinceID_LEFTRIGHT) > this.getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP)) {
                    if (this.getLineWidth(fromProvinceID_LEFTRIGHT, toProvinceID_LEFTRIGHT) > this.getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
                        this.shortestLine.add(fromProvinceID_LEFTRIGHT);
                        this.shortestLine.add(toProvinceID_LEFTRIGHT);
                    }
                    else {
                        this.shortestLine.add(fromProvinceID_LR);
                        this.shortestLine.add(toProvinceID_LR);
                    }
                }
                else if (this.getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP) > this.getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
                    this.shortestLine.add(fromProvinceID_BOTTOM);
                    this.shortestLine.add(toProvinceID_TOP);
                }
                else {
                    this.shortestLine.add(fromProvinceID_LR);
                    this.shortestLine.add(toProvinceID_LR);
                }
            }
            else if (this.getLineWidth(fromProvinceID_RIGHTLEFT, toProvinceID_RIGHTLEFT) > this.getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP)) {
                if (this.getLineWidth(fromProvinceID_RIGHTLEFT, toProvinceID_RIGHTLEFT) > this.getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
                    this.shortestLine.add(fromProvinceID_RIGHTLEFT);
                    this.shortestLine.add(toProvinceID_RIGHTLEFT);
                }
                else {
                    this.shortestLine.add(fromProvinceID_LR);
                    this.shortestLine.add(toProvinceID_LR);
                }
            }
            else if (this.getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP) > this.getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
                this.shortestLine.add(fromProvinceID_BOTTOM);
                this.shortestLine.add(toProvinceID_TOP);
            }
            else {
                this.shortestLine.add(fromProvinceID_LR);
                this.shortestLine.add(toProvinceID_LR);
            }
            if (CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCenterX() > CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getCenterX()) {
                final int tempS = this.shortestLine.get(0);
                this.shortestLine.set(0, this.shortestLine.get(1));
                this.shortestLine.set(1, tempS);
            }
            if (this.shortestLine.size() == 0 || this.shortestLine.get(0) == this.shortestLine.get(1)) {
                this.shortestLine.clear();
                this.triedToUse.clear();
                return false;
            }
            Point_XY tD = this.canDrawTextProperly(this.lProvinces.get(this.shortestLine.get(0)), this.lProvinces.get(this.shortestLine.get(1)));
            if (tD != null) {
                if (this.getLineWidth(tD.getPosX(), tD.getPosY(), CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCenterX() + CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getShiftX(), CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCenterY() + CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getShiftY()) < this.getLineWidth(tD.getPosX(), tD.getPosY(), CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getCenterX() + CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getShiftX(), CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getCenterY() + CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getShiftY())) {
                    this.triedToUse.set(this.shortestLine.get(0), true);
                }
                else {
                    this.triedToUse.set(this.shortestLine.get(1), true);
                }
                this.shortestLine.clear();
                return this.buildRegionPath();
            }
            tD = null;
            this.triedToUse.clear();
            this.buildScaleOfText();
        }
        this.updateDrawRegionName();
        return true;
    }
    
    protected final void updateDrawRegionName() {
        this.drawName = true;
        if (CFG.FOG_OF_WAR == 2) {
            for (int i = 0; i < this.lProvinces.size(); ++i) {
                if (!CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.lProvinces.get(i))) {
                    this.drawName = false;
                    break;
                }
            }
        }
    }
    
    private final void buildMinMaxBounds() {
        try {
            this.iMinX = CFG.game.getProvince(this.lProvinces.get(0)).getMinX();
            this.iMaxX = CFG.game.getProvince(this.lProvinces.get(0)).getMaxX();
            this.iMinY = CFG.game.getProvince(this.lProvinces.get(0)).getMinY();
            this.iMaxY = CFG.game.getProvince(this.lProvinces.get(0)).getMaxY();
            for (int i = 1; i < this.iProvincesSize; ++i) {
                if (CFG.game.getProvince(this.lProvinces.get(i)).getMinX() < this.iMinX) {
                    this.iMinX = CFG.game.getProvince(this.lProvinces.get(i)).getMinX();
                }
                if (CFG.game.getProvince(this.lProvinces.get(i)).getMaxX() > this.iMaxX) {
                    this.iMaxX = CFG.game.getProvince(this.lProvinces.get(i)).getMaxX();
                }
                if (CFG.game.getProvince(this.lProvinces.get(i)).getMinY() < this.iMinY) {
                    this.iMinY = CFG.game.getProvince(this.lProvinces.get(i)).getMinY();
                }
                if (CFG.game.getProvince(this.lProvinces.get(i)).getMaxY() > this.iMaxY) {
                    this.iMaxY = CFG.game.getProvince(this.lProvinces.get(i)).getMaxY();
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final void buildScaleOfText() {
        try {
            if (this.shortestLine.size() > 1) {
                final int iDistance = (int)Math.sqrt(Math.pow(CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCenterX() + CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getShiftX() - CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getCenterX() - CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getShiftX(), 2.0) + Math.pow(CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCenterY() + CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getShiftY() - CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getCenterY() - CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getShiftY(), 2.0));
                CFG.glyphLayout.setText(CFG.fontBorder, CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCivID()).getCivName());
                int tempNumOfInterations = 0;
                try {
                    do {
                        if (iDistance > CFG.glyphLayout.width) {
                            CFG.fontBorder.getData().setScale(CFG.fontBorder.getData().scaleX + 0.1f);
                            CFG.glyphLayout.setText(CFG.fontBorder, CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCivID()).getCivName());
                            if (iDistance < CFG.glyphLayout.width) {
                                this.fontScale = CFG.fontBorder.getData().scaleX - 0.1f;
                                break;
                            }
                            continue;
                        }
                        else {
                            CFG.fontBorder.getData().setScale(CFG.fontBorder.getData().scaleX - 0.1f);
                            CFG.glyphLayout.setText(CFG.fontBorder, CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getCivID()).getCivName());
                            if (iDistance > CFG.glyphLayout.width) {
                                this.fontScale = CFG.fontBorder.getData().scaleX + 0.1f;
                                break;
                            }
                            continue;
                        }
                    } while (tempNumOfInterations++ != 1000);
                }
                catch (IndexOutOfBoundsException ex) {
                    this.fontScale = 0.1f;
                }
                catch (NullPointerException ex2) {
                    this.fontScale = 0.1f;
                    try {
                        CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(0)).getCivID()).setUpdateRegions(true);
                    }
                    catch (IndexOutOfBoundsException ex4) {}
                    catch (NullPointerException ex5) {}
                }
                catch (IllegalStateException ex3) {
                    this.fontScale = 0.1f;
                }
                if (this.fontScale > 20.0f) {
                    this.fontScale *= 0.2f;
                }
                else if (this.fontScale > 15.0f) {
                    this.fontScale *= 0.225f;
                }
                else if (this.fontScale > 10.0f) {
                    this.fontScale *= 0.25f;
                }
                else if (this.fontScale > 7.5) {
                    this.fontScale *= 0.3f;
                }
                else if (this.fontScale > 5.0f) {
                    this.fontScale *= 0.325f;
                }
                else if (this.fontScale > 3.5) {
                    this.fontScale *= 0.35f;
                }
                else if (this.fontScale > 2.5) {
                    this.fontScale *= 0.375f;
                }
                else if (this.fontScale > 2.0f) {
                    this.fontScale *= 0.4f;
                }
                else if (this.fontScale > 1.75) {
                    this.fontScale *= 0.45f;
                }
                else if (this.fontScale > 1.5) {
                    this.fontScale *= 0.475f;
                }
                else {
                    this.fontScale *= 0.5f;
                }
                CFG.fontBorder.getData().setScale(1.0f);
                this.buildAvaragePoint();
                this.buildDrawData();
            }
        }
        catch (NullPointerException exr) {
            this.fontScale = 0.1f;
            try {
                CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(0)).getCivID()).setUpdateRegions(true);
            }
            catch (IndexOutOfBoundsException ex6) {}
            catch (NullPointerException ex7) {}
        }
    }
    
    private final Point_XY canDrawTextProperly(final int fromProvinceID, final int toProvinceID) {
        this.buildAvaragePoint();
        final List<Point_XY> tempPoints = new ArrayList<Point_XY>();
        final int tX = CFG.game.getProvince(fromProvinceID).getCenterX() + CFG.game.getProvince(fromProvinceID).getShiftX();
        final int tX2 = CFG.game.getProvince(toProvinceID).getCenterX() + CFG.game.getProvince(toProvinceID).getShiftX();
        final int extra10X = tX + (int)Math.abs((tX2 - tX) * 0.15f) * ((tX > tX2) ? -1 : 1);
        final int extra10X2 = tX2 + (int)Math.abs((tX2 - tX) * 0.15f) * ((tX2 > tX) ? -1 : 1);
        final int tY = CFG.game.getProvince(fromProvinceID).getCenterY() + CFG.game.getProvince(fromProvinceID).getShiftY();
        final int tY2 = CFG.game.getProvince(toProvinceID).getCenterY() + CFG.game.getProvince(toProvinceID).getShiftY();
        final int extra10Y = tY + (int)Math.abs((tY2 - tY) * 0.15f) * ((tY > tY2) ? -1 : 1);
        final int extra10Y2 = tY2 + (int)Math.abs((tY2 - tY) * 0.15f) * ((tY2 > tY) ? -1 : 1);
        final int iPrecission = CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength() * 10;
        final Vector2[] vPoints = new Vector2[iPrecission];
        final Vector2[] dataSet = { new Vector2((float)extra10X, (float)extra10Y), new Vector2((float)extra10X, (float)extra10Y), new Vector2((float)this.iAvaragePointPosX, (float)this.iAvaragePointPosY), new Vector2((float)extra10X2, (float)extra10Y2), new Vector2((float)extra10X2, (float)extra10Y2) };
        final CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline<Vector2>(dataSet, false);
        for (int i = 0; i < iPrecission; ++i) {
            oCatmull.valueAt(vPoints[i] = new Vector2(), i / (iPrecission - 1.0f));
        }
        int tempPrecissionWidth = 0;
        for (int j = 0; j < iPrecission - 1; ++j) {
            tempPrecissionWidth += this.getLineWidth((int)vPoints[j].x, (int)vPoints[j].y, (int)vPoints[j + 1].x, (int)vPoints[j + 1].y);
        }
        tempPoints.add(new Point_XY((int)vPoints[0].x, (int)vPoints[0].y));
        int aceptableWidth = 0;
        try {
            aceptableWidth = tempPrecissionWidth / (CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength() - 1);
        }
        catch (ArithmeticException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        int k = 1;
        int startPrecision = 0;
        while (k < CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength()) {
            int currentPointsWidth = 0;
            while (startPrecision < iPrecission - 1) {
                final int tempPrecisionWidth = this.getLineWidth((int)vPoints[startPrecision].x, (int)vPoints[startPrecision].y, (int)vPoints[startPrecision + 1].x, (int)vPoints[startPrecision + 1].y);
                if (currentPointsWidth + tempPrecisionWidth >= aceptableWidth && currentPointsWidth <= aceptableWidth) {
                    tempPoints.add(new Point_XY((int)vPoints[startPrecision].x, (int)vPoints[startPrecision].y));
                    currentPointsWidth += tempPrecisionWidth;
                    break;
                }
                currentPointsWidth += tempPrecisionWidth;
                ++startPrecision;
            }
            ++k;
        }
        for (k = tempPoints.size() - 1; k >= 0; --k) {
            final int nNewChosenProvinceID = CFG.game.setProvinceID_Point(tempPoints.get(k).getPosX(), tempPoints.get(k).getPosY() - CFG.TEXT_HEIGHT / 2);
            if (nNewChosenProvinceID >= 0 && !CFG.game.getProvince(nNewChosenProvinceID).getSeaProvince() && CFG.game.getProvince(fromProvinceID).getCivID() != CFG.game.getProvince(nNewChosenProvinceID).getCivID()) {
                return tempPoints.get(k);
            }
        }
        return null;
    }
    
    private final void buildDrawData() {
        CFG.fontBorder.getData().setScale(this.fontScale);
        this.iCharMaxWidth = 1;
        this.iCharMaxHeight = 1;
        try {
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(this.shortestLine.get(0)).getCivID()).getCivNameLength(); ++i) {
                CFG.glyphLayout.setText(CFG.fontBorder, "" + CFG.game.getCiv(CFG.game.getProvince(this.shortestLine.get(0)).getCivID()).getCivNameCharacter(i));
                if (CFG.glyphLayout.width > this.iCharMaxWidth) {
                    this.iCharMaxWidth = (int)CFG.glyphLayout.width;
                }
                if (CFG.glyphLayout.height > this.iCharMaxWidth) {
                    this.iCharMaxHeight = (int)CFG.glyphLayout.height;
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
            try {
                CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(0)).getCivID()).setUpdateRegions(true);
            }
            catch (IndexOutOfBoundsException ex10) {}
            catch (NullPointerException ex11) {}
        }
        catch (IllegalStateException ex3) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
        this.fAngle = (float)(Math.atan2(CFG.game.getProvince(this.getProvince(this.shortestLine.get(0))).getCenterY() + CFG.game.getProvince(this.getProvince(this.shortestLine.get(0))).getShiftY() - (CFG.game.getProvince(this.getProvince(this.shortestLine.get(1))).getCenterY() + CFG.game.getProvince(this.getProvince(this.shortestLine.get(1))).getShiftY()), -(CFG.game.getProvince(this.getProvince(this.shortestLine.get(0))).getCenterX() + CFG.game.getProvince(this.getProvince(this.shortestLine.get(0))).getShiftX()) + (CFG.game.getProvince(this.getProvince(this.shortestLine.get(1))).getCenterX() + CFG.game.getProvince(this.getProvince(this.shortestLine.get(1))).getShiftX())) * 180.0 / 3.141592653589793);
        this.lPoints.clear();
        this.lPointsAngle.clear();
        final int fromProvinceID = this.lProvinces.get(this.shortestLine.get(0));
        final int toProvinceID = this.lProvinces.get(this.shortestLine.get(1));
        final int tX = CFG.game.getProvince(fromProvinceID).getCenterX() + CFG.game.getProvince(fromProvinceID).getShiftX();
        final int tX2 = CFG.game.getProvince(toProvinceID).getCenterX() + CFG.game.getProvince(toProvinceID).getShiftX();
        final int extra10X = tX + (int)Math.abs((tX2 - tX) * 0.15f) * ((tX > tX2) ? -1 : 1);
        final int extra10X2 = tX2 + (int)Math.abs((tX2 - tX) * 0.15f) * ((tX2 > tX) ? -1 : 1);
        final int tY = CFG.game.getProvince(fromProvinceID).getCenterY() + CFG.game.getProvince(fromProvinceID).getShiftY();
        final int tY2 = CFG.game.getProvince(toProvinceID).getCenterY() + CFG.game.getProvince(toProvinceID).getShiftY();
        final int extra10Y = tY + (int)Math.abs((tY2 - tY) * 0.15f) * ((tY > tY2) ? -1 : 1);
        final int extra10Y2 = tY2 + (int)Math.abs((tY2 - tY) * 0.15f) * ((tY2 > tY) ? -1 : 1);
        final int iPrecission = CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength() * 10;
        final Vector2[] vPoints = new Vector2[iPrecission];
        final Vector2[] dataSet = { new Vector2((float)extra10X, (float)extra10Y), new Vector2((float)extra10X, (float)extra10Y), new Vector2((float)this.iAvaragePointPosX, (float)this.iAvaragePointPosY), new Vector2((float)extra10X2, (float)extra10Y2), new Vector2((float)extra10X2, (float)extra10Y2) };
        final CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline<Vector2>(dataSet, false);
        for (int j = 0; j < iPrecission; ++j) {
            oCatmull.valueAt(vPoints[j] = new Vector2(), j / (iPrecission - 1.0f));
        }
        int tempPrecissionWidth = 0;
        for (int k = 0; k < iPrecission - 1; ++k) {
            tempPrecissionWidth += this.getLineWidth((int)vPoints[k].x, (int)vPoints[k].y, (int)vPoints[k + 1].x, (int)vPoints[k + 1].y);
        }
        this.lPoints.add(new Point_XY((int)vPoints[0].x, (int)vPoints[0].y));
        int aceptableWidth = 0;
        try {
            aceptableWidth = tempPrecissionWidth / (CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength() - 1);
        }
        catch (ArithmeticException ex4) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex4);
            }
        }
        int l = 1;
        int startPrecision = 0;
        while (l < CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength()) {
            int currentPointsWidth = 0;
            while (startPrecision < iPrecission - 1) {
                final int tempPrecisionWidth = this.getLineWidth((int)vPoints[startPrecision].x, (int)vPoints[startPrecision].y, (int)vPoints[startPrecision + 1].x, (int)vPoints[startPrecision + 1].y);
                if (currentPointsWidth + tempPrecisionWidth >= aceptableWidth && currentPointsWidth <= aceptableWidth) {
                    this.lPoints.add(new Point_XY((int)vPoints[startPrecision].x, (int)vPoints[startPrecision].y));
                    currentPointsWidth += tempPrecisionWidth;
                    break;
                }
                currentPointsWidth += tempPrecisionWidth;
                ++startPrecision;
            }
            ++l;
        }
        try {
            for (l = 0; l < CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); ++l) {
                CFG.glyphLayout.setText(CFG.fontBorder, "" + CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameCharacter(l));
                this.lPoints.get(l).setPosX(this.lPoints.get(l).getPosX() - (int)(CFG.glyphLayout.width / 2.0f));
                float tempPointsAngle = 0.0f;
                try {
                    if (l < CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength() - 1) {
                        tempPointsAngle = this.getLinesAngle(this.lPoints.get(l).getPosX(), this.lPoints.get(l).getPosY(), this.lPoints.get(l + 1).getPosX(), this.lPoints.get(l + 1).getPosY());
                        tempPointsAngle = (tempPointsAngle + this.getLinesAngle(this.lPoints.get(l - 1).getPosX(), this.lPoints.get(l - 1).getPosY(), this.lPoints.get(l).getPosX(), this.lPoints.get(l).getPosY())) / 2.0f;
                    }
                    else {
                        tempPointsAngle = this.getLinesAngle(this.lPoints.get(l - 1).getPosX(), this.lPoints.get(l - 1).getPosY(), this.lPoints.get(l).getPosX(), this.lPoints.get(l).getPosY());
                    }
                    this.lPointsAngle.add(tempPointsAngle);
                }
                catch (IndexOutOfBoundsException ex5) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex5);
                    }
                    if (l == 0) {
                        try {
                            this.lPointsAngle.add(this.getLinesAngle(this.lPoints.get(l).getPosX(), this.lPoints.get(l).getPosY(), this.lPoints.get(l + 1).getPosX(), this.lPoints.get(l + 1).getPosY()));
                        }
                        catch (IndexOutOfBoundsException e) {
                            this.lPointsAngle.add(this.fAngle);
                        }
                    }
                    else {
                        try {
                            this.lPointsAngle.add(this.getLinesAngle(this.lPoints.get(l - 1).getPosX(), this.lPoints.get(l - 1).getPosY(), this.lPoints.get(l).getPosX(), this.lPoints.get(l).getPosY()));
                        }
                        catch (IndexOutOfBoundsException e) {
                            this.lPointsAngle.add(this.fAngle);
                        }
                    }
                }
                catch (NullPointerException ex6) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex6);
                    }
                    if (l == 0) {
                        try {
                            this.lPointsAngle.add(this.getLinesAngle(this.lPoints.get(l).getPosX(), this.lPoints.get(l).getPosY(), this.lPoints.get(l + 1).getPosX(), this.lPoints.get(l + 1).getPosY()));
                        }
                        catch (IndexOutOfBoundsException e) {
                            this.lPointsAngle.add(this.fAngle);
                        }
                    }
                    else {
                        try {
                            this.lPointsAngle.add(this.getLinesAngle(this.lPoints.get(l - 1).getPosX(), this.lPoints.get(l - 1).getPosY(), this.lPoints.get(l).getPosX(), this.lPoints.get(l).getPosY()));
                        }
                        catch (IndexOutOfBoundsException e) {
                            this.lPointsAngle.add(this.fAngle);
                        }
                    }
                    try {
                        CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(0)).getCivID()).setUpdateRegions(true);
                    }
                    catch (IndexOutOfBoundsException ex12) {}
                    catch (NullPointerException ex13) {}
                }
            }
        }
        catch (IndexOutOfBoundsException ex7) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex7);
            }
        }
        catch (NullPointerException ex8) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex8);
            }
            try {
                CFG.game.getCiv(CFG.game.getProvince(this.lProvinces.get(0)).getCivID()).setUpdateRegions(true);
            }
            catch (IndexOutOfBoundsException ex14) {}
            catch (NullPointerException ex15) {}
        }
        catch (IllegalStateException ex9) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex9);
            }
        }
    }
    
    private final void buildAvaragePoint() {
        long lAvarageX = 0L;
        long lAvarageY = 0L;
        int tempMinX = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getMinX();
        int tempMaxX = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getMaxX();
        int tempMinY = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getMinY();
        int tempMaxY = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(0))).getMaxY();
        if (CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMinX() < tempMinX) {
            tempMinX = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMinX();
        }
        if (CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMaxX() > tempMaxX) {
            tempMaxX = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMaxX();
        }
        if (CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMinY() < tempMinY) {
            tempMinY = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMinY();
        }
        if (CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMaxY() > tempMaxY) {
            tempMaxY = CFG.game.getProvince(this.lProvinces.get(this.shortestLine.get(1))).getMaxY();
        }
        int tSize = 0;
        for (int i = 0; i < this.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(this.getProvince(i)).getCenterX() + CFG.game.getProvince(this.getProvince(i)).getShiftX() >= tempMinX && CFG.game.getProvince(this.getProvince(i)).getCenterX() + CFG.game.getProvince(this.getProvince(i)).getShiftX() <= tempMaxX) {
                if (CFG.game.getProvince(this.getProvince(i)).getCenterY() + CFG.game.getProvince(this.getProvince(i)).getShiftY() >= tempMinY && CFG.game.getProvince(this.getProvince(i)).getCenterY() + CFG.game.getProvince(this.getProvince(i)).getShiftY() <= tempMaxY) {
                    lAvarageX += CFG.game.getProvince(this.getProvince(i)).getCenterX() + CFG.game.getProvince(this.getProvince(i)).getShiftX();
                    lAvarageY += CFG.game.getProvince(this.getProvince(i)).getCenterY() + CFG.game.getProvince(this.getProvince(i)).getShiftY();
                    ++tSize;
                }
            }
            else if (((CFG.game.getProvince(this.getProvince(i)).getMinX() > tempMinX && CFG.game.getProvince(this.getProvince(i)).getMinX() <= tempMaxX) || (CFG.game.getProvince(this.getProvince(i)).getMaxX() > tempMinX && CFG.game.getProvince(this.getProvince(i)).getMaxX() <= tempMaxX)) && ((CFG.game.getProvince(this.getProvince(i)).getMinY() >= tempMinY && CFG.game.getProvince(this.getProvince(i)).getMinY() <= tempMaxY) || (CFG.game.getProvince(this.getProvince(i)).getMaxY() >= tempMinY && CFG.game.getProvince(this.getProvince(i)).getMaxY() <= tempMaxY))) {
                lAvarageX += CFG.game.getProvince(this.getProvince(i)).getCenterX() + CFG.game.getProvince(this.getProvince(i)).getShiftX();
                lAvarageY += CFG.game.getProvince(this.getProvince(i)).getCenterY() + CFG.game.getProvince(this.getProvince(i)).getShiftY();
                ++tSize;
            }
        }
        if (tSize == 0) {
            tSize = 1;
        }
        this.iAvaragePointPosX = (int)(lAvarageX / tSize);
        this.iAvaragePointPosY = (int)(lAvarageY / tSize);
    }
    
    protected final void drawCivilizationName(final SpriteBatch oSB, final int fromProvinceID, final int toProvinceID, final float fontScale, final float nAngle, final int nCharMaxWidth, final int nCharMaxHeight) {
        CFG.fontBorder.getData().setScale(fontScale);
        for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); ++i) {
            CFG.drawTextRotatedBorder(oSB, "" + CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameCharacter(i), CFG.map.getMapCoordinates().getPosX() + this.lPoints.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.lPoints.get(i).getPosY() - nCharMaxHeight / 2, new Color(1.0f, 1.0f, 1.0f, Game_Render.CIVILIZATION_NAMES_ALPHA), this.lPointsAngle.get(i));
        }
    }
    
    protected final void drawCivilizationName_SecondSideOfMap(final SpriteBatch oSB, final int fromProvinceID, final int toProvinceID, final float fontScale, final float nAngle, final int nCharMaxWidth, final int nCharMaxHeight) {
        if (CFG.game.getProvince(fromProvinceID).getTranslateProvincePosX() > 0) {
            CFG.fontBorder.getData().setScale(fontScale);
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); ++i) {
                CFG.drawTextRotatedBorder(oSB, "" + CFG.game.getCiv(CFG.game.getProvince(fromProvinceID).getCivID()).getCivNameCharacter(i), CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX() + CFG.map.getMapCoordinates().getPosX() + this.lPoints.get(i).getPosX(), CFG.map.getMapCoordinates().getPosY() + this.lPoints.get(i).getPosY() - nCharMaxHeight / 2, new Color(1.0f, 1.0f, 1.0f, Game_Render.CIVILIZATION_NAMES_ALPHA), this.lPointsAngle.get(i));
            }
        }
    }
    
    protected float getLinesAngle(final int fromPosX, final int fromPosY, final int toPosX, final int toPosY) {
        return (float)(Math.atan2(fromPosY - toPosY, -fromPosX + toPosX) * 180.0 / 3.141592653589793);
    }
    
    protected int getLineWidth(final int fromCenterPosProvinceID, final int toCenterPosProvinceID) {
        return this.getLineWidth(CFG.game.getProvince(this.lProvinces.get(fromCenterPosProvinceID)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(fromCenterPosProvinceID)).getShiftX(), CFG.game.getProvince(this.lProvinces.get(fromCenterPosProvinceID)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(fromCenterPosProvinceID)).getShiftY(), CFG.game.getProvince(this.lProvinces.get(toCenterPosProvinceID)).getCenterX() + CFG.game.getProvince(this.lProvinces.get(toCenterPosProvinceID)).getShiftX(), CFG.game.getProvince(this.lProvinces.get(toCenterPosProvinceID)).getCenterY() + CFG.game.getProvince(this.lProvinces.get(toCenterPosProvinceID)).getShiftY());
    }
    
    protected int getLineWidth(final int fromPosX, final int fromPosY, final int toPosX, final int toPosY) {
        return (int)Math.sqrt(Math.pow(fromPosX - toPosX, 2.0) + Math.pow(fromPosY - toPosY, 2.0));
    }
    
    protected final int getProvince(final int i) {
        return this.lProvinces.get(i);
    }
    
    protected final int getProvincesSize() {
        return this.iProvincesSize;
    }
    
    protected final boolean getSeaAccess() {
        return this.seaAccess;
    }
    
    protected final boolean getSeaAccess_HavePort() {
        return this.seaAccess_HavePort;
    }
    
    protected final boolean getSeaAccess_HavePort_Check() {
        for (int i = 0; i < this.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(this.getProvince(i)).getLevelOfPort() > 0) {
                return true;
            }
        }
        return false;
    }
    
    protected final void setSeaAccess_HavePort(final boolean seaAccess_HavePort) {
        this.seaAccess_HavePort = seaAccess_HavePort;
    }
    
    protected final boolean getHaveNotOccupiedProvince() {
        return this.haveNotOccupiedProvince;
    }
    
    protected final List<Integer> getShortestPath() {
        return this.shortestLine;
    }
    
    protected final float getFontScale() {
        return this.fontScale;
    }
    
    protected final int getRegionID() {
        return this.iRegionID;
    }
    
    protected final void setRegionID(final int iRegionID) {
        this.iRegionID = iRegionID;
        for (int i = 0; i < this.iProvincesSize; ++i) {
            CFG.game.getProvince(i).setCivRegionID(iRegionID);
        }
    }
    
    protected final float getAngle() {
        return this.fAngle;
    }
    
    protected final int getCharMaxWidth() {
        return this.iCharMaxWidth;
    }
    
    protected final int getCharMaxHeight() {
        return this.iCharMaxHeight;
    }
    
    protected final boolean getIsSupplied() {
        return this.isSupplied;
    }
    
    protected final boolean setIsSupplied(final boolean isSupplied) {
        this.isSupplied = isSupplied;
        return this.getIsSupplied();
    }
}
