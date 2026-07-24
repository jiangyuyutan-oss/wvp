// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.math;

public final class WindowedMean
{
    float[] values;
    int added_values;
    int last_value;
    float mean;
    boolean dirty;
    
    public WindowedMean(final int window_size) {
        this.added_values = 0;
        this.mean = 0.0f;
        this.dirty = true;
        this.values = new float[window_size];
    }
    
    public boolean hasEnoughData() {
        return this.added_values >= this.values.length;
    }
    
    public void clear() {
        this.added_values = 0;
        this.last_value = 0;
        for (int i = 0; i < this.values.length; ++i) {
            this.values[i] = 0.0f;
        }
        this.dirty = true;
    }
    
    public void addValue(final float value) {
        if (this.added_values < this.values.length) {
            ++this.added_values;
        }
        this.values[this.last_value++] = value;
        if (this.last_value > this.values.length - 1) {
            this.last_value = 0;
        }
        this.dirty = true;
    }
    
    public float getMean() {
        if (this.hasEnoughData()) {
            if (this.dirty) {
                float mean = 0.0f;
                for (int i = 0; i < this.values.length; ++i) {
                    mean += this.values[i];
                }
                this.mean = mean / this.values.length;
                this.dirty = false;
            }
            return this.mean;
        }
        return 0.0f;
    }
    
    public float getOldest() {
        return (this.last_value == this.values.length - 1) ? this.values[0] : this.values[this.last_value + 1];
    }
    
    public float getLatest() {
        return this.values[(this.last_value - 1 == -1) ? (this.values.length - 1) : (this.last_value - 1)];
    }
    
    public float standardDeviation() {
        if (!this.hasEnoughData()) {
            return 0.0f;
        }
        final float mean = this.getMean();
        float sum = 0.0f;
        for (int i = 0; i < this.values.length; ++i) {
            sum += (this.values[i] - mean) * (this.values[i] - mean);
        }
        return (float)Math.sqrt(sum / this.values.length);
    }
    
    public int getWindowSize() {
        return this.values.length;
    }
}
