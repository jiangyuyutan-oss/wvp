// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;
import java.util.Iterator;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.ArrayList;
import java.util.List;

class Game_Cities
{
    protected final List<City> loadCities() {
        final List<City> nCities = new ArrayList<City>();
        Config citiesData = new Config();
        try {
            citiesData = this.readCities("cities.json");
            for (final Object e : citiesData.cities) {
                final GameCity oCityData = (GameCity)e;
                nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city));
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        try {
            citiesData = this.readCities("cities_1.json");
            for (final Object e : citiesData.cities) {
                final GameCity oCityData = (GameCity)e;
                nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city2));
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        try {
            citiesData = this.readCities("cities_2.json");
            for (final Object e : citiesData.cities) {
                final GameCity oCityData = (GameCity)e;
                nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city3));
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        try {
            citiesData = this.readCities("cities_3.json");
            for (final Object e : citiesData.cities) {
                final GameCity oCityData = (GameCity)e;
                nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city4));
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        try {
            citiesData = this.readCities("cities_4.json");
            for (final Object e : citiesData.cities) {
                final GameCity oCityData = (GameCity)e;
                nCities.add(new City(oCityData.Name, oCityData.x, oCityData.y, Images.city5));
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        return nCities;
    }
    
    private final Config readCities(final String nFileName) {
        final Json json = new Json();
        json.setElementType(Config.class, "cities", GameCity.class);
        return json.fromJson(Config.class, Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "cities/" + nFileName).reader("UTF8"));
    }
    
    protected static class Config
    {
        private ArrayList cities;
        private String name;
    }
    
    protected static class GameCity
    {
        protected String Name;
        protected int x;
        protected int y;
    }
}
