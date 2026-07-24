// 
// Decompiled by Procyon v0.6-prerelease
// 

package org.lwjgl.opengl;

final class GlobalLock
{
    static final Object lock;
    
    static {
        lock = new Object();
    }
}
