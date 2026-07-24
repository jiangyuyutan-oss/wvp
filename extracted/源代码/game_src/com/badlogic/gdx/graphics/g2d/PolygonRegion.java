// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d;

public class PolygonRegion
{
    final float[] textureCoords;
    final float[] vertices;
    final short[] triangles;
    final TextureRegion region;
    
    public PolygonRegion(final TextureRegion region, final float[] vertices, final short[] triangles) {
        this.region = region;
        this.vertices = vertices;
        this.triangles = triangles;
        final float[] textureCoords2 = new float[vertices.length];
        this.textureCoords = textureCoords2;
        final float[] textureCoords = textureCoords2;
        final float u = region.u;
        final float v = region.v;
        final float uvWidth = region.u2 - u;
        final float uvHeight = region.v2 - v;
        final int width = region.regionWidth;
        for (int height = region.regionHeight, i = 0, n = vertices.length; i < n; ++i, textureCoords[i] = v + uvHeight * (1.0f - vertices[i] / height), ++i) {
            textureCoords[i] = u + uvWidth * (vertices[i] / width);
        }
    }
    
    public float[] getVertices() {
        return this.vertices;
    }
    
    public short[] getTriangles() {
        return this.triangles;
    }
    
    public float[] getTextureCoords() {
        return this.textureCoords;
    }
    
    public TextureRegion getRegion() {
        return this.region;
    }
}
