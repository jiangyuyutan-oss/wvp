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

class Game_Wonders
{
    protected final List<age.of.civilizations2.jakowski.lukasz.Wonder> loadWonders() {
        final List<age.of.civilizations2.jakowski.lukasz.Wonder> nMountains = new ArrayList<age.of.civilizations2.jakowski.lukasz.Wonder>();
        Config mountainsData = new Config();
        try {
            mountainsData = this.readWonders();
            for (final Object e : mountainsData.wonders) {
                final Wonder oMountainData = (Wonder)e;
                nMountains.add(new age.of.civilizations2.jakowski.lukasz.Wonder(oMountainData.Name, oMountainData.Image, oMountainData.x, oMountainData.y, oMountainData.SinceYear, oMountainData.UntilYear, oMountainData.Wiki));
            }
        }
        catch (GdxRuntimeException ex) {}
        return nMountains;
    }
    
    private final Config readWonders() {
        final FileHandle handle = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "wonders/" + "wonders.json");
        final String fileContent = handle.readString();
        final Json json = new Json();
        json.setElementType(Config.class, "wonders", Wonder.class);
        return json.fromJson(Config.class, fileContent);
    }
    
    protected static class Config
    {
        private ArrayList wonders;
        private String name;
    }
    
    protected static class Wonder
    {
        protected String Name;
        protected int x;
        protected int y;
        protected int SinceYear;
        protected int UntilYear;
        protected String Image;
        protected String Wiki;
    }
}
