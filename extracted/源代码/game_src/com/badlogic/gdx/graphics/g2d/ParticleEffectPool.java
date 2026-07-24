// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.utils.Pool;

public class ParticleEffectPool extends Pool<PooledEffect>
{
    private final ParticleEffect effect;
    
    public ParticleEffectPool(final ParticleEffect effect, final int initialCapacity, final int max) {
        super(initialCapacity, max);
        this.effect = effect;
    }
    
    @Override
    protected PooledEffect newObject() {
        return new PooledEffect(this.effect);
    }
    
    @Override
    public PooledEffect obtain() {
        final PooledEffect effect = super.obtain();
        effect.reset();
        return effect;
    }
    
    public class PooledEffect extends ParticleEffect
    {
        PooledEffect(final ParticleEffect effect) {
            super(effect);
        }
        
        @Override
        public void reset() {
            super.reset();
        }
        
        public void free() {
            ParticleEffectPool.this.free(this);
        }
    }
}
