// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.maps.tiled.renderers;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.tiled.TiledMap;

public class IsometricStaggeredTiledMapRenderer extends BatchTiledMapRenderer
{
    public IsometricStaggeredTiledMapRenderer(final TiledMap map) {
        super(map);
    }
    
    public IsometricStaggeredTiledMapRenderer(final TiledMap map, final Batch batch) {
        super(map, batch);
    }
    
    public IsometricStaggeredTiledMapRenderer(final TiledMap map, final float unitScale) {
        super(map, unitScale);
    }
    
    public IsometricStaggeredTiledMapRenderer(final TiledMap map, final float unitScale, final Batch batch) {
        super(map, unitScale, batch);
    }
    
    @Override
    public void renderTileLayer(final TiledMapTileLayer layer) {
        final Color batchColor = this.batch.getColor();
        final float color = Color.toFloatBits(batchColor.r, batchColor.g, batchColor.b, batchColor.a * layer.getOpacity());
        final int layerWidth = layer.getWidth();
        final int layerHeight = layer.getHeight();
        final float layerTileWidth = layer.getTileWidth() * this.unitScale;
        final float layerTileHeight = layer.getTileHeight() * this.unitScale;
        final float layerTileWidth2 = layerTileWidth * 0.5f;
        final float layerTileHeight2 = layerTileHeight * 0.5f;
        final int minX = Math.max(0, (int)((this.viewBounds.x - layerTileWidth2) / layerTileWidth));
        final int maxX = Math.min(layerWidth, (int)((this.viewBounds.x + this.viewBounds.width + layerTileWidth + layerTileWidth2) / layerTileWidth));
        final int minY = Math.max(0, (int)((this.viewBounds.y - layerTileHeight) / layerTileHeight));
        final int maxY = Math.min(layerHeight, (int)((this.viewBounds.y + this.viewBounds.height + layerTileHeight) / layerTileHeight2));
        for (int y = maxY - 1; y >= minY; --y) {
            final float offsetX = (y % 2 == 1) ? layerTileWidth2 : 0.0f;
            for (int x = maxX - 1; x >= minX; --x) {
                final TiledMapTileLayer.Cell cell = layer.getCell(x, y);
                if (cell != null) {
                    final TiledMapTile tile = cell.getTile();
                    if (tile != null) {
                        final boolean flipX = cell.getFlipHorizontally();
                        final boolean flipY = cell.getFlipVertically();
                        final int rotations = cell.getRotation();
                        final TextureRegion region = tile.getTextureRegion();
                        final float x2 = x * layerTileWidth - offsetX + tile.getOffsetX() * this.unitScale;
                        final float y2 = y * layerTileHeight2 + tile.getOffsetY() * this.unitScale;
                        final float x3 = x2 + region.getRegionWidth() * this.unitScale;
                        final float y3 = y2 + region.getRegionHeight() * this.unitScale;
                        final float u1 = region.getU();
                        final float v1 = region.getV2();
                        final float u2 = region.getU2();
                        final float v2 = region.getV();
                        this.vertices[0] = x2;
                        this.vertices[1] = y2;
                        this.vertices[2] = color;
                        this.vertices[3] = u1;
                        this.vertices[4] = v1;
                        this.vertices[5] = x2;
                        this.vertices[6] = y3;
                        this.vertices[7] = color;
                        this.vertices[8] = u1;
                        this.vertices[9] = v2;
                        this.vertices[10] = x3;
                        this.vertices[11] = y3;
                        this.vertices[12] = color;
                        this.vertices[13] = u2;
                        this.vertices[14] = v2;
                        this.vertices[15] = x3;
                        this.vertices[16] = y2;
                        this.vertices[17] = color;
                        this.vertices[18] = u2;
                        this.vertices[19] = v1;
                        if (flipX) {
                            float temp = this.vertices[3];
                            this.vertices[3] = this.vertices[13];
                            this.vertices[13] = temp;
                            temp = this.vertices[8];
                            this.vertices[8] = this.vertices[18];
                            this.vertices[18] = temp;
                        }
                        if (flipY) {
                            float temp = this.vertices[4];
                            this.vertices[4] = this.vertices[14];
                            this.vertices[14] = temp;
                            temp = this.vertices[9];
                            this.vertices[9] = this.vertices[19];
                            this.vertices[19] = temp;
                        }
                        if (rotations != 0) {
                            switch (rotations) {
                                case 1: {
                                    final float tempV = this.vertices[4];
                                    this.vertices[4] = this.vertices[9];
                                    this.vertices[9] = this.vertices[14];
                                    this.vertices[14] = this.vertices[19];
                                    this.vertices[19] = tempV;
                                    final float tempU = this.vertices[3];
                                    this.vertices[3] = this.vertices[8];
                                    this.vertices[8] = this.vertices[13];
                                    this.vertices[13] = this.vertices[18];
                                    this.vertices[18] = tempU;
                                    break;
                                }
                                case 2: {
                                    float tempU2 = this.vertices[3];
                                    this.vertices[3] = this.vertices[13];
                                    this.vertices[13] = tempU2;
                                    tempU2 = this.vertices[8];
                                    this.vertices[8] = this.vertices[18];
                                    this.vertices[18] = tempU2;
                                    float tempV2 = this.vertices[4];
                                    this.vertices[4] = this.vertices[14];
                                    this.vertices[14] = tempV2;
                                    tempV2 = this.vertices[9];
                                    this.vertices[9] = this.vertices[19];
                                    this.vertices[19] = tempV2;
                                    break;
                                }
                                case 3: {
                                    final float tempV = this.vertices[4];
                                    this.vertices[4] = this.vertices[19];
                                    this.vertices[19] = this.vertices[14];
                                    this.vertices[14] = this.vertices[9];
                                    this.vertices[9] = tempV;
                                    final float tempU = this.vertices[3];
                                    this.vertices[3] = this.vertices[18];
                                    this.vertices[18] = this.vertices[13];
                                    this.vertices[13] = this.vertices[8];
                                    this.vertices[8] = tempU;
                                    break;
                                }
                            }
                        }
                        this.batch.draw(region.getTexture(), this.vertices, 0, 20);
                    }
                }
            }
        }
    }
}
