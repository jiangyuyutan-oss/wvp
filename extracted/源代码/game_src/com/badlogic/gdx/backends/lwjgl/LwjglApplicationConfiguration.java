// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import java.util.ArrayList;
import java.awt.DisplayMode;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.graphics.Color;

public class LwjglApplicationConfiguration
{
    public static boolean disableAudio;
    public boolean useGL30;
    public int gles30ContextMajorVersion;
    public int gles30ContextMinorVersion;
    public int r;
    public int g;
    public int b;
    public int a;
    public int depth;
    public int stencil;
    public int samples;
    public int width;
    public int height;
    public int x;
    public int y;
    public boolean fullscreen;
    public int overrideDensity;
    public boolean vSyncEnabled;
    public String title;
    public boolean forceExit;
    public boolean resizable;
    public int audioDeviceSimultaneousSources;
    public int audioDeviceBufferSize;
    public int audioDeviceBufferCount;
    public Color initialBackgroundColor;
    public int foregroundFPS;
    public int backgroundFPS;
    public boolean allowSoftwareMode;
    public String preferencesDirectory;
    public Files.FileType preferencesFileType;
    public LwjglGraphics.SetDisplayModeCallback setDisplayModeCallback;
    public boolean useHDPI;
    Array<String> iconPaths;
    Array<Files.FileType> iconFileTypes;
    
    public LwjglApplicationConfiguration() {
        this.useGL30 = false;
        this.gles30ContextMajorVersion = 3;
        this.gles30ContextMinorVersion = 2;
        this.r = 8;
        this.g = 8;
        this.b = 8;
        this.a = 8;
        this.depth = 16;
        this.stencil = 0;
        this.samples = 0;
        this.width = 640;
        this.height = 480;
        this.x = -1;
        this.y = -1;
        this.fullscreen = false;
        this.overrideDensity = -1;
        this.vSyncEnabled = true;
        this.forceExit = true;
        this.resizable = true;
        this.audioDeviceSimultaneousSources = 16;
        this.audioDeviceBufferSize = 512;
        this.audioDeviceBufferCount = 9;
        this.initialBackgroundColor = Color.BLACK;
        this.foregroundFPS = 60;
        this.backgroundFPS = 60;
        this.allowSoftwareMode = false;
        this.preferencesDirectory = ".prefs/";
        this.preferencesFileType = Files.FileType.External;
        this.useHDPI = false;
        this.iconPaths = new Array<String>();
        this.iconFileTypes = new Array<Files.FileType>();
    }
    
    public void addIcon(final String path, final Files.FileType fileType) {
        this.iconPaths.add(path);
        this.iconFileTypes.add(fileType);
    }
    
    public void setFromDisplayMode(final Graphics.DisplayMode mode) {
        this.width = mode.width;
        this.height = mode.height;
        if (mode.bitsPerPixel == 16) {
            this.r = 5;
            this.g = 6;
            this.b = 5;
            this.a = 0;
        }
        if (mode.bitsPerPixel == 24) {
            this.r = 8;
            this.g = 8;
            this.b = 8;
            this.a = 0;
        }
        if (mode.bitsPerPixel == 32) {
            this.r = 8;
            this.g = 8;
            this.b = 8;
            this.a = 8;
        }
        this.fullscreen = true;
    }
    
    public static Graphics.DisplayMode getDesktopDisplayMode() {
        final GraphicsEnvironment genv = GraphicsEnvironment.getLocalGraphicsEnvironment();
        final GraphicsDevice device = genv.getDefaultScreenDevice();
        final DisplayMode mode = device.getDisplayMode();
        return new LwjglApplicationConfigurationDisplayMode(mode.getWidth(), mode.getHeight(), mode.getRefreshRate(), mode.getBitDepth());
    }
    
    public static Graphics.DisplayMode[] getDisplayModes() {
        final GraphicsEnvironment genv = GraphicsEnvironment.getLocalGraphicsEnvironment();
        final GraphicsDevice device = genv.getDefaultScreenDevice();
        final DisplayMode desktopMode = device.getDisplayMode();
        final DisplayMode[] displayModes = device.getDisplayModes();
        final ArrayList<Graphics.DisplayMode> modes = new ArrayList<Graphics.DisplayMode>();
        final int idx = 0;
        for (final DisplayMode mode : displayModes) {
            boolean duplicate = false;
            for (int i = 0; i < modes.size(); ++i) {
                if (modes.get(i).width == mode.getWidth() && modes.get(i).height == mode.getHeight() && modes.get(i).bitsPerPixel == mode.getBitDepth()) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                if (mode.getBitDepth() == desktopMode.getBitDepth()) {
                    modes.add(new LwjglApplicationConfigurationDisplayMode(mode.getWidth(), mode.getHeight(), mode.getRefreshRate(), mode.getBitDepth()));
                }
            }
        }
        return modes.toArray(new Graphics.DisplayMode[modes.size()]);
    }
    
    protected static class LwjglApplicationConfigurationDisplayMode extends Graphics.DisplayMode
    {
        protected LwjglApplicationConfigurationDisplayMode(final int width, final int height, final int refreshRate, final int bitsPerPixel) {
            super(width, height, refreshRate, bitsPerPixel);
        }
    }
}
