// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.utils.Clipboard;
import com.badlogic.gdx.files.FileHandle;
import java.io.File;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Audio;
import org.lwjgl.opengl.Display;
import org.lwjgl.LWJGLException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.awt.Canvas;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.ApplicationLogger;
import com.badlogic.gdx.LifecycleListener;
import com.badlogic.gdx.utils.SnapshotArray;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.lwjgl.audio.OpenALAudio;
import com.badlogic.gdx.Application;

public class LwjglApplication implements Application
{
    protected final LwjglGraphics graphics;
    protected OpenALAudio audio;
    protected final LwjglFiles files;
    protected final LwjglInput input;
    protected final LwjglNet net;
    protected final ApplicationListener listener;
    protected Thread mainLoopThread;
    protected boolean running;
    protected final Array<Runnable> runnables;
    protected final Array<Runnable> executedRunnables;
    protected final SnapshotArray<LifecycleListener> lifecycleListeners;
    protected int logLevel;
    protected ApplicationLogger applicationLogger;
    protected String preferencesdir;
    protected Files.FileType preferencesFileType;
    ObjectMap<String, Preferences> preferences;
    
    public LwjglApplication(final ApplicationListener listener, final String title, final int width, final int height) {
        this(listener, createConfig(title, width, height));
    }
    
    public LwjglApplication(final ApplicationListener listener) {
        this(listener, null, 640, 480);
    }
    
    public LwjglApplication(final ApplicationListener listener, final LwjglApplicationConfiguration config) {
        this(listener, config, new LwjglGraphics(config));
    }
    
    public LwjglApplication(final ApplicationListener listener, final Canvas canvas) {
        this(listener, new LwjglApplicationConfiguration(), new LwjglGraphics(canvas));
    }
    
    public LwjglApplication(final ApplicationListener listener, final LwjglApplicationConfiguration config, final Canvas canvas) {
        this(listener, config, new LwjglGraphics(canvas, config));
    }
    
    public LwjglApplication(final ApplicationListener listener, final LwjglApplicationConfiguration config, final LwjglGraphics graphics) {
        this.running = true;
        this.runnables = new Array<Runnable>();
        this.executedRunnables = new Array<Runnable>();
        this.lifecycleListeners = new SnapshotArray<LifecycleListener>(LifecycleListener.class);
        this.logLevel = 2;
        this.preferences = new ObjectMap<String, Preferences>();
        LwjglNativesLoader.load();
        this.setApplicationLogger(new LwjglApplicationLogger());
        if (config.title == null) {
            config.title = listener.getClass().getSimpleName();
        }
        this.graphics = graphics;
        if (!LwjglApplicationConfiguration.disableAudio) {
            try {
                this.audio = new OpenALAudio(config.audioDeviceSimultaneousSources, config.audioDeviceBufferCount, config.audioDeviceBufferSize);
            }
            catch (Throwable t) {
                this.log("LwjglApplication", "Couldn't initialize audio, disabling audio", t);
                LwjglApplicationConfiguration.disableAudio = true;
            }
        }
        this.files = new LwjglFiles();
        this.input = new LwjglInput();
        this.net = new LwjglNet();
        this.listener = listener;
        this.preferencesdir = config.preferencesDirectory;
        this.preferencesFileType = config.preferencesFileType;
        Gdx.app = this;
        Gdx.graphics = graphics;
        Gdx.audio = this.audio;
        Gdx.files = this.files;
        Gdx.input = this.input;
        Gdx.net = this.net;
        this.initialize();
    }
    
    private static LwjglApplicationConfiguration createConfig(final String title, final int width, final int height) {
        final LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
        config.title = title;
        config.width = width;
        config.height = height;
        config.vSyncEnabled = true;
        return config;
    }
    
    private void initialize() {
        (this.mainLoopThread = new Thread("LWJGL Application") {
            @Override
            public void run() {
                LwjglApplication.this.graphics.setVSync(LwjglApplication.this.graphics.config.vSyncEnabled);
                try {
                    LwjglApplication.this.mainLoop();
                }
                catch (Throwable t) {
                    if (LwjglApplication.this.audio != null) {
                        LwjglApplication.this.audio.dispose();
                    }
                    Gdx.input.setCursorCatched(false);
                    if (t instanceof RuntimeException) {
                        throw (RuntimeException)t;
                    }
                    throw new GdxRuntimeException(t);
                }
            }
        }).start();
    }
    
    void mainLoop() {
        final SnapshotArray<LifecycleListener> lifecycleListeners = this.lifecycleListeners;
        try {
            this.graphics.setupDisplay();
        }
        catch (LWJGLException e) {
            throw new GdxRuntimeException(e);
        }
        this.listener.create();
        this.graphics.resize = true;
        int lastWidth = this.graphics.getWidth();
        int lastHeight = this.graphics.getHeight();
        this.graphics.lastTime = System.nanoTime();
        boolean wasActive = true;
        while (this.running) {
            Display.processMessages();
            if (Display.isCloseRequested()) {
                this.exit();
            }
            final boolean isActive = Display.isActive();
            if (wasActive && !isActive) {
                wasActive = false;
                synchronized (lifecycleListeners) {
                    final LifecycleListener[] listeners = lifecycleListeners.begin();
                    for (int i = 0, n = lifecycleListeners.size; i < n; ++i) {
                        listeners[i].pause();
                    }
                    lifecycleListeners.end();
                }
                this.listener.pause();
            }
            if (!wasActive && isActive) {
                wasActive = true;
                synchronized (lifecycleListeners) {
                    final LifecycleListener[] listeners = lifecycleListeners.begin();
                    for (int i = 0, n = lifecycleListeners.size; i < n; ++i) {
                        listeners[i].resume();
                    }
                    lifecycleListeners.end();
                }
                this.listener.resume();
            }
            boolean shouldRender = false;
            if (this.graphics.canvas != null) {
                final int width = this.graphics.canvas.getWidth();
                final int height = this.graphics.canvas.getHeight();
                if (lastWidth != width || lastHeight != height) {
                    lastWidth = width;
                    lastHeight = height;
                    Gdx.gl.glViewport(0, 0, lastWidth, lastHeight);
                    this.listener.resize(lastWidth, lastHeight);
                    shouldRender = true;
                }
            }
            else {
                this.graphics.config.x = Display.getX();
                this.graphics.config.y = Display.getY();
                if (this.graphics.resize || Display.wasResized() || (int)(Display.getWidth() * Display.getPixelScaleFactor()) != this.graphics.config.width || (int)(Display.getHeight() * Display.getPixelScaleFactor()) != this.graphics.config.height) {
                    this.graphics.resize = false;
                    this.graphics.config.width = (int)(Display.getWidth() * Display.getPixelScaleFactor());
                    this.graphics.config.height = (int)(Display.getHeight() * Display.getPixelScaleFactor());
                    Gdx.gl.glViewport(0, 0, this.graphics.config.width, this.graphics.config.height);
                    if (this.listener != null) {
                        this.listener.resize(this.graphics.config.width, this.graphics.config.height);
                    }
                    this.graphics.requestRendering();
                }
            }
            if (this.executeRunnables()) {
                shouldRender = true;
            }
            if (!this.running) {
                break;
            }
            this.input.update();
            shouldRender |= this.graphics.shouldRender();
            this.input.processEvents();
            if (this.audio != null) {
                this.audio.update();
            }
            if (!isActive && this.graphics.config.backgroundFPS == -1) {
                shouldRender = false;
            }
            int frameRate = isActive ? this.graphics.config.foregroundFPS : this.graphics.config.backgroundFPS;
            if (shouldRender) {
                this.graphics.updateTime();
                final LwjglGraphics graphics = this.graphics;
                ++graphics.frameId;
                this.listener.render();
                Display.update(false);
            }
            else {
                if (frameRate == -1) {
                    frameRate = 10;
                }
                if (frameRate == 0) {
                    frameRate = this.graphics.config.backgroundFPS;
                }
                if (frameRate == 0) {
                    frameRate = 30;
                }
            }
            if (frameRate <= 0) {
                continue;
            }
            Display.sync(frameRate);
        }
        synchronized (lifecycleListeners) {
            final LifecycleListener[] listeners2 = lifecycleListeners.begin();
            for (int j = 0, n2 = lifecycleListeners.size; j < n2; ++j) {
                listeners2[j].pause();
                listeners2[j].dispose();
            }
            lifecycleListeners.end();
        }
        this.listener.pause();
        this.listener.dispose();
        Display.destroy();
        if (this.audio != null) {
            this.audio.dispose();
        }
        if (this.graphics.config.forceExit) {
            System.exit(-1);
        }
    }
    
    public boolean executeRunnables() {
        synchronized (this.runnables) {
            for (int i = this.runnables.size - 1; i >= 0; --i) {
                this.executedRunnables.add(this.runnables.get(i));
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
    
    @Override
    public ApplicationListener getApplicationListener() {
        return this.listener;
    }
    
    @Override
    public Audio getAudio() {
        return this.audio;
    }
    
    @Override
    public Files getFiles() {
        return this.files;
    }
    
    @Override
    public LwjglGraphics getGraphics() {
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
    
    public void stop() {
        this.running = false;
        try {
            this.mainLoopThread.join();
        }
        catch (Exception ex) {}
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
        final Preferences prefs = new LwjglPreferences(new LwjglFileHandle(new File(this.preferencesdir, name), this.preferencesFileType));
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
            Gdx.graphics.requestRendering();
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
                LwjglApplication.this.running = false;
            }
        });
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
}
