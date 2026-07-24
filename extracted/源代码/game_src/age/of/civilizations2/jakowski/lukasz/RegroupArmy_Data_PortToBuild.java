// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

public class RegroupArmy_Data_PortToBuild extends RegroupArmy_Data
{
    protected RegroupArmy_Data_PortToBuild(final int nCivID, final int fromProvinceID, final int toProvinceID) {
        super(nCivID, fromProvinceID, toProvinceID);
    }
    
    @Override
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
            if (RegroupArmy_Data.canBeUsedInPath(nCivID, CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i), RegroupArmy_Data.isFriendlyProvince(nCivID, toProvinceID), toProvinceID)) {
                in.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID());
                final List<Integer> tP = new ArrayList<Integer>();
                tP.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID());
                inPath.add(tP);
                was.add(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID());
                CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(fromProvinceID).getNeighboringProvinces(i)).getProvinceID()).was = true;
            }
        }
        if (!CFG.game.getProvince(fromProvinceID).getSeaProvince()) {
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
    
    @Override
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
                if (RegroupArmy_Data.canBeUsedInPath(nCivID, CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID(), RegroupArmy_Data.isFriendlyProvince(nCivID, lookingFor), lookingFor) && !CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(in.get(i)).getNeighboringProvinces(j)).getProvinceID()).was) {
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
            if (!CFG.game.getProvince(in.get(i)).getSeaProvince()) {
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
}
