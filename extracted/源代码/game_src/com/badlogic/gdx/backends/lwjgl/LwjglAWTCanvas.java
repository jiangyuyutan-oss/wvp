// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import java.awt.Rectangle;
import java.awt.event.PaintEvent;
import com.badlogic.gdx.utils.Clipboard;
import java.util.Iterator;
import java.awt.Frame;
import java.awt.Component;
import javax.swing.SwingUtilities;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Audio;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.AWTEvent;
import java.awt.Toolkit;
import java.awt.EventQueue;
import org.lwjgl.opengl.Drawable;
import java.awt.GraphicsDevice;
import java.awt.Dimension;
import org.lwjgl.opengl.PixelFormat;
import java.awt.GraphicsEnvironment;
import java.util.HashMap;
import com.badlogic.gdx.Preferences;
import java.util.Map;
import java.awt.Cursor;
import com.badlogic.gdx.ApplicationLogger;
import com.badlogic.gdx.LifecycleListener;
import com.badlogic.gdx.utils.Array;
import org.lwjgl.opengl.AWTGLCanvas;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.lwjgl.audio.OpenALAudio;
import com.badlogic.gdx.Application;

public class LwjglAWTCanvas implements Application
{
    static int instanceCount;
    LwjglGraphics graphics;
    OpenALAudio audio;
    LwjglFiles files;
    LwjglAWTInput input;
    LwjglNet net;
    final ApplicationListener listener;
    AWTGLCanvas canvas;
    final Array<Runnable> runnables;
    final Array<Runnable> executedRunnables;
    final Array<LifecycleListener> lifecycleListeners;
    boolean running;
    int lastWidth;
    int lastHeight;
    int logLevel;
    ApplicationLogger applicationLogger;
    final String logTag = "LwjglAWTCanvas";
    Cursor cursor;
    Map<String, Preferences> preferences;
    
    public LwjglAWTCanvas(final ApplicationListener listener) {
        this(listener, null, null);
    }
    
    public LwjglAWTCanvas(final ApplicationListener listener, final LwjglAWTCanvas sharedContextCanvas) {
        this(listener, null, sharedContextCanvas);
    }
    
    public LwjglAWTCanvas(final ApplicationListener listener, final LwjglApplicationConfiguration config) {
        this(listener, config, null);
    }
    
    public LwjglAWTCanvas(final ApplicationListener listener, LwjglApplicationConfiguration config, final LwjglAWTCanvas sharedContextCanvas) {
        this.runnables = new Array<Runnable>();
        this.executedRunnables = new Array<Runnable>();
        this.lifecycleListeners = new Array<LifecycleListener>();
        this.running = true;
        this.logLevel = 2;
        this.preferences = new HashMap<String, Preferences>();
        this.listener = listener;
        if (config == null) {
            config = new LwjglApplicationConfiguration();
        }
        LwjglNativesLoader.load();
        this.setApplicationLogger(new LwjglApplicationLogger());
        ++LwjglAWTCanvas.instanceCount;
        final AWTGLCanvas sharedDrawable = (sharedContextCanvas != null) ? sharedContextCanvas.canvas : null;
        try {
            this.canvas = new AWTGLCanvas(GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice(), new PixelFormat(), sharedDrawable) {
                private final Dimension minSize = new Dimension(0, 0);
                private final NonSystemPaint nonSystemPaint = new NonSystemPaint(this);
                
                @Override
                public Dimension getMinimumSize() {
                    return this.minSize;
                }
                
                public void initGL() {
                    LwjglAWTCanvas.this.create();
                }
                
                public void paintGL() {
                    try {
                        final boolean systemPaint = !(EventQueue.getCurrentEvent() instanceof NonSystemPaint);
                        LwjglAWTCanvas.this.render(systemPaint);
                        Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(this.nonSystemPaint);
                    }
                    catch (Throwable ex) {
                        LwjglAWTCanvas.this.exception(ex);
                    }
                }
            };
        }
        catch (Throwable ex) {
            this.exception(ex);
            return;
        }
        this.canvas.setBackground(new Color(config.initialBackgroundColor.r, config.initialBackgroundColor.g, config.initialBackgroundColor.b, config.initialBackgroundColor.a));
        this.graphics = new LwjglGraphics(this.canvas, config) {
            @Override
            public void setTitle(final String title) {
                super.setTitle(title);
                LwjglAWTCanvas.this.setTitle(title);
            }
            
            @Override
            public boolean setWindowedMode(final int width, final int height) {
                if (!super.setWindowedMode(width, height)) {
                    return false;
                }
                LwjglAWTCanvas.this.setDisplayMode(width, height);
                return true;
            }
            
            @Override
            public boolean setFullscreenMode(final Graphics.DisplayMode displayMode) {
                if (!super.setFullscreenMode(displayMode)) {
                    return false;
                }
                LwjglAWTCanvas.this.setDisplayMode(displayMode.width, displayMode.height);
                return true;
            }
            
            @Override
            public boolean shouldRender() {
                synchronized (this) {
                    final boolean rq = this.requestRendering;
                    this.requestRendering = false;
                    return rq || this.isContinuous;
                }
            }
        };
        if (!LwjglApplicationConfiguration.disableAudio && Gdx.audio == null) {
            this.audio = new OpenALAudio();
        }
        if (Gdx.files == null) {
            this.files = new LwjglFiles();
        }
        if (Gdx.net == null) {
            this.net = new LwjglNet();
        }
        this.input = new LwjglAWTInput(this);
        this.setGlobals();
    }
    
    protected void setDisplayMode(final int width, final int height) {
    }
    
    protected void setTitle(final String title) {
    }
    
    @Override
    public ApplicationListener getApplicationListener() {
        return this.listener;
    }
    
    public Canvas getCanvas() {
        return this.canvas;
    }
    
    @Override
    public Audio getAudio() {
        return Gdx.audio;
    }
    
    @Override
    public Files getFiles() {
        return this.files;
    }
    
    @Override
    public Graphics getGraphics() {
        return this.graphics;
    }
    
    @Override
    public Input getInput() {
        return this.input;
    }
    
    @Override
    public Net getNet() {
        return this.net;
    }
    
    @Override
    public ApplicationType getType() {
        return ApplicationType.Desktop;
    }
    
    @Override
    public int getVersion() {
        return 0;
    }
    
    void setGlobals() {
        Gdx.app = this;
        if (this.audio != null) {
            Gdx.audio = this.audio;
        }
        if (this.files != null) {
            Gdx.files = this.files;
        }
        if (this.net != null) {
            Gdx.net = this.net;
        }
        Gdx.graphics = this.graphics;
        Gdx.input = this.input;
    }
    
    void create() {
        try {
            this.setGlobals();
            this.graphics.initiateGL();
            this.canvas.setVSyncEnabled(this.graphics.config.vSyncEnabled);
            this.listener.create();
            this.lastWidth = Math.max(1, this.graphics.getWidth());
            this.lastHeight = Math.max(1, this.graphics.getHeight());
            this.listener.resize(this.lastWidth, this.lastHeight);
            this.start();
        }
        catch (Throwable ex) {
            this.stopped();
            this.exception(ex);
        }
    }
    
    void render(boolean shouldRender) throws LWJGLException {
        if (!this.running) {
            return;
        }
        this.setGlobals();
        this.canvas.setCursor(this.cursor);
        final int width = Math.max(1, this.graphics.getWidth());
        final int height = Math.max(1, this.graphics.getHeight());
        if (this.lastWidth != width || this.lastHeight != height) {
            this.lastWidth = width;
            this.lastHeight = height;
            Gdx.gl.glViewport(0, 0, this.lastWidth, this.lastHeight);
            this.resize(width, height);
            this.listener.resize(width, height);
            shouldRender = true;
        }
        if (this.executeRunnables()) {
            shouldRender = true;
        }
        if (!this.running) {
            return;
        }
        shouldRender |= this.graphics.shouldRender();
        this.input.processEvents();
        if (this.audio != null) {
            this.audio.update();
        }
        if (shouldRender) {
            this.graphics.updateTime();
            final LwjglGraphics graphics = this.graphics;
            ++graphics.frameId;
            this.listener.render();
            this.canvas.swapBuffers();
        }
        Display.sync(this.getFrameRate() * LwjglAWTCanvas.instanceCount);
    }
    
    public boolean executeRunnables() {
        synchronized (this.runnables) {
            for (int i = this.runnables.size - 1; i >= 0; --i) {
                this.executedRunnables.addAll(this.runnables.get(i));
            }
            this.runnables.clear();
        }
        if (this.executedRunnables.size == 0) {
            return false;
        }
        do {
            this.executedRunnables.pop().run();
        } while (this.executedRunnables.size > 0);
        return true;
    }
    
    protected int getFrameRate() {
        int frameRate = this.isActive() ? this.graphics.config.foregroundFPS : this.graphics.config.backgroundFPS;
        if (frameRate == -1) {
            frameRate = 10;
        }
        if (frameRate == 0) {
            frameRate = this.graphics.config.backgroundFPS;
        }
        if (frameRate == 0) {
            frameRate = 30;
        }
        return frameRate;
    }
    
    public boolean isActive() {
        final Component root = SwingUtilities.getRoot(this.canvas);
        return !(root instanceof Frame) || ((Frame)root).isActive();
    }
    
    protected void start() {
    }
    
    protected void resize(final int width, final int height) {
    }
    
    protected void stopped() {
    }
    
    public void stop() {
        if (!this.running) {
            return;
        }
        this.running = false;
        this.setGlobals();
        final Array<LifecycleListener> listeners = this.lifecycleListeners;
        if (this.canvas.isDisplayable()) {
            this.makeCurrent();
        }
        else {
            this.error("LwjglAWTCanvas", "OpenGL context destroyed before application listener has had a chance to dispose of textures.");
        }
        synchronized (listeners) {
            for (final LifecycleListener listener : listeners) {
                listener.pause();
                listener.dispose();
            }
        }
        this.listener.pause();
        this.listener.dispose();
        Gdx.app = null;
        Gdx.graphics = null;
        if (this.audio != null) {
            this.audio.dispose();
            Gdx.audio = null;
        }
        if (this.files != null) {
            Gdx.files = null;
        }
        if (this.net != null) {
            Gdx.net = null;
        }
        --LwjglAWTCanvas.instanceCount;
        this.stopped();
    }
    
    @Override
    public long getJavaHeap() {
        return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    }
    
    @Override
    public long getNativeHeap() {
        return this.getJavaHeap();
    }
    
    @Override
    public Preferences getPreferences(final String name) {
        if (this.preferences.containsKey(name)) {
            return this.preferences.get(name);
        }
        final Preferences prefs = new LwjglPreferences(name, ".prefs/");
        this.preferences.put(name, prefs);
        return prefs;
    }
    
    @Override
    public Clipboard getClipboard() {
        return new LwjglClipboard();
    }
    
    @Override
    public void postRunnable(final Runnable runnable) {
        synchronized (this.runnables) {
            this.runnables.add(runnable);
        }
    }
    
    @Override
    public void debug(final String tag, final String message) {
        if (this.logLevel >= 3) {
            this.getApplicationLogger().debug(tag, message);
        }
    }
    
    @Override
    public void debug(final String tag, final String message, final Throwable exception) {
        if (this.logLevel >= 3) {
            this.getApplicationLogger().debug(tag, message, exception);
        }
    }
    
    @Override
    public void log(final String tag, final String message) {
        if (this.logLevel >= 2) {
            this.getApplicationLogger().log(tag, message);
        }
    }
    
    @Override
    public void log(final String tag, final String message, final Throwable exception) {
        if (this.logLevel >= 2) {
            this.getApplicationLogger().log(tag, message, exception);
        }
    }
    
    @Override
    public void error(final String tag, final String message) {
        if (this.logLevel >= 1) {
            this.getApplicationLogger().error(tag, message);
        }
    }
    
    @Override
    public void error(final String tag, final String message, final Throwable exception) {
        if (this.logLevel >= 1) {
            this.getApplicationLogger().error(tag, message, exception);
        }
    }
    
    @Override
    public void setLogLevel(final int logLevel) {
        this.logLevel = logLevel;
    }
    
    @Override
    public int getLogLevel() {
        return this.logLevel;
    }
    
    @Override
    public void setApplicationLogger(final ApplicationLogger applicationLogger) {
        this.applicationLogger = applicationLogger;
    }
    
    @Override
    public ApplicationLogger getApplicationLogger() {
        return this.applicationLogger;
    }
    
    @Override
    public void exit() {
        this.postRunnable(new Runnable() {
            @Override
            public void run() {
                LwjglAWTCanvas.this.stop();
                System.exit(-1);
            }
        });
    }
    
    public void makeCurrent() {
        try {
            this.canvas.makeCurrent();
            this.setGlobals();
        }
        catch (Throwable ex) {
            this.exception(ex);
        }
    }
    
    public boolean isCurrent() {
        try {
            return this.canvas.isCurrent();
        }
        catch (Throwable ex) {
            this.exception(ex);
            return false;
        }
    }
    
    public void setCursor(final Cursor cursor) {
        this.cursor = cursor;
    }
    
    @Override
    public void addLifecycleListener(final LifecycleListener listener) {
        synchronized (this.lifecycleListeners) {
            this.lifecycleListeners.add(listener);
        }
    }
    
    @Override
    public void removeLifecycleListener(final LifecycleListener listener) {
        synchronized (this.lifecycleListeners) {
            this.lifecycleListeners.removeValue(listener, true);
        }
    }
    
    protected void exception(final Throwable ex) {
        ex.printStackTrace();
        this.stop();
    }
    
    public static class NonSystemPaint extends PaintEvent
    {
        public NonSystemPaint(final AWTGLCanvas canvas) {
            super(canvas, 801, new Rectangle(0, 0, 99999, 99999));
        }
    }
}
