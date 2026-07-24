// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.maps;

public class MapLayer
{
    private String name;
    private float opacity;
    private boolean visible;
    private MapObjects objects;
    private MapProperties properties;
    
    public MapLayer() {
        this.name = "";
        this.opacity = 1.0f;
        this.visible = true;
        this.objects = new MapObjects();
        this.properties = new MapProperties();
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public float getOpacity() {
        return this.opacity;
    }
    
    public void setOpacity(final float opacity) {
        this.opacity = opacity;
    }
    
    public MapObjects getObjects() {
        return this.objects;
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    public void setVisible(final boolean visible) {
        this.visible = visible;
    }
    
    public MapProperties getProperties() {
        return this.properties;
    }
}
