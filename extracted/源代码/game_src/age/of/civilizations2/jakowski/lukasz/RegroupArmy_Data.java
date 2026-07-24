// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class RegroupArmy_Data implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iFromProvinceID;
    protected List<Integer> lRoute;
    protected int iRouteSize;
    protected int iNumOfUnits;
    protected int iObsolate;
    
    protected RegroupArmy_Data(final int nCivID, final int fromProvinceID, final int toProvinceID) {
        this.lRoute = new ArrayList<Integer>();
        this.iRouteSize = 0;
        this.iNumOfUnits = 0;
        this.iObsolate = 10;
        this.buildRoute(nCivID, fromProvinceID, toProvinceID);
    }
    
    protected boolean continueMovingArmy(final int nCivID) {
        return true;
    }
    
    protected boolean buildRoute(final int nCivID, final int fromProvinceID, final int toProvinceID) {
        this.lRoute.clear();
        this.iFromProvinceID = fromProvinceID;
        if (fromProvinceID < 0 || toProvinceID < 0 || CFG.game.getProvince(toProvinceID).getWasteland() >= 0) {
            return false;
        }
        if (!CFG.game.getProvince(fromProvinceID).getSeaProvince() && CFG.game.getProvince(fromProvinceID).getNeighboringProvincesSize() == 0 && CFG.game.getProvince(fromProvinceID).getLevelOfPort() <= 0) {
            return false;
        }
        final List<Integer> was = new ArrayList<Integer>();
        was.add(fromProvinceID);
        CFG.game.getProvince(fromProvinceID).was = true;
        final List<Integer> in = new ArrayList<Integer>();
        final List<List<Integer>> inPath = new ArrayList<List<Integer>>();
        for (int i = 0; i < CFG.game.getProvince(fromProvinceID).getNeighboringProvincesSize(); ++i) {
            if (canBeUsedInPath(nCivID, CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i), isFriendlyProvince(nCivID, toProvinceID), toProvinceID)) {
                in.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID());
                final List<Integer> tP = new ArrayList<Integer>();
                tP.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID());
                inPath.add(tP);
                was.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID());
                CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID()).was = true;
            }
        }
        if (!CFG.game.getProvince(fromProvinceID).getSeaProvince() && CFG.game.getProvince(fromProvinceID).getLevelOfPort() > 0) {
            for (int i = 0; i < CFG.game.getProvince(fromProvinceID).getNeighboringSeaProvincesSize(); ++i) {
                in.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringSeaProvinces(i)).getProvinceID());
                final List<Integer> tP = new ArrayList<Integer>();
                tP.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringSeaProvinces(i)).getProvinceID());
                inPath.add(tP);
                was.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringSeaProvinces(i)).getProvinceID());
                CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringSeaProvinces(i)).getProvinceID()).was = true;
            }
        }
        this.buildPath(nCivID, was, in, inPath, fromProvinceID, toProvinceID);
        return true;
    }
    
    protected boolean buildPath(final int nCivID, final List<Integer> was, final List<Integer> in, final List<List<Integer>> inPath, final int from, final int lookingFor) {
        final List<Integer> nIN = new ArrayList<Integer>();
        final List<List<Integer>> nINPath = new ArrayList<List<Integer>>();
        for (int i = 0; i < in.size(); ++i) {
            if (CFG.game.getProvince(in.get(i)).getProvinceID() == lookingFor) {
                this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                this.clearWas(was);
                return true;
            }
        }
        for (int i = 0; i < in.size(); ++i) {
            for (int j = 0; j < CFG.game.getProvince(in.get(i)).getNeighboringProvincesSize(); ++j) {
                if (canBeUsedInPath(nCivID, CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID(), isFriendlyProvince(nCivID, lookingFor), lookingFor) && !CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID()).was) {
                    if (CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
                        this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                        this.clearWas(was);
                        return true;
                    }
                    nIN.add(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID());
                    final List<Integer> tPL = new ArrayList<Integer>();
                    for (int u = 0; u < inPath.get(i).size(); ++u) {
                        tPL.add(inPath.get(i).get(u));
                    }
                    tPL.add(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID());
                    nINPath.add(tPL);
                    CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID()).was = true;
                    was.add(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID());
                }
            }
            if (!CFG.game.getProvince(in.get(i)).getSeaProvince() && CFG.game.getProvince(in.get(i)).getLevelOfPort() > 0) {
                for (int j = 0; j < CFG.game.getProvince(in.get(i)).getNeighboringSeaProvincesSize(); ++j) {
                    if (!CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringSeaProvinces(j)).getProvinceID()).was) {
                        if (CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
                            this.setPath(from, lookingFor, inPath.get(i), lookingFor);
                            this.clearWas(was);
                            return true;
                        }
                        nIN.add(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringSeaProvinces(j)).getProvinceID());
                        final List<Integer> tPL = new ArrayList<Integer>();
                        for (int u = 0; u < inPath.get(i).size(); ++u) {
                            tPL.add(inPath.get(i).get(u));
                        }
                        tPL.add(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringSeaProvinces(j)).getProvinceID());
                        nINPath.add(tPL);
                        CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringSeaProvinces(j)).getProvinceID()).was = true;
                        was.add(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringSeaProvinces(j)).getProvinceID());
                    }
                }
            }
        }
        try {
            return this.buildPath(nCivID, was, nIN, nINPath, from, lookingFor);
        }
        catch (StackOverflowError ex) {
            this.clearWas(was);
            return false;
        }
    }
    
    protected final void clearWas(final List<Integer> was) {
        for (int i = was.size() - 1; i >= 0; --i) {
            CFG.game.getProvince(was.get(i)).was = false;
        }
    }
    
    protected final void setPath(final int p1, final int p2, final List<Integer> lPath, final int toProvinceID) {
        for (int i = 0; i < lPath.size(); ++i) {
            this.lRoute.add(lPath.get(i));
        }
        if (toProvinceID != this.lRoute.get(this.lRoute.size() - 1)) {
            this.lRoute.add(toProvinceID);
        }
        this.iRouteSize = this.lRoute.size();
        this.iObsolate = Math.max(10, (int)(this.iRouteSize * 1.5f + 1.0f));
    }
    
    protected static final boolean isFriendlyProvince(final int nCivID, final int toProvinceID) {
        return CFG.game.getProvince(toProvinceID).getCivID() == nCivID || CFG.game.getProvince(toProvinceID).getSeaProvince() || (CFG.game.getCiv(CFG.game.getProvince(toProvinceID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getProvince(toProvinceID).getCivID()).getAllianceID() == CFG.game.getCiv(nCivID).getAllianceID()) || CFG.game.getCiv(nCivID).getPuppetOfCivID() == CFG.game.getProvince(toProvinceID).getCivID() || CFG.game.getCiv(CFG.game.getProvince(toProvinceID).getCivID()).getPuppetOfCivID() == nCivID || CFG.game.getMilitaryAccess(nCivID, CFG.game.getProvince(toProvinceID).getCivID()) > 0;
    }
    
    protected static boolean canBeUsedInPath(final int nCivID, final int nProvinceID, final boolean moveToFriendlyProvince, final int toProvinceID) {
        return CFG.game.getProvince(nProvinceID).getWasteland() < 0 && (nCivID != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.FOG_OF_WAR != 2 || CFG.game.getProvince(nProvinceID).getSeaProvince() || nProvinceID == toProvinceID || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(nProvinceID)) && (CFG.game.getProvince(nProvinceID).getCivID() == nCivID || CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID() == nCivID || CFG.game.getCiv(nCivID).getPuppetOfCivID() == CFG.game.getProvince(nProvinceID).getCivID() || (!moveToFriendlyProvince && CFG.game.getProvince(nProvinceID).getCivID() == 0 && !Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES && (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(nProvinceID))) || CFG.game.getProvince(nProvinceID).getSeaProvince() || (CFG.game.getCiv(nCivID).getAllianceID() > 0 && CFG.game.getCiv(nCivID).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getAllianceID()) || CFG.game.getMilitaryAccess(nCivID, CFG.game.getProvince(nProvinceID).getCivID()) > 0 || (!moveToFriendlyProvince && (int)CFG.game.getCivRelation_OfCivB(nCivID, CFG.game.getProvince(nProvinceID).getCivID()) == -100));
    }
    
    protected final int getFromProvinceID() {
        return this.iFromProvinceID;
    }
    
    protected final void setFromProvinceID(final int iFromProvinceID) {
        this.iFromProvinceID = iFromProvinceID;
    }
    
    protected final int getNumOfUnits() {
        return this.iNumOfUnits;
    }
    
    protected final void setNumOfUnits(final int iNumOfUnits) {
        this.iNumOfUnits = iNumOfUnits;
    }
    
    protected final int getRouteSize() {
        return this.iRouteSize;
    }
    
    protected final int getRoute(final int i) {
        return this.lRoute.get(i);
    }
    
    protected final void removeRoute(final int i) {
        this.lRoute.remove(i);
        this.iRouteSize = this.lRoute.size();
    }
    
    protected final int getToProvinceID() {
        return this.lRoute.get(this.getRouteSize() - 1);
    }
    
    protected final int getObsolate() {
        return this.iObsolate;
    }
    
    protected final void updateObsolate() {
        --this.iObsolate;
    }
}
