// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Editor_Regions extends Editor
{
    protected static int activeRegion;
    protected static List<UndoOptimizationRegions> lUndo;
    
    private static final void addUndo(final int nProvinceID) {
        if (nProvinceID < 0) {
            return;
        }
        if (Editor_Regions.lUndo.size() > 0) {
            if (Editor_Regions.lUndo.get(Editor_Regions.lUndo.size() - 1).iProvinceID != nProvinceID && Editor_Regions.activeRegion != CFG.game.getRegionID(nProvinceID)) {
                if (Editor_Regions.lUndo.size() > 50) {
                    Editor_Regions.lUndo.remove(0);
                    Editor_Regions.lUndo.add(new UndoOptimizationRegions(nProvinceID, CFG.game.getRegionID(nProvinceID)));
                }
                else {
                    Editor_Regions.lUndo.add(new UndoOptimizationRegions(nProvinceID, CFG.game.getRegionID(nProvinceID)));
                }
            }
        }
        else if (Editor_Regions.activeRegion != CFG.game.getRegionID(nProvinceID)) {
            Editor_Regions.lUndo.add(new UndoOptimizationRegions(nProvinceID, CFG.game.getRegionID(nProvinceID)));
        }
    }
    
    protected static void popUndo() {
        if (Editor_Regions.lUndo.size() > 0) {
            CFG.game.setActiveProvinceID(Editor_Regions.lUndo.get(Editor_Regions.lUndo.size() - 1).iProvinceID);
            Editor_Regions.activeRegion = Editor_Regions.lUndo.get(Editor_Regions.lUndo.size() - 1).iRegionID;
            actionUpdateRegionID(false);
            if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince()) {
                CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
            }
            Editor_Regions.lUndo.remove(Editor_Regions.lUndo.size() - 1);
        }
    }
    
    protected Editor_Regions() {
        Editor_Regions.lUndo = new ArrayList<UndoOptimizationRegions>();
    }
    
    @Override
    protected void keyDown(final int keycode) {
        if (Gdx.input.isKeyPressed(21)) {
            --Editor_Regions.activeRegion;
            if (Editor_Regions.activeRegion < 0) {
                Editor_Regions.activeRegion = CFG.game.getRegions().size();
            }
        }
        else if (Gdx.input.isKeyPressed(22)) {
            ++Editor_Regions.activeRegion;
            if (Editor_Regions.activeRegion > CFG.game.getRegions().size()) {
                Editor_Regions.activeRegion = 0;
            }
        }
        if ((Gdx.input.isKeyPressed(20) || Gdx.input.isKeyPressed(19)) && CFG.game.getActiveProvinceID() >= 0) {
            Editor_Regions.activeRegion = CFG.game.getRegionID(CFG.game.getActiveProvinceID());
        }
        if (Gdx.input.isKeyPressed(62)) {
            actionUpdateRegionID(true);
        }
        if (Gdx.input.isKeyPressed(66)) {
            saveRegions();
        }
    }
    
    protected static final void actionUpdateRegionID(final boolean addUndo) {
        if (CFG.game.getActiveProvinceID() >= 0) {
            if (addUndo) {
                addUndo(CFG.game.getActiveProvinceID());
            }
            for (int i = 0; i < CFG.game.getRegions().size(); ++i) {
                for (int j = 0; j < CFG.game.getRegions().get(i).getProvincesSize(); ++j) {
                    if (CFG.game.getRegions().get(i).getProvince(j) == CFG.game.getActiveProvinceID()) {
                        CFG.game.getRegions().get(i).removeProvince(j);
                        CFG.game.getRegions().get(i).buildRegionBounds();
                    }
                }
            }
            if (Editor_Regions.activeRegion >= CFG.game.getRegions().size()) {
                Menu_GameEditor_Regions.lColors.add(CFG.getRandomColor());
                CFG.game.getRegions().add(new Region());
                CFG.game.getRegions().get(CFG.game.getRegions().size() - 1).addProvince(CFG.game.getActiveProvinceID());
                CFG.game.getRegions().get(CFG.game.getRegions().size() - 1).buildRegionBounds();
                CFG.game.updateRegionsSize();
            }
            else {
                CFG.game.getRegions().get(Editor_Regions.activeRegion).addProvince(CFG.game.getActiveProvinceID());
                CFG.game.getRegions().get(Editor_Regions.activeRegion).buildRegionBounds();
            }
            if (Menu_MapEditor_OptimizationRegions.showValues) {
                CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy_Obj(0).updateArmyWidth(CFG.game.getRegionID(CFG.game.getActiveProvinceID()));
            }
            CFG.setRender_3(true);
        }
    }
    
    protected static final void saveRegions() {
        final FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "regions");
        String sLine = "";
        for (int i = 0; i < CFG.game.getRegions().size(); ++i) {
            if (CFG.game.getRegions().get(i).getProvincesSize() == 0) {
                Menu_GameEditor_Regions.lColors.remove(i);
                CFG.game.getRegions().remove(i--);
            }
        }
        for (int i = 0; i < CFG.game.getRegions().size(); ++i) {
            for (int j = 0; j < CFG.game.getRegions().get(i).getProvincesSize(); ++j) {
                sLine = sLine + CFG.game.getRegions().get(i).getProvince(j) + ";";
            }
            if (i != CFG.game.getRegions().size() - 1) {
                sLine += "\n";
            }
        }
        fileSave.writeString(sLine, false);
        CFG.game.loadRegions();
    }
    
    @Override
    public String toString() {
        return "SET TO REGION ID: " + Editor_Regions.activeRegion + ((CFG.game.getActiveProvinceID() >= 0) ? ("\n\nACTIVE PROVINCE REGION ID: " + CFG.game.getRegionID(CFG.game.getActiveProvinceID()) + "\nNUMBER OF PROVINCES: " + CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getProvincesSize() + "\nWIDTH: " + (CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMaxX() - CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMinX()) + " [" + (int)((CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMaxX() - CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMinX()) * 100.0f / CFG.map.getMapBG().getWidth()) + "%]\nHEIGHT:" + (CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMaxY() - CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMinY()) + " [" + (int)((CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMaxY() - CFG.game.getRegions().get(CFG.game.getRegionID(CFG.game.getActiveProvinceID())).getMinY()) * 100.0f / CFG.map.getMapBG().getHeight()) + "%]") : "");
    }
    
    static {
        Editor_Regions.activeRegion = 0;
    }
}
