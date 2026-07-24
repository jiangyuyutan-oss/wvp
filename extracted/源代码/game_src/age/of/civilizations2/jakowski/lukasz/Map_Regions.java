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

class Map_Regions
{
    private List<String> lName;
    private List<Color> lColor;
    private int iRegionsSize;
    
    protected Map_Regions(final String nTag) {
        this.loadRegions(nTag);
    }
    
    protected final void loadRegions(final String nTag) {
        this.lName = new ArrayList<String>();
        this.lColor = new ArrayList<Color>();
        try {
            final FileHandle file = Gdx.files.internal("map/data/regions/packges/" + nTag);
            final Package_RegionsData tempPackageRegionGameData = (Package_RegionsData)CFG.deserialize(file.readBytes());
            for (int i = 0; i < tempPackageRegionGameData.getRegionsTagsSize(); ++i) {
                try {
                    final FileHandle fileRegion = Gdx.files.internal("map/data/regions/packges_data/" + tempPackageRegionGameData.getRegionTag(i));
                    final Region_GameData tempregionGameData = (Region_GameData)CFG.deserialize(fileRegion.readBytes());
                    this.lName.add(CFG.langManager.get(tempregionGameData.getName()));
                    this.lColor.add(new Color(tempregionGameData.getR(), tempregionGameData.getG(), tempregionGameData.getB(), 0.45f));
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
            }
        }
        catch (ClassNotFoundException ex3) {}
        catch (IOException ex4) {}
        this.iRegionsSize = this.lName.size();
    }
    
    protected final String getName(final int i) {
        return this.lName.get(i);
    }
    
    protected final Color getColor(final int i) {
        return this.lColor.get(i);
    }
    
    protected final int getRegionsSize() {
        return this.iRegionsSize;
    }
}
