// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import com.badlogic.gdx.Gdx;

class Editor_NeighboringProvinces extends Editor
{
    protected int activeProvinceID;
    
    Editor_NeighboringProvinces() {
        this.activeProvinceID = -1;
    }
    
    @Override
    protected void keyDown(final int keycode) {
        if (Gdx.input.isKeyPressed(62)) {
            this.activeProvinceID = CFG.game.getActiveProvinceID();
            CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = this.activeProvinceID;
            CFG.menuManager.rebuildMapEditor_Connections_IDs(this.activeProvinceID);
        }
        if (CFG.game.getActiveProvinceID() >= 0) {
            if (Gdx.input.isKeyPressed(19)) {
                try {
                    final FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "updatePB/" + CFG.game.getActiveProvinceID());
                    final String[] tempSplit = file.readString().split(";");
                    final String[] prov = tempSplit[0].split(",");
                    final String[] tempX = tempSplit[1].split(",");
                    final String[] tempY = tempSplit[2].split(",");
                    final int provID = Integer.parseInt(prov[0]);
                    final List<Short> tempPointsX = new ArrayList<Short>();
                    final List<Short> tempPointsY = new ArrayList<Short>();
                    for (int j = 0; j < tempX.length; ++j) {
                        tempPointsX.add((short)Integer.parseInt(tempX[j]));
                        tempPointsY.add((short)Integer.parseInt(tempY[j]));
                    }
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).removeProvinceBorder(provID);
                    CFG.game.getProvince(CFG.game.getActiveProvinceID()).addProvinceBorder(provID, tempPointsX, tempPointsY);
                    CFG.game.buildGameProvinceData(CFG.game.getActiveProvinceID());
                }
                catch (GdxRuntimeException ex) {
                    CFG.toast.setInView("FILE NOT FOUND: [map/" + CFG.map.getFile_ActiveMap_Path() + "updatePB/" + CFG.game.getActiveProvinceID() + "]");
                }
            }
            else if (Gdx.input.isKeyPressed(20)) {
                updateProvince(CFG.game.getActiveProvinceID());
            }
        }
        if (Gdx.input.isKeyPressed(45)) {
            if (CFG.game.getActiveProvinceID() < 0) {
                return;
            }
            String tempX2 = "";
            String tempY2 = "";
            for (int i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize(); ++i) {
                tempX2 = tempX2 + "" + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(i) / CFG.map.getMapBG().getMapScale() + ",";
                tempY2 = tempY2 + "" + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(i) / CFG.map.getMapBG().getMapScale() + ",";
            }
            final FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "MAP_POINTS");
            fileSave.writeString("", false);
            for (int k = 0; k < CFG.game.getProvincesSize(); ++k) {
                String tempX3 = "";
                String tempY3 = "";
                for (int l = 0; l < CFG.game.getProvince(k).getPointsSize(); ++l) {
                    tempX3 = tempX3 + "" + CFG.game.getProvince(k).getPointsX(l) / CFG.map.getMapBG().getMapScale() + ((CFG.game.getProvince(k).getPointsSize() - 1 == l) ? "" : ",");
                    tempY3 = tempY3 + "" + CFG.game.getProvince(k).getPointsY(l) / CFG.map.getMapBG().getMapScale() + ((CFG.game.getProvince(k).getPointsSize() - 1 == l) ? "" : ",");
                }
                fileSave.writeString(tempX3 + "\n", true);
                fileSave.writeString(tempY3 + "\n", true);
            }
        }
        if (this.activeProvinceID < 0) {
            return;
        }
        if (Gdx.input.isKeyPressed(66) && this.activeProvinceID != CFG.game.getActiveProvinceID()) {
            for (int m = 0; m < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getNeighboringProvincesSize(); ++m) {
                if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getNeighboringProvinces(m) == this.activeProvinceID) {
                    return;
                }
            }
            for (int m = 0; m < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getNeighboringSeaProvincesSize(); ++m) {
                if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getNeighboringSeaProvinces(m) == this.activeProvinceID) {
                    return;
                }
            }
            for (int m = 0; m < CFG.game.getProvince(this.activeProvinceID).getNeighboringSeaProvincesSize(); ++m) {
                if (CFG.game.getProvince(this.activeProvinceID).getNeighboringSeaProvinces(m) == CFG.game.getActiveProvinceID()) {
                    return;
                }
            }
            if (CFG.game.getProvince(this.activeProvinceID).getSeaProvince()) {
                CFG.game.getProvince(this.activeProvinceID).addNeighboringProvince(CFG.game.getActiveProvinceID());
            }
            else if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                CFG.game.getProvince(this.activeProvinceID).addNeighboringSeaProvince(CFG.game.getActiveProvinceID());
                CFG.game.getProvince(this.activeProvinceID).setLevelOfPort(1);
            }
            else {
                CFG.game.getProvince(this.activeProvinceID).addNeighboringProvince(CFG.game.getActiveProvinceID());
            }
            if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).addNeighboringProvince(this.activeProvinceID);
            }
            else if (CFG.game.getProvince(this.activeProvinceID).getSeaProvince()) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).addNeighboringSeaProvince(this.activeProvinceID);
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfPort(1);
            }
            else {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).addNeighboringProvince(this.activeProvinceID);
            }
            final List<Short> nPointsX = new ArrayList<Short>();
            final List<Short> nPointsY = new ArrayList<Short>();
            for (int i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize(); ++i) {
                boolean found = false;
                final int j2 = 0;
                if (j2 < CFG.game.getProvince(this.activeProvinceID).getPointsSize()) {
                    found = true;
                    boolean l2 = false;
                    for (int o = 0, oSize = CFG.game.getProvince(this.activeProvinceID).getPointsSize(); o < oSize; ++o) {
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize() - 1) == CFG.game.getProvince(this.activeProvinceID).getPointsX(o) && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize() - 1) == CFG.game.getProvince(this.activeProvinceID).getPointsY(o)) {
                            l2 = true;
                        }
                    }
                    if (l2) {
                        l2 = false;
                        for (int o = 0, oSize = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize(); o < oSize; ++o) {
                            if (CFG.game.getProvince(this.activeProvinceID).getPointsX(CFG.game.getProvince(this.activeProvinceID).getPointsSize() - 1) == CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(o) && CFG.game.getProvince(this.activeProvinceID).getPointsY(CFG.game.getProvince(this.activeProvinceID).getPointsSize() - 1) == CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(o)) {
                                l2 = true;
                            }
                        }
                        if (!l2) {
                            boolean f1 = false;
                            for (int o2 = CFG.game.getProvince(this.activeProvinceID).getPointsSize() - 1; o2 >= 0; --o2) {
                                if (!f1) {
                                    for (int n = 0, nSize = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize(); n < nSize; ++n) {
                                        if (CFG.game.getProvince(this.activeProvinceID).getPointsX(o2) == CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(n) && CFG.game.getProvince(this.activeProvinceID).getPointsY(o2) == CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(n)) {
                                            f1 = true;
                                            nPointsX.add((short)CFG.game.getProvince(this.activeProvinceID).getPointsX(o2));
                                            nPointsY.add((short)CFG.game.getProvince(this.activeProvinceID).getPointsY(o2));
                                            break;
                                        }
                                    }
                                }
                                else {
                                    boolean end = true;
                                    for (int n2 = 0, nSize2 = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize(); n2 < nSize2; ++n2) {
                                        if (CFG.game.getProvince(this.activeProvinceID).getPointsX(o2) == CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(n2) && CFG.game.getProvince(this.activeProvinceID).getPointsY(o2) == CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(n2)) {
                                            end = false;
                                            nPointsX.add((short)CFG.game.getProvince(this.activeProvinceID).getPointsX(o2));
                                            nPointsY.add((short)CFG.game.getProvince(this.activeProvinceID).getPointsY(o2));
                                            break;
                                        }
                                    }
                                    if (end) {
                                        break;
                                    }
                                }
                            }
                        }
                        else {
                            final int startID = 0;
                            boolean t1 = false;
                            for (int o3 = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize() - 1; o3 >= 0; --o3) {
                                t1 = false;
                                for (int n2 = 0, nSize2 = CFG.game.getProvince(this.activeProvinceID).getPointsSize(); n2 < nSize2; ++n2) {
                                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(o3) == CFG.game.getProvince(this.activeProvinceID).getPointsX(n2) && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(o3) == CFG.game.getProvince(this.activeProvinceID).getPointsY(n2)) {
                                        t1 = true;
                                        break;
                                    }
                                }
                                if (!t1) {
                                    ++o3;
                                    while (o3 < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize() - 1) {
                                        nPointsX.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(o3));
                                        nPointsY.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(o3));
                                        ++o3;
                                    }
                                    break;
                                }
                            }
                            for (int h = 0; h < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize(); ++h) {
                                boolean addT = false;
                                for (int n3 = 0; n3 < CFG.game.getProvince(this.activeProvinceID).getPointsSize(); ++n3) {
                                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(h) == CFG.game.getProvince(this.activeProvinceID).getPointsX(n3) && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(h) == CFG.game.getProvince(this.activeProvinceID).getPointsY(n3)) {
                                        addT = true;
                                        break;
                                    }
                                }
                                if (!addT) {
                                    break;
                                }
                                nPointsX.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(h));
                                nPointsY.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(h));
                            }
                        }
                    }
                    else {
                        boolean f1 = false;
                        for (int o2 = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsSize() - 1; o2 >= 0; --o2) {
                            if (!f1) {
                                for (int n = 0, nSize = CFG.game.getProvince(this.activeProvinceID).getPointsSize(); n < nSize; ++n) {
                                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(o2) == CFG.game.getProvince(this.activeProvinceID).getPointsX(n) && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(o2) == CFG.game.getProvince(this.activeProvinceID).getPointsY(n)) {
                                        f1 = true;
                                        nPointsX.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(o2));
                                        nPointsY.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(o2));
                                        break;
                                    }
                                }
                            }
                            else {
                                boolean end = true;
                                for (int n2 = 0, nSize2 = CFG.game.getProvince(this.activeProvinceID).getPointsSize(); n2 < nSize2; ++n2) {
                                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(o2) == CFG.game.getProvince(this.activeProvinceID).getPointsX(n2) && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(o2) == CFG.game.getProvince(this.activeProvinceID).getPointsY(n2)) {
                                        end = false;
                                        nPointsX.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsX(o2));
                                        nPointsY.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPointsY(o2));
                                        break;
                                    }
                                }
                                if (end) {
                                    break;
                                }
                            }
                        }
                    }
                }
                if (found) {
                    break;
                }
            }
            for (int a = 0; a < nPointsX.size(); ++a) {
                nPointsX.set(a, (short)(nPointsX.get(a) / CFG.map.getMapBG().getMapScale()));
                nPointsY.set(a, (short)(nPointsY.get(a) / CFG.map.getMapBG().getMapScale()));
            }
            if (this.activeProvinceID > CFG.game.getActiveProvinceID()) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).addProvinceBorder(this.activeProvinceID, nPointsX, nPointsY);
            }
            else {
                CFG.game.getProvince(this.activeProvinceID).addProvinceBorder(CFG.game.getActiveProvinceID(), nPointsX, nPointsY);
            }
            CFG.game.buildGameProvinceData(this.activeProvinceID);
            CFG.game.buildGameProvinceData(CFG.game.getActiveProvinceID());
            CFG.toast.setInView(CFG.langManager.get("Added") + " [" + this.activeProvinceID + " - " + CFG.game.getActiveProvinceID() + "]");
            CFG.menuManager.rebuildMapEditor_Connections_IDs(this.activeProvinceID);
        }
        if (Gdx.input.isKeyPressed(41) && this.activeProvinceID != CFG.game.getActiveProvinceID()) {
            final List<Short> nPointsX = new ArrayList<Short>();
            final List<Short> nPointsY = new ArrayList<Short>();
            if (this.activeProvinceID > CFG.game.getActiveProvinceID()) {
                for (int i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandByLand(this.activeProvinceID).lPointsX.size(); ++i) {
                    nPointsX.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandByLand(this.activeProvinceID).lPointsX.get(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandByLand(this.activeProvinceID).lPointsX.size() - 1 - i));
                    nPointsY.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandByLand(this.activeProvinceID).lPointsY.get(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandByLand(this.activeProvinceID).lPointsY.size() - 1 - i));
                }
                if (nPointsX.size() == 0) {
                    for (int i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandBySea(this.activeProvinceID).lPointsX.size(); ++i) {
                        nPointsX.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandBySea(this.activeProvinceID).lPointsX.get(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandBySea(this.activeProvinceID).lPointsX.size() - 1 - i));
                        nPointsY.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandBySea(this.activeProvinceID).lPointsY.get(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersLandBySea(this.activeProvinceID).lPointsY.size() - 1 - i));
                    }
                }
                if (nPointsX.size() == 0) {
                    for (int i = 0; i < CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersSeaBySea(this.activeProvinceID).lPointsX.size(); ++i) {
                        nPointsX.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersSeaBySea(this.activeProvinceID).lPointsX.get(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersSeaBySea(this.activeProvinceID).lPointsX.size() - 1 - i));
                        nPointsY.add((short)CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersSeaBySea(this.activeProvinceID).lPointsY.get(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getProvinceBordersSeaBySea(this.activeProvinceID).lPointsY.size() - 1 - i));
                    }
                }
            }
            else {
                for (int i = 0; i < CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandByLand(CFG.game.getActiveProvinceID()).lPointsX.size(); ++i) {
                    nPointsX.add((short)CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandByLand(CFG.game.getActiveProvinceID()).lPointsX.get(CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandByLand(CFG.game.getActiveProvinceID()).lPointsX.size() - 1 - i));
                    nPointsY.add((short)CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandByLand(CFG.game.getActiveProvinceID()).lPointsY.get(CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandByLand(CFG.game.getActiveProvinceID()).lPointsY.size() - 1 - i));
                }
                if (nPointsX.size() == 0) {
                    for (int i = 0; i < CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandBySea(CFG.game.getActiveProvinceID()).lPointsX.size(); ++i) {
                        nPointsX.add((short)CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandBySea(CFG.game.getActiveProvinceID()).lPointsX.get(CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandBySea(CFG.game.getActiveProvinceID()).lPointsX.size() - 1 - i));
                        nPointsY.add((short)CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandBySea(CFG.game.getActiveProvinceID()).lPointsY.get(CFG.game.getProvince(this.activeProvinceID).getProvinceBordersLandBySea(CFG.game.getActiveProvinceID()).lPointsY.size() - 1 - i));
                    }
                }
                if (nPointsX.size() == 0) {
                    for (int i = 0; i < CFG.game.getProvince(this.activeProvinceID).getProvinceBordersSeaBySea(CFG.game.getActiveProvinceID()).lPointsX.size(); ++i) {
                        nPointsX.add((short)CFG.game.getProvince(this.activeProvinceID).getProvinceBordersSeaBySea(CFG.game.getActiveProvinceID()).lPointsX.get(CFG.game.getProvince(this.activeProvinceID).getProvinceBordersSeaBySea(CFG.game.getActiveProvinceID()).lPointsX.size() - 1 - i));
                        nPointsY.add((short)CFG.game.getProvince(this.activeProvinceID).getProvinceBordersSeaBySea(CFG.game.getActiveProvinceID()).lPointsY.get(CFG.game.getProvince(this.activeProvinceID).getProvinceBordersSeaBySea(CFG.game.getActiveProvinceID()).lPointsY.size() - 1 - i));
                    }
                }
            }
            if (this.activeProvinceID > CFG.game.getActiveProvinceID()) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).removeProvinceBorder(this.activeProvinceID);
            }
            else {
                CFG.game.getProvince(this.activeProvinceID).removeProvinceBorder(CFG.game.getActiveProvinceID());
            }
            if (this.activeProvinceID > CFG.game.getActiveProvinceID()) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).addProvinceBorder(this.activeProvinceID, nPointsX, nPointsY);
            }
            else {
                CFG.game.getProvince(this.activeProvinceID).addProvinceBorder(CFG.game.getActiveProvinceID(), nPointsX, nPointsY);
            }
            CFG.game.buildGameProvinceData(this.activeProvinceID);
            CFG.game.buildGameProvinceData(CFG.game.getActiveProvinceID());
        }
        if (Gdx.input.isKeyPressed(67) && this.activeProvinceID != CFG.game.getActiveProvinceID()) {
            CFG.game.getProvince(CFG.game.getActiveProvinceID()).removeNeighboringProvince(this.activeProvinceID);
            CFG.game.getProvince(CFG.game.getActiveProvinceID()).removeNeighboringSeaProvince(this.activeProvinceID);
            CFG.game.getProvince(this.activeProvinceID).removeNeighboringProvince(CFG.game.getActiveProvinceID());
            CFG.game.getProvince(this.activeProvinceID).removeNeighboringSeaProvince(CFG.game.getActiveProvinceID());
            if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getNeighboringSeaProvincesSize() == 0) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfPort(-1);
            }
            if (!CFG.game.getProvince(this.activeProvinceID).getSeaProvince() && CFG.game.getProvince(this.activeProvinceID).getNeighboringSeaProvincesSize() == 0) {
                CFG.game.getProvince(this.activeProvinceID).setLevelOfPort(-1);
            }
            if (this.activeProvinceID > CFG.game.getActiveProvinceID()) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).removeProvinceBorder(this.activeProvinceID);
            }
            else {
                CFG.game.getProvince(this.activeProvinceID).removeProvinceBorder(CFG.game.getActiveProvinceID());
            }
            CFG.game.buildGameProvinceData(this.activeProvinceID);
            CFG.game.buildGameProvinceData(CFG.game.getActiveProvinceID());
            CFG.toast.setInView(CFG.langManager.get("Removed") + " [" + this.activeProvinceID + " - " + CFG.game.getActiveProvinceID() + "]");
            CFG.menuManager.rebuildMapEditor_Connections_IDs(this.activeProvinceID);
        }
    }
    
    protected static final void updateProvince(final int nID) {
        try {
            final FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "update/" + nID);
            final String[] tempSplit = file.readString().split(";");
            final String[] tempX = tempSplit[0].split(",");
            final String[] tempY = tempSplit[1].split(",");
            final List<Short> tempPointsX = new ArrayList<Short>();
            final List<Short> tempPointsY = new ArrayList<Short>();
            for (int j = 0; j < tempX.length; ++j) {
                tempPointsX.add((short)Integer.parseInt(tempX[j]));
                tempPointsY.add((short)Integer.parseInt(tempY[j]));
            }
            CFG.game.getProvince(nID).setPoints(tempPointsX, tempPointsY);
            CFG.game.getProvince(nID).buildProvinceBG(true);
            CFG.game.getProvince(nID).loadProvinceBG();
            CFG.game.buildGameProvinceData(CFG.game.getActiveProvinceID());
        }
        catch (GdxRuntimeException ex) {
            CFG.toast.setInView("FILE NOT FOUND: [map/" + CFG.map.getFile_ActiveMap_Path() + "update/" + nID + "]");
        }
    }
    
    @Override
    public String toString() {
        return "ACTIVE PROVINCE ID: " + this.activeProvinceID + "\n\nSPACE -> SET ACTIVE PROVINCE\nENTER -> ADD CONNECTION\nBACKSPACE -> REMOVE CONNECTION\nM -> REFLECT PROVINCE BORDER\n\nUP -> UPDATE PB VIA FILE\nDOWN -> UPDATE PROVINCE VIA FILE";
    }
}
