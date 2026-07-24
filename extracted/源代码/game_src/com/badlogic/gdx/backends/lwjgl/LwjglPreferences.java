// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import java.io.OutputStream;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.BufferedOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.io.InputStream;
import java.io.Closeable;
import com.badlogic.gdx.utils.StreamUtils;
import java.io.BufferedInputStream;
import com.badlogic.gdx.Files;
import java.io.File;
import com.badlogic.gdx.files.FileHandle;
import java.util.Properties;
import com.badlogic.gdx.Preferences;

public class LwjglPreferences implements Preferences
{
    private final String name;
    private final Properties properties;
    private final FileHandle file;
    
    public LwjglPreferences(final String name, final String directory) {
        this(new LwjglFileHandle(new File(directory, name), Files.FileType.External));
    }
    
    public LwjglPreferences(final FileHandle file) {
        this.properties = new Properties();
        this.name = file.name();
        this.file = file;
        if (!file.exists()) {
            return;
        }
        InputStream in = null;
        try {
            in = new BufferedInputStream(file.read());
            this.properties.loadFromXML(in);
        }
        catch (Throwable t) {
            t.printStackTrace();
        }
        finally {
            StreamUtils.closeQuietly(in);
        }
    }
    
    @Override
    public Preferences putBoolean(final String key, final boolean val) {
        this.properties.put(key, Boolean.toString(val));
        return this;
    }
    
    @Override
    public Preferences putInteger(final String key, final int val) {
        this.properties.put(key, Integer.toString(val));
        return this;
    }
    
    @Override
    public Preferences putLong(final String key, final long val) {
        this.properties.put(key, Long.toString(val));
        return this;
    }
    
    @Override
    public Preferences putFloat(final String key, final float val) {
        this.properties.put(key, Float.toString(val));
        return this;
    }
    
    @Override
    public Preferences putString(final String key, final String val) {
        this.properties.put(key, val);
        return this;
    }
    
    @Override
    public Preferences put(final Map<String, ?> vals) {
        for (final Map.Entry<String, ?> val : vals.entrySet()) {
            if (val.getValue() instanceof Boolean) {
                this.putBoolean(val.getKey(), (boolean)val.getValue());
            }
            if (val.getValue() instanceof Integer) {
                this.putInteger(val.getKey(), (int)val.getValue());
            }
            if (val.getValue() instanceof Long) {
                this.putLong(val.getKey(), (long)val.getValue());
            }
            if (val.getValue() instanceof String) {
                this.putString(val.getKey(), (String)val.getValue());
            }
            if (val.getValue() instanceof Float) {
                this.putFloat(val.getKey(), (float)val.getValue());
            }
        }
        return this;
    }
    
    @Override
    public boolean getBoolean(final String key) {
        return this.getBoolean(key, false);
    }
    
    @Override
    public int getInteger(final String key) {
        return this.getInteger(key, 0);
    }
    
    @Override
    public long getLong(final String key) {
        return this.getLong(key, 0L);
    }
    
    @Override
    public float getFloat(final String key) {
        return this.getFloat(key, 0.0f);
    }
    
    @Override
    public String getString(final String key) {
        return this.getString(key, "");
    }
    
    @Override
    public boolean getBoolean(final String key, final boolean defValue) {
        return Boolean.parseBoolean(this.properties.getProperty(key, Boolean.toString(defValue)));
    }
    
    @Override
    public int getInteger(final String key, final int defValue) {
        return Integer.parseInt(this.properties.getProperty(key, Integer.toString(defValue)));
    }
    
    @Override
    public long getLong(final String key, final long defValue) {
        return Long.parseLong(this.properties.getProperty(key, Long.toString(defValue)));
    }
    
    @Override
    public float getFloat(final String key, final float defValue) {
        return Float.parseFloat(this.properties.getProperty(key, Float.toString(defValue)));
    }
    
    @Override
    public String getString(final String key, final String defValue) {
        return this.properties.getProperty(key, defValue);
    }
    
    @Override
    public Map<String, ?> get() {
        final Map<String, Object> map = new HashMap<String, Object>();
        for (final Map.Entry<Object, Object> val : this.properties.entrySet()) {
            if (val.getValue() instanceof Boolean) {
                map.put(val.getKey(), Boolean.parseBoolean(val.getValue()));
            }
            if (val.getValue() instanceof Integer) {
                map.put(val.getKey(), Integer.parseInt(val.getValue()));
            }
            if (val.getValue() instanceof Long) {
                map.put(val.getKey(), Long.parseLong(val.getValue()));
            }
            if (val.getValue() instanceof String) {
                map.put(val.getKey(), val.getValue());
            }
            if (val.getValue() instanceof Float) {
                map.put(val.getKey(), Float.parseFloat(val.getValue()));
            }
        }
        return map;
    }
    
    @Override
    public boolean contains(final String key) {
        return this.properties.containsKey(key);
    }
    
    @Override
    public void clear() {
        this.properties.clear();
    }
    
    @Override
    public void flush() {
        OutputStream out = null;
        try {
            out = new BufferedOutputStream(this.file.write(false));
            this.properties.storeToXML(out, null);
        }
        catch (Exception ex) {
            throw new GdxRuntimeException("Error writing preferences: " + this.file, ex);
        }
        finally {
            StreamUtils.closeQuietly(out);
        }
    }
    
    @Override
    public void remove(final String key) {
        this.properties.remove(key);
    }
}
