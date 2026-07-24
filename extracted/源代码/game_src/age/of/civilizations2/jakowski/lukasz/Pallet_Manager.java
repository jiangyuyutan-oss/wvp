// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class Pallet_Manager
{
    protected static int NUM_OF_COLORS;
    private int iActivePalletID;
    private List<String> lPalletsTags;
    private List<Boolean> isInternal;
    private int iNumOfPallets;
    private List<List<Color>> lSampleColors;
    private List<Integer> lColorsInPallet;
    private final int SAMPLE_COLORS_SIZE = 10;
    
    protected Pallet_Manager() {
        this.iActivePalletID = 0;
        this.iNumOfPallets = 0;
        this.updatePalletsOfCivsColorsTags();
    }
    
    protected final void updatePalletsOfCivsColorsTags() {
        try {
            final FileHandle tempFileT = Gdx.files.internal("game/pallets_of_civs_colors/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            final String[] tagsSPLITED = tempT.split(";");
            this.lPalletsTags = new ArrayList<String>();
            this.isInternal = new ArrayList<Boolean>();
            for (int i = 0; i < tagsSPLITED.length; ++i) {
                this.lPalletsTags.add(tagsSPLITED[i]);
                this.isInternal.add(true);
            }
            if (CFG.readLocalFiles()) {
                try {
                    final FileHandle tempFileT_Local = Gdx.files.local("game/pallets_of_civs_colors/Age_of_Civilizations");
                    final String tempT_Local = tempFileT_Local.readString();
                    final String[] tagsSPLITED_Local = tempT_Local.split(";");
                    for (int j = 0; j < tagsSPLITED_Local.length; ++j) {
                        this.lPalletsTags.add(tagsSPLITED_Local[j]);
                        this.isInternal.add(false);
                    }
                }
                catch (GdxRuntimeException ex2) {}
            }
            this.lSampleColors = new ArrayList<List<Color>>();
            this.lColorsInPallet = new ArrayList<Integer>();
            this.iNumOfPallets = this.lPalletsTags.size();
            for (int k = 0; k < this.iNumOfPallets; ++k) {
                FileHandle tempFileT2;
                if (this.isInternal.get(k)) {
                    tempFileT2 = Gdx.files.internal("game/pallets_of_civs_colors/" + this.lPalletsTags.get(k) + "/" + "Age_of_Civilizations");
                }
                else {
                    tempFileT2 = Gdx.files.local("game/pallets_of_civs_colors/" + this.lPalletsTags.get(k) + "/" + "Age_of_Civilizations");
                }
                final String tempT2 = tempFileT2.readString();
                final String[] tagsSPLITED2 = tempT2.split(";");
                this.lColorsInPallet.add(tagsSPLITED2.length);
                final List<Color> tempSampleColors = new ArrayList<Color>();
                for (int l = 0; l < 10 && l < tagsSPLITED2.length; ++l) {
                    try {
                        try {
                            PalletOfCivsColors_Civ_GameData tempColor;
                            if (this.isInternal.get(k)) {
                                tempColor = (PalletOfCivsColors_Civ_GameData)CFG.deserialize(Gdx.files.internal("game/pallets_of_civs_colors/" + this.lPalletsTags.get(k) + "/" + tagsSPLITED2[l]).readBytes());
                            }
                            else {
                                tempColor = (PalletOfCivsColors_Civ_GameData)CFG.deserialize(Gdx.files.local("game/pallets_of_civs_colors/" + this.lPalletsTags.get(k) + "/" + tagsSPLITED2[l]).readBytes());
                            }
                            tempSampleColors.add(new Color(tempColor.getColor().getR(), tempColor.getColor().getG(), tempColor.getColor().getB(), 1.0f));
                        }
                        catch (ClassNotFoundException e) {}
                        catch (IOException e2) {}
                    }
                    catch (GdxRuntimeException ex) {}
                }
                this.lSampleColors.add(tempSampleColors);
            }
        }
        catch (GdxRuntimeException ex3) {}
    }
    
    protected final void loadCivilizationsPaletteOfColors(final int nPaletteID) {
        if (nPaletteID == 0) {
            this.loadCivilizationStandardColors();
        }
        else {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                FileHandle file = null;
                try {
                    if (this.isInternal.get(nPaletteID - 1)) {
                        file = Gdx.files.internal("game/pallets_of_civs_colors/" + this.lPalletsTags.get(nPaletteID - 1) + "/" + CFG.game.getCiv(i).getCivTag());
                    }
                    else {
                        file = Gdx.files.local("game/pallets_of_civs_colors/" + this.lPalletsTags.get(nPaletteID - 1) + "/" + CFG.game.getCiv(i).getCivTag());
                    }
                    try {
                        final PalletOfCivsColors_Civ_GameData nCivColor = (PalletOfCivsColors_Civ_GameData)CFG.deserialize(file.readBytes());
                        CFG.game.getCiv(i).setR((int)(nCivColor.getColor().getR() * 255.0f));
                        CFG.game.getCiv(i).setG((int)(nCivColor.getColor().getG() * 255.0f));
                        CFG.game.getCiv(i).setB((int)(nCivColor.getColor().getB() * 255.0f));
                    }
                    catch (ClassNotFoundException e) {
                        this.loadCivilizationStandardColor(i);
                    }
                    catch (IOException e2) {
                        this.loadCivilizationStandardColor(i);
                    }
                }
                catch (GdxRuntimeException ex) {
                    this.loadCivilizationStandardColor(i);
                }
            }
        }
    }
    
    protected final void loadCivilizationPalletColor(final int nPaletteID, final int nCivID) {
        try {
            FileHandle file;
            if (this.isInternal.get(nPaletteID - 1)) {
                file = Gdx.files.internal("game/pallets_of_civs_colors/" + this.lPalletsTags.get(nPaletteID - 1) + "/" + CFG.game.getCiv(nCivID).getCivTag());
            }
            else {
                file = Gdx.files.local("game/pallets_of_civs_colors/" + this.lPalletsTags.get(nPaletteID - 1) + "/" + CFG.game.getCiv(nCivID).getCivTag());
            }
            try {
                final PalletOfCivsColors_Civ_GameData nCivColor = (PalletOfCivsColors_Civ_GameData)CFG.deserialize(file.readBytes());
                CFG.game.getCiv(nCivID).setR((int)(nCivColor.getColor().getR() * 255.0f));
                CFG.game.getCiv(nCivID).setG((int)(nCivColor.getColor().getG() * 255.0f));
                CFG.game.getCiv(nCivID).setB((int)(nCivColor.getColor().getB() * 255.0f));
            }
            catch (ClassNotFoundException e) {
                this.loadCivilizationStandardColor(nCivID);
            }
            catch (IOException e2) {
                this.loadCivilizationStandardColor(nCivID);
            }
        }
        catch (GdxRuntimeException ex) {
            this.loadCivilizationStandardColor(nCivID);
        }
    }
    
    protected final void loadCivilizationStandardColors() {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            this.loadCivilizationStandardColor(i);
        }
    }
    
    protected final void loadCivilizationStandardColor(final int nCivID) {
        try {
            try {
                final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + CFG.game.getCiv(nCivID).getCivTag());
                final Civilization_GameData3 tempCivGameData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                CFG.game.getCiv(nCivID).setR(tempCivGameData.getR());
                CFG.game.getCiv(nCivID).setG(tempCivGameData.getG());
                CFG.game.getCiv(nCivID).setB(tempCivGameData.getB());
            }
            catch (GdxRuntimeException ex) {
                try {
                    final FileHandle fileCiv2 = Gdx.files.local("game/civilizations/" + CFG.game.getCiv(nCivID).getCivTag());
                    final Civilization_GameData3 tempCivGameData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                    CFG.game.getCiv(nCivID).setR(tempCivGameData2.getR());
                    CFG.game.getCiv(nCivID).setG(tempCivGameData2.getG());
                    CFG.game.getCiv(nCivID).setB(tempCivGameData2.getB());
                }
                catch (GdxRuntimeException ex2) {
                    try {
                        final FileHandle fileCiv3 = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(nCivID).getCivTag()));
                        final Civilization_GameData3 tempCivGameData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                        CFG.game.getCiv(nCivID).setR(tempCivGameData3.getR());
                        CFG.game.getCiv(nCivID).setG(tempCivGameData3.getG());
                        CFG.game.getCiv(nCivID).setB(tempCivGameData3.getB());
                    }
                    catch (GdxRuntimeException exe) {
                        try {
                            final FileHandle fileCiv4 = Gdx.files.local("game/civilizations/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(nCivID).getCivTag()));
                            final Civilization_GameData3 tempCivGameData4 = (Civilization_GameData3)CFG.deserialize(fileCiv4.readBytes());
                            CFG.game.getCiv(nCivID).setR(tempCivGameData4.getR());
                            CFG.game.getCiv(nCivID).setG(tempCivGameData4.getG());
                            CFG.game.getCiv(nCivID).setB(tempCivGameData4.getB());
                        }
                        catch (GdxRuntimeException exr) {
                            try {
                                final FileHandle fileCiv5 = Gdx.files.internal("game/civilizations_editor/" + CFG.game.getCiv(nCivID).getCivTag() + "/" + CFG.game.getCiv(nCivID).getCivTag());
                                final Civilization_GameData3 tempCivGameData5 = (Civilization_GameData3)CFG.deserialize(fileCiv5.readBytes());
                                CFG.game.getCiv(nCivID).setR(tempCivGameData5.getR());
                                CFG.game.getCiv(nCivID).setG(tempCivGameData5.getG());
                                CFG.game.getCiv(nCivID).setB(tempCivGameData5.getB());
                            }
                            catch (GdxRuntimeException exd) {
                                try {
                                    final FileHandle fileCiv6 = Gdx.files.local("game/civilizations_editor/" + CFG.game.getCiv(nCivID).getCivTag() + "/" + CFG.game.getCiv(nCivID).getCivTag());
                                    final Civilization_GameData3 tempCivGameData6 = (Civilization_GameData3)CFG.deserialize(fileCiv6.readBytes());
                                    CFG.game.getCiv(nCivID).setR(tempCivGameData6.getR());
                                    CFG.game.getCiv(nCivID).setG(tempCivGameData6.getG());
                                    CFG.game.getCiv(nCivID).setB(tempCivGameData6.getB());
                                }
                                catch (GdxRuntimeException exc) {
                                    try {
                                        final FileHandle fileCiv7 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(nCivID).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(nCivID).getCivTag()));
                                        final Civilization_GameData3 tempCivGameData7 = (Civilization_GameData3)CFG.deserialize(fileCiv7.readBytes());
                                        CFG.game.getCiv(nCivID).setR(tempCivGameData7.getR());
                                        CFG.game.getCiv(nCivID).setG(tempCivGameData7.getG());
                                        CFG.game.getCiv(nCivID).setB(tempCivGameData7.getB());
                                    }
                                    catch (GdxRuntimeException exx) {
                                        try {
                                            final FileHandle fileCiv8 = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(nCivID).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(nCivID).getCivTag()));
                                            final Civilization_GameData3 tempCivGameData8 = (Civilization_GameData3)CFG.deserialize(fileCiv8.readBytes());
                                            CFG.game.getCiv(nCivID).setR(tempCivGameData8.getR());
                                            CFG.game.getCiv(nCivID).setG(tempCivGameData8.getG());
                                            CFG.game.getCiv(nCivID).setB(tempCivGameData8.getB());
                                        }
                                        catch (GdxRuntimeException ex3) {}
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        catch (ClassNotFoundException ex4) {}
        catch (IOException ex5) {}
    }
    
    protected final void drawSampleColors(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int nPalletID, final boolean isActive) {
        try {
            oSB.setColor(this.lSampleColors.get(nPalletID).get(0));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, nHeight);
            for (int i = 1, iSize = this.lSampleColors.get(nPalletID).size(); i < iSize; ++i) {
                oSB.setColor(this.lSampleColors.get(nPalletID).get(i));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + nWidth / iSize * i, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth / iSize, nHeight);
            }
            this.drawSampleColors_BORDER(oSB, nPosX, nPosY, nWidth, nHeight, nPalletID, isActive);
        }
        catch (IndexOutOfBoundsException ex) {}
        catch (NullPointerException ex2) {}
        catch (GdxRuntimeException ex3) {}
        catch (ArithmeticException ex4) {}
    }
    
    protected final void drawSampleColors_Standard(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int nPalletID, final boolean isActive) {
        oSB.setColor(new Color(0.35675678f, 0.0f, 0.28f, 1.0f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, nHeight);
        for (int i = 1; i < 10; ++i) {
            oSB.setColor(new Color(0.032432433f * (10 - i + 1), 0.0f, 0.28f, 1.0f));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + nWidth / 10 * i, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth / 10, nHeight);
        }
        this.drawSampleColors_BORDER(oSB, nPosX, nPosY, nWidth, nHeight, nPalletID, isActive);
    }
    
    protected final void drawSampleColors_BORDER(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int nPalletID, final boolean isActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, isActive ? 0.95f : 0.7f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 4);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight() + nHeight - nHeight / 4, nWidth, nHeight / 4, false, true);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.55f));
        CFG.drawRect(oSB, nPosX, nPosY - 1, nWidth, nHeight);
        oSB.setColor(isActive ? CFG.COLOR_FLAG_FRAME : CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        CFG.drawRect(oSB, nPosX - 1, nPosY - 2, nWidth + 2, nHeight + 2);
        oSB.setColor(Color.WHITE);
    }
    
    protected final String getPalletTag(final int i) {
        return this.lPalletsTags.get(i);
    }
    
    protected final boolean getIsInternal(final int i) {
        return this.isInternal.get(i);
    }
    
    protected final int getNumOfPallets() {
        return this.iNumOfPallets;
    }
    
    protected final int getActivePalletID() {
        return this.iActivePalletID;
    }
    
    protected final void setActivePalletID(final int iActivePalletID) {
        this.iActivePalletID = iActivePalletID;
    }
    
    protected final int getNumOfColorsInPallet(final int i) {
        return this.lColorsInPallet.get(i);
    }
    
    static {
        Pallet_Manager.NUM_OF_COLORS = 500;
    }
}
