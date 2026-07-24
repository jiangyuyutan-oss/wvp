// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import com.badlogic.gdx.ApplicationLogger;

public class LwjglApplicationLogger implements ApplicationLogger
{
    @Override
    public void log(final String tag, final String message) {
        System.out.println(tag + ": " + message);
    }
    
    @Override
    public void log(final String tag, final String message, final Throwable exception) {
        System.out.println(tag + ": " + message);
        exception.printStackTrace(System.out);
    }
    
    @Override
    public void error(final String tag, final String message) {
        System.err.println(tag + ": " + message);
    }
    
    @Override
    public void error(final String tag, final String message, final Throwable exception) {
        System.err.println(tag + ": " + message);
        exception.printStackTrace(System.err);
    }
    
    @Override
    public void debug(final String tag, final String message) {
        System.out.println(tag + ": " + message);
    }
    
    @Override
    public void debug(final String tag, final String message, final Throwable exception) {
        System.out.println(tag + ": " + message);
        exception.printStackTrace(System.out);
    }
}
