// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.OutputStream;
import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class TerrainTypesManager
{
    private List<String> lNames;
    private List<String> lTerrainTags;
    private List<Color> lColors;
    private List<Image> lTerrainIcons;
    private List<Float> lDefense;
    private List<Float> lMilitaryUpkeep;
    private List<Float> lPopulationGrowth;
    private List<Float> lEconomyGrowth;
    private List<Float> lBuildCost;
    private List<Float> lMovementCost;
    private List<Float> lBaseDevelopment;
    private List<Integer> lBaseProvinceValue;
    private int iTerrainTypesSize;
    
    protected TerrainTypesManager() {
        this.loadTerrainTypes();
    }
    
    protected final void loadTerrainTypes() {
        if (this.lTerrainIcons != null) {
            final int i = 0;
            while (i < this.lTerrainIcons.size()) {
                this.lTerrainIcons.get(i).getTexture().dispose();
                this.lTerrainIcons.remove(i);
            }
        }
        this.lNames = new ArrayList<String>();
        this.lTerrainTags = new ArrayList<String>();
        this.lTerrainIcons = new ArrayList<Image>();
        this.lColors = new ArrayList<Color>();
        this.lDefense = new ArrayList<Float>();
        this.lMilitaryUpkeep = new ArrayList<Float>();
        this.lPopulationGrowth = new ArrayList<Float>();
        this.lEconomyGrowth = new ArrayList<Float>();
        this.lBuildCost = new ArrayList<Float>();
        this.lMovementCost = new ArrayList<Float>();
        this.lBaseDevelopment = new ArrayList<Float>();
        this.lBaseProvinceValue = new ArrayList<Integer>();
        try {
            final FileHandle tempFileT = Gdx.files.internal("game/terrain_types/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            final String[] tagsSPLITED = tempT.split(";");
            this.iTerrainTypesSize = tagsSPLITED.length;
            this.addSea();
            for (int j = 0; j < this.iTerrainTypesSize; ++j) {
                final FileHandle fileData = Gdx.files.internal("game/terrain_types/" + tagsSPLITED[j]);
                try {
                    final Terrain_GameData3 tempData = (Terrain_GameData3)CFG.deserialize(fileData.readBytes());
                    this.lNames.add(CFG.langManager.get(tempData.getName()));
                    this.lTerrainTags.add(tagsSPLITED[j]);
                    this.lColors.add(new Color(tempData.getColor().getR(), tempData.getColor().getG(), tempData.getColor().getB(), 0.55f));
                    this.lDefense.add(tempData.getDefensiveModifier());
                    this.lMilitaryUpkeep.add(tempData.getMilitaryUpkeepModifier());
                    this.lPopulationGrowth.add(tempData.getPopulationGrowthModifier());
                    this.lEconomyGrowth.add(tempData.getEconomyGrowthModifier());
                    this.lBuildCost.add(tempData.getBuildCostModifier());
                    this.lMovementCost.add(tempData.getMovementCost());
                    this.lBaseDevelopment.add(tempData.getBaseDevelopmentLevel());
                    this.lBaseProvinceValue.add(tempData.getBaseProvinceValue());
                    try {
                        this.lTerrainIcons.add(new Image(new Texture(Gdx.files.internal("UI/" + CFG.getRescouresPath() + "terrain/" + tempData.getIconName() + ".png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear));
                    }
                    catch (GdxRuntimeException ex) {
                        this.lTerrainIcons.add(new Image(new Texture(Gdx.files.internal("UI/" + CFG.getRescouresPath() + "terrain/" + "notfound.png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear));
                    }
                }
                catch (ClassNotFoundException ex2) {}
                catch (IOException ex3) {}
            }
        }
        catch (GdxRuntimeException ex4) {}
        this.iTerrainTypesSize = this.lNames.size();
    }
    
    private final void addSea() {
        this.lNames.add(CFG.langManager.get("Sea"));
        this.lTerrainTags.add("");
        this.lColors.add(new Color(1.0f, 1.0f, 1.0f, 0.0f));
        this.lDefense.add(0.0f);
        this.lMilitaryUpkeep.add(0.08f);
        this.lPopulationGrowth.add(0.0f);
        this.lEconomyGrowth.add(0.0f);
        this.lBuildCost.add(0.0f);
        this.lMovementCost.add(0.0f);
        this.lBaseDevelopment.add(0.0f);
        this.lBaseProvinceValue.add(0);
        try {
            this.lTerrainIcons.add(new Image(new Texture(Gdx.files.internal("UI/" + CFG.getRescouresPath() + "terrain/" + "sea.png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear));
        }
        catch (GdxRuntimeException ex) {
            this.lTerrainIcons.add(new Image(new Texture(Gdx.files.internal("UI/" + CFG.getRescouresPath() + "terrain/" + "notfound.png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear));
        }
    }
    
    protected final int getTerrainTypeID(final String sTag) {
        for (int i = 1; i < this.iTerrainTypesSize; ++i) {
            if (this.getTag(i).equals(sTag)) {
                return i;
            }
        }
        return 1;
    }
    
    protected final void saveTerrainData() {
        final OutputStream os = null;
        try {
            final FileHandle fileData = Gdx.files.local("game/terrain_types/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            fileData.writeBytes(CFG.serialize(CFG.editorTerrain_Data2), false);
            try {
                final FileHandle file = Gdx.files.internal("game/terrain_types/Age_of_Civilizations");
                final String tempTags = file.readString();
                if (tempTags.indexOf(CFG.EDITOR_ACTIVE_GAMEDATA_TAG) < 0) {
                    final FileHandle fileSave = Gdx.files.local("game/terrain_types/Age_of_Civilizations");
                    fileSave.writeString(tempTags + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
                }
            }
            catch (GdxRuntimeException ex) {
                final FileHandle fileSave2 = Gdx.files.local("game/terrain_types/Age_of_Civilizations");
                fileSave2.writeString(CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
            }
        }
        catch (IOException ex2) {}
        finally {
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex3) {}
            }
        }
    }
    
    protected final String getName(final int i) {
        return this.lNames.get(i);
    }
    
    protected final String getTag(final int i) {
        return this.lTerrainTags.get(i);
    }
    
    protected final Color getColor(final int i) {
        return this.lColors.get(i);
    }
    
    protected final Image getIcon(final int i) {
        return this.lTerrainIcons.get(i);
    }
    
    protected final int getTerrainsSize() {
        return this.iTerrainTypesSize;
    }
    
    protected final float getDefense(final int i) {
        return this.lDefense.get(i);
    }
    
    protected final float getMilitaryUpkeep(final int i) {
        return this.lMilitaryUpkeep.get(i);
    }
    
    protected final float getPopulationGrowth(final int i) {
        return this.lPopulationGrowth.get(i);
    }
    
    protected final float getEconomyGrowth(final int i) {
        return this.lEconomyGrowth.get(i);
    }
    
    protected final float getBuildCost(final int i) {
        return this.lBuildCost.get(i);
    }
    
    protected final float getMovementCost(final int i) {
        return this.lMovementCost.get(i);
    }
    
    protected final float getBaseDevelopmentModifier(final int i) {
        return this.lBaseDevelopment.get(i);
    }
    
    protected final int getBaseProvinceValue(final int i) {
        return this.lBaseProvinceValue.get(i);
    }
}
