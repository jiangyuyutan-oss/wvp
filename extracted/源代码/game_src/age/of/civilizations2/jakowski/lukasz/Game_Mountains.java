// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.Gdx;
import java.util.Iterator;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;

class Game_Mountains
{
    protected final List<Mountain> loadMountains() {
        final List<Mountain> nMountains = new ArrayList<Mountain>();
        Config mountainsData = new Config();
        try {
            mountainsData = this.readMountains("mountains.json");
            for (final Object e : mountainsData.mountains) {
                final GameCity oMountainData = (GameCity)e;
                nMountains.add(new Mountain(oMountainData.Name, oMountainData.Elevation, oMountainData.x, oMountainData.y));
            }
        }
        catch (GdxRuntimeException ex) {}
        return nMountains;
    }
    
    private final Config readMountains(final String nFileName) {
        final FileHandle handle = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "cities/" + nFileName);
        final String fileContent = handle.readString();
        final Json json = new Json();
        json.setElementType(Config.class, "mountains", GameCity.class);
        return json.fromJson(Config.class, fileContent);
    }
    
    protected static class Config
    {
        private ArrayList mountains;
        private String name;
    }
    
    protected static class GameCity
    {
        protected String Name;
        protected int Elevation;
        protected int x;
        protected int y;
    }
}
