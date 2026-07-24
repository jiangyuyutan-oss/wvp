// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class Map_Continents
{
    private List<String> lName;
    private List<Color> lColor;
    private int iContinentsSize;
    protected static final String OCEAN_CONTINENT_TAG = "1486419009922xximucak";
    private int iOceanContinentID;
    
    protected Map_Continents(final String nTag) {
        this.loadContinents(nTag);
    }
    
    protected final void loadContinents(final String nTag) {
        this.lName = new ArrayList<String>();
        this.lColor = new ArrayList<Color>();
        try {
            final FileHandle file = Gdx.files.internal("map/data/continents/packges/" + nTag);
            final Package_ContinentsData tempPackageContinentGameData = (Package_ContinentsData)CFG.deserialize(file.readBytes());
            for (int i = 0; i < tempPackageContinentGameData.getContinentsTagsSize(); ++i) {
                try {
                    final FileHandle fileContinent = Gdx.files.internal("map/data/continents/packges_data/" + tempPackageContinentGameData.getContinentTag(i));
                    final Continent_GameData tempContinentGameData = (Continent_GameData)CFG.deserialize(fileContinent.readBytes());
                    this.lName.add(CFG.langManager.get(tempContinentGameData.getName()));
                    this.lColor.add(new Color(tempContinentGameData.getR(), tempContinentGameData.getG(), tempContinentGameData.getB(), 0.7f));
                    if (tempPackageContinentGameData.getContinentTag(i).equals("1486419009922xximucak")) {
                        this.iOceanContinentID = i;
                    }
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
            }
        }
        catch (ClassNotFoundException ex3) {}
        catch (IOException ex4) {}
        this.iContinentsSize = this.lName.size();
    }
    
    protected final String getName(final int i) {
        return this.lName.get(i);
    }
    
    protected final Color getColor(final int i) {
        return this.lColor.get(i);
    }
    
    protected final int getContinentsSize() {
        return this.iContinentsSize;
    }
    
    protected final int getOceanContinentID() {
        return this.iOceanContinentID;
    }
}
