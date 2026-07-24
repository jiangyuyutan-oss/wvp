// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Editor_Continents extends Editor
{
    protected static int iActiveContinentID;
    protected static List<UndoContinent> lUndo;
    
    protected Editor_Continents() {
        Editor_Continents.lUndo = new ArrayList<UndoContinent>();
    }
    
    private static final void addUndo(final int nProvinceID) {
        if (nProvinceID < 0) {
            return;
        }
        if (Editor_Continents.lUndo.size() > 0) {
            if (Editor_Continents.lUndo.get(Editor_Continents.lUndo.size() - 1).iProvinceID != nProvinceID && Editor_Continents.iActiveContinentID != CFG.game.getProvince(nProvinceID).getContinent()) {
                if (Editor_Continents.lUndo.size() > 50) {
                    Editor_Continents.lUndo.remove(0);
                    Editor_Continents.lUndo.add(new UndoContinent(nProvinceID, CFG.game.getProvince(nProvinceID).getContinent()));
                }
                else {
                    Editor_Continents.lUndo.add(new UndoContinent(nProvinceID, CFG.game.getProvince(nProvinceID).getContinent()));
                }
            }
        }
        else if (Editor_Continents.iActiveContinentID != CFG.game.getProvince(nProvinceID).getContinent()) {
            Editor_Continents.lUndo.add(new UndoContinent(nProvinceID, CFG.game.getProvince(nProvinceID).getContinent()));
        }
    }
    
    protected static void popUndo() {
        if (Editor_Continents.lUndo.size() > 0) {
            CFG.game.setActiveProvinceID(Editor_Continents.lUndo.get(Editor_Continents.lUndo.size() - 1).iProvinceID);
            Editor_Continents.iActiveContinentID = Editor_Continents.lUndo.get(Editor_Continents.lUndo.size() - 1).iContinentID;
            actionSave(false);
            if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince()) {
                CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
            }
            Editor_Continents.lUndo.remove(Editor_Continents.lUndo.size() - 1);
        }
    }
    
    protected static final void actionSave(final boolean addUndo) {
        if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfPort() >= -1) {
            if (addUndo) {
                addUndo(CFG.game.getActiveProvinceID());
            }
            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setContinent(Editor_Continents.iActiveContinentID);
            CFG.game.saveProvince_Info_GameData(CFG.game.getActiveProvinceID());
        }
    }
    
    @Override
    protected void keyDown(final int keycode) {
        if (Gdx.input.isKeyPressed(21)) {
            --Editor_Continents.iActiveContinentID;
            if (Editor_Continents.iActiveContinentID < 0) {
                Editor_Continents.iActiveContinentID = CFG.map.getMapContinents().getContinentsSize() - 1;
            }
        }
        else if (Gdx.input.isKeyPressed(22)) {
            ++Editor_Continents.iActiveContinentID;
            if (Editor_Continents.iActiveContinentID > CFG.map.getMapContinents().getContinentsSize() - 1) {
                Editor_Continents.iActiveContinentID = 0;
            }
        }
        if (Gdx.input.isKeyPressed(62) && CFG.game.getActiveProvinceID() >= 0) {
            actionSave(true);
        }
    }
    
    @Override
    public String toString() {
        return "CONTINENT: " + CFG.map.getMapContinents().getName(Editor_Continents.iActiveContinentID);
    }
    
    static {
        Editor_Continents.iActiveContinentID = 1;
    }
}
