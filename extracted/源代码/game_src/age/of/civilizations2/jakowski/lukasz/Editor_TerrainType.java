// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Editor_TerrainType extends Editor
{
    protected static int currentTerrainTypeID;
    protected static List<UndoTerrain> lUndo;
    
    private static final void addUndo(final int nProvinceID) {
        if (nProvinceID < 0) {
            return;
        }
        if (Editor_TerrainType.lUndo.size() > 0) {
            if (Editor_TerrainType.lUndo.get(Editor_TerrainType.lUndo.size() - 1).iProvinceID != nProvinceID && Editor_TerrainType.currentTerrainTypeID != CFG.game.getProvince(nProvinceID).getTerrainTypeID()) {
                if (Editor_TerrainType.lUndo.size() > 50) {
                    Editor_TerrainType.lUndo.remove(0);
                    Editor_TerrainType.lUndo.add(new UndoTerrain(nProvinceID, CFG.game.getProvince(nProvinceID).getTerrainTypeID()));
                }
                else {
                    Editor_TerrainType.lUndo.add(new UndoTerrain(nProvinceID, CFG.game.getProvince(nProvinceID).getTerrainTypeID()));
                }
            }
        }
        else if (Editor_TerrainType.currentTerrainTypeID != CFG.game.getProvince(nProvinceID).getTerrainTypeID()) {
            Editor_TerrainType.lUndo.add(new UndoTerrain(nProvinceID, CFG.game.getProvince(nProvinceID).getTerrainTypeID()));
        }
    }
    
    protected static void popUndo() {
        if (Editor_TerrainType.lUndo.size() > 0) {
            CFG.game.setActiveProvinceID(Editor_TerrainType.lUndo.get(Editor_TerrainType.lUndo.size() - 1).iProvinceID);
            Editor_TerrainType.currentTerrainTypeID = Editor_TerrainType.lUndo.get(Editor_TerrainType.lUndo.size() - 1).iTerrainID;
            actionSave(false);
            if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince()) {
                CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
            }
            Editor_TerrainType.lUndo.remove(Editor_TerrainType.lUndo.size() - 1);
        }
    }
    
    public Editor_TerrainType() {
        Editor_TerrainType.lUndo = new ArrayList<UndoTerrain>();
    }
    
    @Override
    protected void keyDown(final int keycode) {
        if (Gdx.input.isKeyPressed(21)) {
            --Editor_TerrainType.currentTerrainTypeID;
            if (Editor_TerrainType.currentTerrainTypeID < 1) {
                Editor_TerrainType.currentTerrainTypeID = CFG.terrainTypesManager.getTerrainsSize() - 1;
            }
        }
        if (Gdx.input.isKeyPressed(22)) {
            ++Editor_TerrainType.currentTerrainTypeID;
            if (Editor_TerrainType.currentTerrainTypeID > CFG.terrainTypesManager.getTerrainsSize() - 1) {
                Editor_TerrainType.currentTerrainTypeID = 1;
            }
        }
        if (Gdx.input.isKeyPressed(62)) {
            actionSave(true);
        }
    }
    
    protected static final void actionSave(final boolean addUndo) {
        if (CFG.game.getActiveProvinceID() >= 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
            if (addUndo) {
                addUndo(CFG.game.getActiveProvinceID());
            }
            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setTerrainTypeID(Editor_TerrainType.currentTerrainTypeID);
            CFG.game.saveProvince_Info_GameData(CFG.game.getActiveProvinceID());
        }
    }
    
    @Override
    public String toString() {
        return "TERRAIN: " + CFG.terrainTypesManager.getName(Editor_TerrainType.currentTerrainTypeID);
    }
    
    static {
        Editor_TerrainType.currentTerrainTypeID = 1;
    }
}
