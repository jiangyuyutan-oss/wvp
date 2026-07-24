// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.OutputStream;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class PalletOfCivsColors_Data
{
    private List<PalletOfCivsColors_Civ_GameData> lData;
    private List<String> lCivsTags;
    private int iDataSize;
    private String UPDATE_KEY;
    
    PalletOfCivsColors_Data() {
        this.lData = new ArrayList<PalletOfCivsColors_Civ_GameData>();
        this.lCivsTags = new ArrayList<String>();
        this.iDataSize = 0;
        this.UPDATE_KEY = null;
    }
    
    protected final void setCivColor(final String nTag, final Color_GameData nColor) {
        for (int i = 0; i < this.iDataSize; ++i) {
            if (this.lCivsTags.get(i).equals(nTag)) {
                this.lData.get(i).setColor(nColor);
                return;
            }
        }
        this.lData.add(new PalletOfCivsColors_Civ_GameData(nColor));
        this.lCivsTags.add(nTag);
        this.iDataSize = this.lData.size();
    }
    
    protected final void readData(final boolean isInternal) {
        this.lData = new ArrayList<PalletOfCivsColors_Civ_GameData>();
        this.lCivsTags = new ArrayList<String>();
        this.iDataSize = 0;
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            FileHandle file = null;
            try {
                if (isInternal) {
                    file = Gdx.files.internal("game/pallets_of_civs_colors/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.game.getCiv(i).getCivTag());
                }
                else {
                    file = Gdx.files.local("game/pallets_of_civs_colors/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + CFG.game.getCiv(i).getCivTag());
                }
                try {
                    final PalletOfCivsColors_Civ_GameData nCivColor = (PalletOfCivsColors_Civ_GameData)CFG.deserialize(file.readBytes());
                    CFG.game.getCiv(i).setR((int)(nCivColor.getColor().getR() * 255.0f));
                    CFG.game.getCiv(i).setG((int)(nCivColor.getColor().getG() * 255.0f));
                    CFG.game.getCiv(i).setB((int)(nCivColor.getColor().getB() * 255.0f));
                }
                catch (ClassNotFoundException e) {
                    CFG.palletManager.loadCivilizationStandardColor(0);
                }
                catch (IOException e2) {
                    CFG.palletManager.loadCivilizationStandardColor(0);
                }
            }
            catch (GdxRuntimeException ex) {
                CFG.palletManager.loadCivilizationStandardColor(0);
            }
        }
    }
    
    protected final void saveData() {
        for (int i = 0; i < this.iDataSize; ++i) {
            final OutputStream outputSteam = null;
            try {
                try {
                    final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + CFG.game.getCiv(i + 1).getCivTag());
                    try {
                        final Civilization_GameData3 temp = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                        if ((temp.getR() == (int)(this.lData.get(i).getColor().getR() * 255.0f) && temp.getG() == (int)(this.lData.get(i).getColor().getG() * 255.0f) && temp.getB() == (int)(this.lData.get(i).getColor().getB() * 255.0f)) || ((int)(this.lData.get(i).getColor().getR() * 255.0f) == 0 && (int)(this.lData.get(i).getColor().getG() * 255.0f) == 1 && (int)(this.lData.get(i).getColor().getB() * 255.0f) == 2)) {}
                    }
                    catch (ClassNotFoundException e) {}
                }
                catch (GdxRuntimeException ex) {
                    try {
                        final FileHandle fileCiv2 = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(i + 1).getCivTag()));
                        try {
                            final Civilization_GameData3 temp2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                            if ((temp2.getR() == (int)(this.lData.get(i).getColor().getR() * 255.0f) && temp2.getG() == (int)(this.lData.get(i).getColor().getG() * 255.0f) && temp2.getB() == (int)(this.lData.get(i).getColor().getB() * 255.0f)) || ((int)(this.lData.get(i).getColor().getR() * 255.0f) == 0 && (int)(this.lData.get(i).getColor().getG() * 255.0f) == 1 && (int)(this.lData.get(i).getColor().getB() * 255.0f) == 2)) {}
                        }
                        catch (ClassNotFoundException e2) {}
                    }
                    catch (GdxRuntimeException ex4) {}
                }
                final FileHandle fileData = Gdx.files.local("game/pallets_of_civs_colors/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + this.lCivsTags.get(i));
                fileData.writeBytes(CFG.serialize(this.lData.get(i)), false);
                try {
                    FileHandle file;
                    if (CFG.readLocalFiles()) {
                        file = Gdx.files.local("game/pallets_of_civs_colors/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + "Age_of_Civilizations");
                    }
                    else {
                        file = Gdx.files.internal("game/pallets_of_civs_colors/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + "Age_of_Civilizations");
                    }
                    final String tempTags = file.readString();
                    if (tempTags.indexOf(this.lCivsTags.get(i)) < 0) {
                        final FileHandle fileSave = Gdx.files.local("game/pallets_of_civs_colors/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + "Age_of_Civilizations");
                        fileSave.writeString(tempTags + this.lCivsTags.get(i) + ";", false);
                    }
                }
                catch (GdxRuntimeException ex2) {
                    final FileHandle fileSave2 = Gdx.files.local("game/pallets_of_civs_colors/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "/" + "Age_of_Civilizations");
                    fileSave2.writeString(this.lCivsTags.get(i) + ";", false);
                }
            }
            catch (IOException ex5) {}
            finally {
                if (outputSteam != null) {
                    try {
                        outputSteam.close();
                    }
                    catch (Exception ex6) {}
                }
            }
            Label_0954:;
        }
        try {
            FileHandle file2;
            if (CFG.readLocalFiles()) {
                file2 = Gdx.files.local("game/pallets_of_civs_colors/Age_of_Civilizations");
            }
            else {
                file2 = Gdx.files.internal("game/pallets_of_civs_colors/Age_of_Civilizations");
            }
            final String tempTags2 = file2.readString();
            if (tempTags2.indexOf(CFG.EDITOR_ACTIVE_GAMEDATA_TAG) < 0) {
                final FileHandle fileSave3 = Gdx.files.local("game/pallets_of_civs_colors/Age_of_Civilizations");
                fileSave3.writeString(tempTags2 + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
            }
        }
        catch (GdxRuntimeException ex3) {
            final FileHandle fileSave4 = Gdx.files.local("game/pallets_of_civs_colors/Age_of_Civilizations");
            fileSave4.writeString(CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
        }
    }
    
    protected final int getDataSize() {
        return this.iDataSize;
    }
    
    protected final String getUPDATE_KEY() {
        return this.UPDATE_KEY;
    }
    
    protected final void setUPDATE_KEY(final String nUPDATE_KEY) {
        this.UPDATE_KEY = nUPDATE_KEY;
    }
}
