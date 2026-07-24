// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g3d.model.data;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.graphics.Color;

public class ModelMaterial
{
    public String id;
    public MaterialType type;
    public Color ambient;
    public Color diffuse;
    public Color specular;
    public Color emissive;
    public Color reflection;
    public float shininess;
    public float opacity;
    public Array<ModelTexture> textures;
    
    public ModelMaterial() {
        this.opacity = 1.0f;
    }
    
    public enum MaterialType
    {
        Lambert, 
        Phong;
    }
}
