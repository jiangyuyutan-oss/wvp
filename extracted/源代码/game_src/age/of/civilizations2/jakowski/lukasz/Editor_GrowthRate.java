// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Editor_GrowthRate extends Editor
{
    protected static float currentGrowthRate;
    protected static List<UndoGrowthRate> lUndo;
    
    private static final void addUndo(final int nProvinceID) {
        if (nProvinceID < 0) {
            return;
        }
        if (Editor_GrowthRate.lUndo.size() > 0) {
            if (Editor_GrowthRate.lUndo.get(Editor_GrowthRate.lUndo.size() - 1).iProvinceID != nProvinceID && Editor_GrowthRate.currentGrowthRate != CFG.game.getProvince(nProvinceID).getGrowthRate_Population()) {
                if (Editor_GrowthRate.lUndo.size() > 50) {
                    Editor_GrowthRate.lUndo.remove(0);
                    Editor_GrowthRate.lUndo.add(new UndoGrowthRate(nProvinceID, CFG.game.getProvince(nProvinceID).getGrowthRate_Population()));
                }
                else {
                    Editor_GrowthRate.lUndo.add(new UndoGrowthRate(nProvinceID, CFG.game.getProvince(nProvinceID).getGrowthRate_Population()));
                }
            }
        }
        else if (Editor_GrowthRate.currentGrowthRate != CFG.game.getProvince(nProvinceID).getGrowthRate_Population()) {
            Editor_GrowthRate.lUndo.add(new UndoGrowthRate(nProvinceID, CFG.game.getProvince(nProvinceID).getGrowthRate_Population()));
        }
    }
    
    protected static void popUndo() {
        if (Editor_GrowthRate.lUndo.size() > 0) {
            CFG.game.setActiveProvinceID(Editor_GrowthRate.lUndo.get(Editor_GrowthRate.lUndo.size() - 1).iProvinceID);
            Editor_GrowthRate.currentGrowthRate = Editor_GrowthRate.lUndo.get(Editor_GrowthRate.lUndo.size() - 1).fGrowthRate;
            actionSave(false);
            if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince()) {
                CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
            }
            Editor_GrowthRate.lUndo.remove(Editor_GrowthRate.lUndo.size() - 1);
        }
    }
    
    public Editor_GrowthRate() {
        Editor_GrowthRate.lUndo = new ArrayList<UndoGrowthRate>();
    }
    
    @Override
    protected void keyDown(final int keycode) {
        if (Gdx.input.isKeyPressed(21)) {
            final int tempInt = (int)(Editor_GrowthRate.currentGrowthRate * 100.0f) - 1;
            Editor_GrowthRate.currentGrowthRate = tempInt / 100.0f;
            if (Editor_GrowthRate.currentGrowthRate < 0.02f) {
                Editor_GrowthRate.currentGrowthRate = 0.02f;
            }
        }
        if (Gdx.input.isKeyPressed(22)) {
            final int tempInt = (int)(Editor_GrowthRate.currentGrowthRate * 100.0f) + 1;
            Editor_GrowthRate.currentGrowthRate = tempInt / 100.0f;
            if (Editor_GrowthRate.currentGrowthRate > 1.0f) {
                Editor_GrowthRate.currentGrowthRate = 1.0f;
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
            CFG.game.getProvince(CFG.game.getActiveProvinceID()).setGrowthRate_Population(Editor_GrowthRate.currentGrowthRate);
            if (CFG.VIEW_SHOW_VALUES) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(0).updateArmyWidth("" + (int)(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getGrowthRate_Population() * 100.0f) + "%");
            }
            CFG.game.saveProvince_Info_GameData(CFG.game.getActiveProvinceID());
        }
    }
    
    @Override
    public String toString() {
        return "GROWTH RATE: " + (int)(Editor_GrowthRate.currentGrowthRate * 100.0f) + "%";
    }
    
    static {
        Editor_GrowthRate.currentGrowthRate = 1.0f;
    }
}
