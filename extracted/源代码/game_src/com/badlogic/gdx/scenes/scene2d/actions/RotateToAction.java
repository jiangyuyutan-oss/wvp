// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.scenes.scene2d.actions;

public class RotateToAction extends TemporalAction
{
    private float start;
    private float end;
    
    @Override
    protected void begin() {
        this.start = this.target.getRotation();
    }
    
    @Override
    protected void update(final float percent) {
        this.target.setRotation(this.start + (this.end - this.start) * percent);
    }
    
    public float getRotation() {
        return this.end;
    }
    
    public void setRotation(final float rotation) {
        this.end = rotation;
    }
}
