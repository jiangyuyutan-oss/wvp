// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

public class Editor_MapRegions extends Editor
{
    protected static int iActiveRegionID;
    protected static List<UndoContinent> lUndo;
    
    protected Editor_MapRegions() {
        Editor_MapRegions.lUndo = new ArrayList<UndoContinent>();
    }
    
    private static final void addUndo(final int nProvinceID) {
        if (nProvinceID < 0) {
            return;
        }
        if (Editor_MapRegions.lUndo.size() > 0) {
            if (Editor_MapRegions.lUndo.get(Editor_MapRegions.lUndo.size() - 1).iProvinceID != nProvinceID && Editor_MapRegions.iActiveRegionID != CFG.game.getProvince(nProvinceID).getRegion()) {
                if (Editor_MapRegions.lUndo.size() > 50) {
                    Editor_MapRegions.lUndo.remove(0);
                    Editor_MapRegions.lUndo.add(new UndoContinent(nProvinceID, CFG.game.getProvince(nProvinceID).getRegion()));
                }
                else {
                    Editor_MapRegions.lUndo.add(new UndoContinent(nProvinceID, CFG.game.getProvince(nProvinceID).getRegion()));
                }
            }
        }
        else if (Editor_MapRegions.iActiveRegionID != CFG.game.getProvince(nProvinceID).getRegion()) {
            Editor_MapRegions.lUndo.add(new UndoContinent(nProvinceID, CFG.game.getProvince(nProvinceID).getRegion()));
        }
    }
    
    protected static void popUndo() {
        if (Editor_MapRegions.lUndo.size() > 0) {
            CFG.game.setActiveProvinceID(Editor_MapRegions.lUndo.get(Editor_MapRegions.lUndo.size() - 1).iProvinceID);
            Editor_MapRegions.iActiveRegionID = Editor_MapRegions.lUndo.get(Editor_MapRegions.lUndo.size() - 1).iContinentID;
            actionSave(false);
            if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince()) {
                CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
            }
            Editor_MapRegions.lUndo.remove(Editor_MapRegions.lUndo.size() - 1);
        }
    }
    
    protected static final void actionSave(final boolean addUndo) {
        if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfPort() >= -1) {
            if (addUndo) {
                addUndo(CFG.game.getActiveProvinceID());
            }
            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setRegion(Editor_MapRegions.iActiveRegionID);
            CFG.game.saveProvince_Info_GameData(CFG.game.getActiveProvinceID());
        }
    }
    
    @Override
    protected void keyDown(final int keycode) {
        if (Gdx.input.isKeyPressed(21)) {
            --Editor_MapRegions.iActiveRegionID;
            if (Editor_MapRegions.iActiveRegionID < 0) {
                Editor_MapRegions.iActiveRegionID = CFG.map.getMapRegions().getRegionsSize() - 1;
            }
        }
        else if (Gdx.input.isKeyPressed(22)) {
            ++Editor_MapRegions.iActiveRegionID;
            if (Editor_MapRegions.iActiveRegionID > CFG.map.getMapRegions().getRegionsSize() - 1) {
                Editor_MapRegions.iActiveRegionID = 0;
            }
        }
        if (Gdx.input.isKeyPressed(62) && CFG.game.getActiveProvinceID() >= 0) {
            actionSave(true);
        }
    }
    
    @Override
    public String toString() {
        return "REGION: " + CFG.map.getMapRegions().getName(Editor_MapRegions.iActiveRegionID);
    }
    
    static {
        Editor_MapRegions.iActiveRegionID = 1;
    }
}
