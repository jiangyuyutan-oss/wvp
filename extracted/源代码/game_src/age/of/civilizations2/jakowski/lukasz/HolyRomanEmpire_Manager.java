// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;

public class HolyRomanEmpire_Manager
{
    protected static final String HOLY_ROMAN_EMPRIE_TAG = "holy";
    protected static final int MAX_NUM_OF_ELECTORS = 7;
    protected HolyRomanEmpire_GameData holyRomanEmpire;
    protected static final Color oColorHRE;
    protected static final Color oColorHRE_BG;
    protected static final Color oColorHRE_Emperor;
    protected static final Color oColorHRE_Electors;
    protected static final Color oColorHRE_NotControledByEmpire;
    private String sHRE_Name;
    
    protected HolyRomanEmpire_Manager() {
        this.updateHREName();
    }
    
    protected final void initHolyRomanEmpire() {
        this.holyRomanEmpire = null;
        this.holyRomanEmpire = new HolyRomanEmpire_GameData();
    }
    
    protected final void loadHolyRomanEmpire_ScenarioData() {
        this.holyRomanEmpire = null;
        FileHandle file;
        if (CFG.game.getGameScenarios().getScenarioIsInternal(CFG.game.getScenarioID())) {
            file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.game.getGameScenarios().getScenarioTag(CFG.game.getScenarioID()) + "/" + CFG.game.getGameScenarios().getScenarioTag(CFG.game.getScenarioID()) + "_HRE");
        }
        else {
            file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.game.getGameScenarios().getScenarioTag(CFG.game.getScenarioID()) + "/" + CFG.game.getGameScenarios().getScenarioTag(CFG.game.getScenarioID()) + "_HRE");
        }
        try {
            this.holyRomanEmpire = (HolyRomanEmpire_GameData)CFG.deserialize(file.readBytes());
            for (int i = 0; i < CFG.holyRomanEmpire_Manager.getHRE().getProvincesSize(); ++i) {
                try {
                    if (!CFG.game.getProvince(CFG.holyRomanEmpire_Manager.getHRE().getProvinces(i)).getSeaProvince()) {
                        CFG.game.getProvince(CFG.holyRomanEmpire_Manager.getHRE().getProvinces(i)).setIsPartOfHolyRomanEmpire(true);
                    }
                }
                catch (IndexOutOfBoundsException ex2) {}
            }
            for (int i = 0; i < CFG.holyRomanEmpire_Manager.getHRE().getPrincesSize(); ++i) {
                try {
                    CFG.game.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getPrince(i)).setIsPartOfHolyRomanEmpire(true);
                }
                catch (IndexOutOfBoundsException ex) {
                    CFG.holyRomanEmpire_Manager.getHRE().removePrinceID(i--);
                }
            }
            return;
        }
        catch (ClassNotFoundException ex3) {}
        catch (IOException ex4) {}
        catch (GdxRuntimeException ex5) {}
        this.initHolyRomanEmpire();
    }
    
    protected final HolyRomanEmpire_GameData getHRE() {
        return this.holyRomanEmpire;
    }
    
    protected final boolean addProvince(final int nProvinceID) {
        if (!this.holyRomanEmpire.addProvince(nProvinceID) || CFG.game.getProvince(nProvinceID).getCivID() <= 0 || CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getCapitalProvinceID() != nProvinceID) {
            return false;
        }
        if (CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(nProvinceID).getCivID()) {
            for (int i = 0; i < this.holyRomanEmpire.getPrincesSize(); ++i) {
                if (this.holyRomanEmpire.getPrince(i) == CFG.game.getProvince(nProvinceID).getCivID()) {
                    return false;
                }
            }
            for (int i = 0; i < this.holyRomanEmpire.getProvincesSize(); ++i) {
                if (CFG.game.getProvince(this.holyRomanEmpire.getProvinces(i)).getCivID() != CFG.game.getProvince(nProvinceID).getCivID() && CFG.game.getCiv(CFG.game.getProvince(this.holyRomanEmpire.getProvinces(i)).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(nProvinceID).getCivID() && CFG.game.getProvince(this.holyRomanEmpire.getProvinces(i)).getCivID() > 0 && this.holyRomanEmpire.getIsImperialProvince(CFG.game.getCiv(CFG.game.getProvince(this.holyRomanEmpire.getProvinces(i)).getCivID()).getCapitalProvinceID())) {
                    this.holyRomanEmpire.addPrince(CFG.game.getProvince(this.holyRomanEmpire.getProvinces(i)).getCivID());
                }
            }
            this.holyRomanEmpire.addPrince(CFG.game.getProvince(nProvinceID).getCivID());
            return true;
        }
        if (this.holyRomanEmpire.getIsPrince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID())) {
            for (int i = 0; i < this.holyRomanEmpire.getPrincesSize(); ++i) {
                if (this.holyRomanEmpire.getPrince(i) == CFG.game.getProvince(nProvinceID).getCivID()) {
                    return false;
                }
            }
            this.holyRomanEmpire.addPrince(CFG.game.getProvince(nProvinceID).getCivID());
            return true;
        }
        return false;
    }
    
    protected final boolean removeProvince(final int nProvinceID) {
        if (this.holyRomanEmpire.removeProvince(nProvinceID) && CFG.game.getProvince(nProvinceID).getCivID() > 0 && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getCapitalProvinceID() == nProvinceID) {
            for (int i = 0; i < this.holyRomanEmpire.getPrincesSize(); ++i) {
                if (this.holyRomanEmpire.getPrince(i) == CFG.game.getProvince(nProvinceID).getCivID()) {
                    this.holyRomanEmpire.removePrince(CFG.game.getProvince(nProvinceID).getCivID());
                    return true;
                }
            }
        }
        return false;
    }
    
    protected final String getHRE_Name() {
        return this.sHRE_Name;
    }
    
    protected final void updateHREName() {
        this.sHRE_Name = CFG.langManager.getCiv("holy");
    }
    
    static {
        oColorHRE = new Color(1.0f, 0.8f, 0.11764706f, 1.0f);
        oColorHRE_BG = new Color(1.0f, 1.0f, 0.0f, 1.0f);
        oColorHRE_Emperor = new Color(1.0f, 1.0f, 0.0f, 1.0f);
        oColorHRE_Electors = new Color(0.91764706f, 0.74509805f, 0.1764706f, 1.0f);
        oColorHRE_NotControledByEmpire = new Color(0.92156863f, 0.039215688f, 0.039215688f, 1.0f);
    }
}
