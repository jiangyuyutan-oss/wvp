// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import org.lwjgl.input.Mouse;
import com.badlogic.gdx.utils.SharedLibraryLoader;
import com.badlogic.gdx.graphics.Cursor;
import org.lwjgl.opengl.DisplayMode;
import java.awt.Toolkit;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.opengl.ContextAttribs;
import com.badlogic.gdx.Application;
import org.lwjgl.opengl.GL11;
import org.lwjgl.LWJGLException;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import java.nio.ByteBuffer;
import com.badlogic.gdx.utils.GdxRuntimeException;
import org.lwjgl.opengl.Display;
import java.awt.Canvas;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.GLVersion;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.Graphics;

public class LwjglGraphics implements Graphics
{
    static Array<String> extensions;
    static GLVersion glVersion;
    GL20 gl20;
    GL30 gl30;
    long frameId;
    float deltaTime;
    long frameStart;
    int frames;
    int fps;
    long lastTime;
    Canvas canvas;
    boolean vsync;
    boolean resize;
    LwjglApplicationConfiguration config;
    BufferFormat bufferFormat;
    volatile boolean isContinuous;
    volatile boolean requestRendering;
    boolean softwareMode;
    boolean usingGL30;
    
    LwjglGraphics(final LwjglApplicationConfiguration config) {
        this.frameId = -1L;
        this.deltaTime = 0.0f;
        this.frameStart = 0L;
        this.frames = 0;
        this.lastTime = System.nanoTime();
        this.vsync = false;
        this.resize = false;
        this.bufferFormat = new BufferFormat(8, 8, 8, 8, 16, 8, 0, false);
        this.isContinuous = true;
        this.requestRendering = false;
        this.config = config;
    }
    
    LwjglGraphics(final Canvas canvas) {
        this.frameId = -1L;
        this.deltaTime = 0.0f;
        this.frameStart = 0L;
        this.frames = 0;
        this.lastTime = System.nanoTime();
        this.vsync = false;
        this.resize = false;
        this.bufferFormat = new BufferFormat(8, 8, 8, 8, 16, 8, 0, false);
        this.isContinuous = true;
        this.requestRendering = false;
        this.config = new LwjglApplicationConfiguration();
        this.config.width = canvas.getWidth();
        this.config.height = canvas.getHeight();
        this.canvas = canvas;
    }
    
    LwjglGraphics(final Canvas canvas, final LwjglApplicationConfiguration config) {
        this.frameId = -1L;
        this.deltaTime = 0.0f;
        this.frameStart = 0L;
        this.frames = 0;
        this.lastTime = System.nanoTime();
        this.vsync = false;
        this.resize = false;
        this.bufferFormat = new BufferFormat(8, 8, 8, 8, 16, 8, 0, false);
        this.isContinuous = true;
        this.requestRendering = false;
        this.config = config;
        this.canvas = canvas;
    }
    
    @Override
    public GL20 getGL20() {
        return this.gl20;
    }
    
    @Override
    public int getHeight() {
        if (this.canvas != null) {
            return Math.max(1, this.canvas.getHeight());
        }
        return (int)(Display.getHeight() * Display.getPixelScaleFactor());
    }
    
    @Override
    public int getWidth() {
        if (this.canvas != null) {
            return Math.max(1, this.canvas.getWidth());
        }
        return (int)(Display.getWidth() * Display.getPixelScaleFactor());
    }
    
    @Override
    public int getBackBufferWidth() {
        return this.getWidth();
    }
    
    @Override
    public int getBackBufferHeight() {
        return this.getHeight();
    }
    
    public boolean isGL20Available() {
        return this.gl20 != null;
    }
    
    @Override
    public long getFrameId() {
        return this.frameId;
    }
    
    @Override
    public float getDeltaTime() {
        return this.deltaTime;
    }
    
    @Override
    public float getRawDeltaTime() {
        return this.deltaTime;
    }
    
    @Override
    public GraphicsType getType() {
        return GraphicsType.LWJGL;
    }
    
    @Override
    public GLVersion getGLVersion() {
        return LwjglGraphics.glVersion;
    }
    
    @Override
    public int getFramesPerSecond() {
        return this.fps;
    }
    
    void updateTime() {
        final long time = System.nanoTime();
        this.deltaTime = (time - this.lastTime) / 1.0E9f;
        this.lastTime = time;
        if (time - this.frameStart >= 1000000000L) {
            this.fps = this.frames;
            this.frames = 0;
            this.frameStart = time;
        }
        ++this.frames;
    }
    
    void setupDisplay() throws LWJGLException {
        if (this.config.useHDPI) {
            System.setProperty("org.lwjgl.opengl.Display.enableHighDPI", "true");
        }
        if (this.canvas != null) {
            Display.setParent(this.canvas);
        }
        else {
            boolean displayCreated = false;
            if (!this.config.fullscreen) {
                displayCreated = this.setWindowedMode(this.config.width, this.config.height);
            }
            else {
                DisplayMode bestMode = null;
                for (final DisplayMode mode : this.getDisplayModes()) {
                    if (mode.width == this.config.width && mode.height == this.config.height && (bestMode == null || bestMode.refreshRate < this.getDisplayMode().refreshRate)) {
                        bestMode = mode;
                    }
                }
                if (bestMode == null) {
                    bestMode = this.getDisplayMode();
                }
                displayCreated = this.setFullscreenMode(bestMode);
            }
            if (!displayCreated) {
                if (this.config.setDisplayModeCallback != null) {
                    this.config = this.config.setDisplayModeCallback.onFailure(this.config);
                    if (this.config != null) {
                        displayCreated = this.setWindowedMode(this.config.width, this.config.height);
                    }
                }
                if (!displayCreated) {
                    throw new GdxRuntimeException("Couldn't set display mode " + this.config.width + "x" + this.config.height + ", fullscreen: " + this.config.fullscreen);
                }
            }
            if (this.config.iconPaths.size > 0) {
                final ByteBuffer[] icons = new ByteBuffer[this.config.iconPaths.size];
                for (int i = 0, n = this.config.iconPaths.size; i < n; ++i) {
                    Pixmap pixmap = new Pixmap(Gdx.files.getFileHandle(this.config.iconPaths.get(i), this.config.iconFileTypes.get(i)));
                    if (pixmap.getFormat() != Pixmap.Format.RGBA8888) {
                        final Pixmap rgba = new Pixmap(pixmap.getWidth(), pixmap.getHeight(), Pixmap.Format.RGBA8888);
                        rgba.drawPixmap(pixmap, 0, 0);
                        pixmap.dispose();
                        pixmap = rgba;
                    }
                    icons[i] = ByteBuffer.allocateDirect(pixmap.getPixels().limit());
                    icons[i].put(pixmap.getPixels()).flip();
                    pixmap.dispose();
                }
                Display.setIcon(icons);
            }
        }
        Display.setTitle(this.config.title);
        Display.setResizable(this.config.resizable);
        Display.setInitialBackground(this.config.initialBackgroundColor.r, this.config.initialBackgroundColor.g, this.config.initialBackgroundColor.b);
        Display.setLocation(this.config.x, this.config.y);
        this.createDisplayPixelFormat(this.config.useGL30, this.config.gles30ContextMajorVersion, this.config.gles30ContextMinorVersion);
        this.initiateGL();
    }
    
    void initiateGL() {
        extractVersion();
        extractExtensions();
        this.initiateGLInstances();
    }
    
    private static void extractVersion() {
        final String versionString = GL11.glGetString(7938);
        final String vendorString = GL11.glGetString(7936);
        final String rendererString = GL11.glGetString(7937);
        LwjglGraphics.glVersion = new GLVersion(Application.ApplicationType.Desktop, versionString, vendorString, rendererString);
    }
    
    private static void extractExtensions() {
        LwjglGraphics.extensions = new Array<String>();
        if (LwjglGraphics.glVersion.isVersionEqualToOrHigher(3, 2)) {
            for (int numExtensions = GL11.glGetInteger(33309), i = 0; i < numExtensions; ++i) {
                LwjglGraphics.extensions.add(org.lwjgl.opengl.GL30.glGetStringi(7939, i));
            }
        }
        else {
            LwjglGraphics.extensions.addAll(GL11.glGetString(7939).split(" "));
        }
    }
    
    private static boolean fullCompatibleWithGLES3() {
        return LwjglGraphics.glVersion.isVersionEqualToOrHigher(4, 3);
    }
    
    private static boolean fullCompatibleWithGLES2() {
        return LwjglGraphics.glVersion.isVersionEqualToOrHigher(4, 1) || LwjglGraphics.extensions.contains("GL_ARB_ES2_compatibility", false);
    }
    
    private static boolean supportsFBO() {
        return LwjglGraphics.glVersion.isVersionEqualToOrHigher(3, 0) || LwjglGraphics.extensions.contains("GL_EXT_framebuffer_object", false) || LwjglGraphics.extensions.contains("GL_ARB_framebuffer_object", false);
    }
    
    private void createDisplayPixelFormat(final boolean useGL30, final int gles30ContextMajor, final int gles30ContextMinor) {
        try {
            if (useGL30) {
                final ContextAttribs context = new ContextAttribs(gles30ContextMajor, gles30ContextMinor).withForwardCompatible(false).withProfileCore(true);
                try {
                    Display.create(new PixelFormat(this.config.r + this.config.g + this.config.b, this.config.a, this.config.depth, this.config.stencil, this.config.samples), context);
                }
                catch (Exception e) {
                    System.out.println("LwjglGraphics: OpenGL " + gles30ContextMajor + "." + gles30ContextMinor + "+ core profile (GLES 3.0) not supported.");
                    this.createDisplayPixelFormat(false, gles30ContextMajor, gles30ContextMinor);
                    return;
                }
                System.out.println("LwjglGraphics: created OpenGL " + gles30ContextMajor + "." + gles30ContextMinor + "+ core profile (GLES 3.0) context. This is experimental!");
                this.usingGL30 = true;
            }
            else {
                Display.create(new PixelFormat(this.config.r + this.config.g + this.config.b, this.config.a, this.config.depth, this.config.stencil, this.config.samples));
                this.usingGL30 = false;
            }
            this.bufferFormat = new BufferFormat(this.config.r, this.config.g, this.config.b, this.config.a, this.config.depth, this.config.stencil, this.config.samples, false);
        }
        catch (Exception ex) {
            Display.destroy();
            try {
                Thread.sleep(200L);
            }
            catch (InterruptedException ex4) {}
            try {
                Display.create(new PixelFormat(0, 16, 8));
                if (this.getDisplayMode().bitsPerPixel == 16) {
                    this.bufferFormat = new BufferFormat(5, 6, 5, 0, 16, 8, 0, false);
                }
                if (this.getDisplayMode().bitsPerPixel == 24) {
                    this.bufferFormat = new BufferFormat(8, 8, 8, 0, 16, 8, 0, false);
                }
                if (this.getDisplayMode().bitsPerPixel == 32) {
                    this.bufferFormat = new BufferFormat(8, 8, 8, 8, 16, 8, 0, false);
                }
            }
            catch (Exception ex2) {
                Display.destroy();
                try {
                    Thread.sleep(200L);
                }
                catch (InterruptedException ex5) {}
                try {
                    Display.create(new PixelFormat());
                }
                catch (Exception ex3) {
                    if (!this.softwareMode && this.config.allowSoftwareMode) {
                        this.softwareMode = true;
                        System.setProperty("org.lwjgl.opengl.Display.allowSoftwareOpenGL", "true");
                        this.createDisplayPixelFormat(useGL30, gles30ContextMajor, gles30ContextMinor);
                        return;
                    }
                    throw new GdxRuntimeException("OpenGL is not supported by the video driver.", ex3);
                }
                if (this.getDisplayMode().bitsPerPixel == 16) {
                    this.bufferFormat = new BufferFormat(5, 6, 5, 0, 8, 0, 0, false);
                }
                if (this.getDisplayMode().bitsPerPixel == 24) {
                    this.bufferFormat = new BufferFormat(8, 8, 8, 0, 8, 0, 0, false);
                }
                if (this.getDisplayMode().bitsPerPixel != 32) {
                    return;
                }
                this.bufferFormat = new BufferFormat(8, 8, 8, 8, 8, 0, 0, false);
            }
        }
    }
    
    public void initiateGLInstances() {
        if (this.usingGL30) {
            this.gl30 = new LwjglGL30();
            this.gl20 = this.gl30;
        }
        else {
            this.gl20 = new LwjglGL20();
        }
        if (!LwjglGraphics.glVersion.isVersionEqualToOrHigher(2, 0)) {
            throw new GdxRuntimeException("OpenGL 2.0 or higher with the FBO extension is required. OpenGL version: " + GL11.glGetString(7938) + "\n" + LwjglGraphics.glVersion.getDebugVersionString());
        }
        if (!supportsFBO()) {
            throw new GdxRuntimeException("OpenGL 2.0 or higher with the FBO extension is required. OpenGL version: " + GL11.glGetString(7938) + ", FBO extension: false\n" + LwjglGraphics.glVersion.getDebugVersionString());
        }
        Gdx.gl = this.gl20;
        Gdx.gl20 = this.gl20;
        Gdx.gl30 = this.gl30;
    }
    
    @Override
    public float getPpiX() {
        return (float)Toolkit.getDefaultToolkit().getScreenResolution();
    }
    
    @Override
    public float getPpiY() {
        return (float)Toolkit.getDefaultToolkit().getScreenResolution();
    }
    
    @Override
    public float getPpcX() {
        return Toolkit.getDefaultToolkit().getScreenResolution() / 2.54f;
    }
    
    @Override
    public float getPpcY() {
        return Toolkit.getDefaultToolkit().getScreenResolution() / 2.54f;
    }
    
    @Override
    public float getDensity() {
        if (this.config.overrideDensity != -1) {
            return this.config.overrideDensity / 160.0f;
        }
        return Toolkit.getDefaultToolkit().getScreenResolution() / 160.0f;
    }
    
    @Override
    public boolean supportsDisplayModeChange() {
        return true;
    }
    
    @Override
    public Monitor getPrimaryMonitor() {
        return new LwjglMonitor(0, 0, "Primary Monitor");
    }
    
    @Override
    public Monitor getMonitor() {
        return this.getPrimaryMonitor();
    }
    
    @Override
    public Monitor[] getMonitors() {
        return new Monitor[] { this.getPrimaryMonitor() };
    }
    
    @Override
    public DisplayMode[] getDisplayModes(final Monitor monitor) {
        return this.getDisplayModes();
    }
    
    @Override
    public DisplayMode getDisplayMode(final Monitor monitor) {
        return this.getDisplayMode();
    }
    
    @Override
    public boolean setFullscreenMode(final DisplayMode displayMode) {
        final org.lwjgl.opengl.DisplayMode mode = ((LwjglDisplayMode)displayMode).mode;
        try {
            if (!mode.isFullscreenCapable()) {
                Display.setDisplayMode(mode);
            }
            else {
                Display.setDisplayModeAndFullscreen(mode);
            }
            final float scaleFactor = Display.getPixelScaleFactor();
            this.config.width = (int)(mode.getWidth() * scaleFactor);
            this.config.height = (int)(mode.getHeight() * scaleFactor);
            if (Gdx.gl != null) {
                Gdx.gl.glViewport(0, 0, this.config.width, this.config.height);
            }
            return this.resize = true;
        }
        catch (LWJGLException e) {
            return false;
        }
    }
    
    @Override
    public boolean setWindowedMode(final int width, final int height) {
        if (this.getWidth() == width && this.getHeight() == height && !Display.isFullscreen()) {
            return true;
        }
        try {
            org.lwjgl.opengl.DisplayMode targetDisplayMode = null;
            final boolean fullscreen = false;
            if (fullscreen) {
                final org.lwjgl.opengl.DisplayMode[] modes = Display.getAvailableDisplayModes();
                int freq = 0;
                for (int i = 0; i < modes.length; ++i) {
                    final org.lwjgl.opengl.DisplayMode current = modes[i];
                    if (current.getWidth() == width && current.getHeight() == height) {
                        if ((targetDisplayMode == null || current.getFrequency() >= freq) && (targetDisplayMode == null || current.getBitsPerPixel() > targetDisplayMode.getBitsPerPixel())) {
                            targetDisplayMode = current;
                            freq = targetDisplayMode.getFrequency();
                        }
                        if (current.getBitsPerPixel() == Display.getDesktopDisplayMode().getBitsPerPixel() && current.getFrequency() == Display.getDesktopDisplayMode().getFrequency()) {
                            targetDisplayMode = current;
                            break;
                        }
                    }
                }
            }
            else {
                targetDisplayMode = new org.lwjgl.opengl.DisplayMode(width, height);
            }
            if (targetDisplayMode == null) {
                return false;
            }
            final boolean resizable = !fullscreen && this.config.resizable;
            Display.setDisplayMode(targetDisplayMode);
            Display.setFullscreen(fullscreen);
            if (resizable == Display.isResizable()) {
                Display.setResizable(!resizable);
            }
            Display.setResizable(resizable);
            final float scaleFactor = Display.getPixelScaleFactor();
            this.config.width = (int)(targetDisplayMode.getWidth() * scaleFactor);
            this.config.height = (int)(targetDisplayMode.getHeight() * scaleFactor);
            if (Gdx.gl != null) {
                Gdx.gl.glViewport(0, 0, this.config.width, this.config.height);
            }
            return this.resize = true;
        }
        catch (LWJGLException e) {
            return false;
        }
    }
    
    @Override
    public DisplayMode[] getDisplayModes() {
        try {
            final org.lwjgl.opengl.DisplayMode[] availableDisplayModes = Display.getAvailableDisplayModes();
            final DisplayMode[] modes = new DisplayMode[availableDisplayModes.length];
            int idx = 0;
            for (final org.lwjgl.opengl.DisplayMode mode : availableDisplayModes) {
                if (mode.isFullscreenCapable()) {
                    modes[idx++] = new LwjglDisplayMode(mode.getWidth(), mode.getHeight(), mode.getFrequency(), mode.getBitsPerPixel(), mode);
                }
            }
            return modes;
        }
        catch (LWJGLException e) {
            throw new GdxRuntimeException("Couldn't fetch available display modes", e);
        }
    }
    
    @Override
    public DisplayMode getDisplayMode() {
        final org.lwjgl.opengl.DisplayMode mode = Display.getDesktopDisplayMode();
        return new LwjglDisplayMode(mode.getWidth(), mode.getHeight(), mode.getFrequency(), mode.getBitsPerPixel(), mode);
    }
    
    @Override
    public void setTitle(final String title) {
        Display.setTitle(title);
    }
    
    @Override
    public void setUndecorated(final boolean undecorated) {
        System.setProperty("org.lwjgl.opengl.Window.undecorated", undecorated ? "true" : "false");
    }
    
    @Override
    public void setResizable(final boolean resizable) {
        Display.setResizable(this.config.resizable = resizable);
    }
    
    @Override
    public BufferFormat getBufferFormat() {
        return this.bufferFormat;
    }
    
    @Override
    public void setVSync(final boolean vsync) {
        Display.setVSyncEnabled(this.vsync = vsync);
    }
    
    @Override
    public boolean supportsExtension(final String extension) {
        return LwjglGraphics.extensions.contains(extension, false);
    }
    
    @Override
    public void setContinuousRendering(final boolean isContinuous) {
        this.isContinuous = isContinuous;
    }
    
    @Override
    public boolean isContinuousRendering() {
        return this.isContinuous;
    }
    
    @Override
    public void requestRendering() {
        synchronized (this) {
            this.requestRendering = true;
        }
    }
    
    public boolean shouldRender() {
        synchronized (this) {
            final boolean rq = this.requestRendering;
            this.requestRendering = false;
            return rq || this.isContinuous || Display.isDirty();
        }
    }
    
    @Override
    public boolean isFullscreen() {
        return Display.isFullscreen();
    }
    
    public boolean isSoftwareMode() {
        return this.softwareMode;
    }
    
    @Override
    public boolean isGL30Available() {
        return this.gl30 != null;
    }
    
    @Override
    public GL30 getGL30() {
        return this.gl30;
    }
    
    @Override
    public Cursor newCursor(final Pixmap pixmap, final int xHotspot, final int yHotspot) {
        return new LwjglCursor(pixmap, xHotspot, yHotspot);
    }
    
    @Override
    public void setCursor(final Cursor cursor) {
        if (this.canvas != null && SharedLibraryLoader.isMac) {
            return;
        }
        try {
            Mouse.setNativeCursor(((LwjglCursor)cursor).lwjglCursor);
        }
        catch (LWJGLException e) {
            throw new GdxRuntimeException("Could not set cursor image.", e);
        }
    }
    
    @Override
    public void setSystemCursor(final Cursor.SystemCursor systemCursor) {
        if (this.canvas != null && SharedLibraryLoader.isMac) {
            return;
        }
        try {
            Mouse.setNativeCursor(null);
        }
        catch (LWJGLException e) {
            throw new GdxRuntimeException("Couldn't set system cursor");
        }
    }
    
    private class LwjglDisplayMode extends DisplayMode
    {
        org.lwjgl.opengl.DisplayMode mode;
        
        public LwjglDisplayMode(final int width, final int height, final int refreshRate, final int bitsPerPixel, final org.lwjgl.opengl.DisplayMode mode) {
            super(width, height, refreshRate, bitsPerPixel);
            this.mode = mode;
        }
    }
    
    private class LwjglMonitor extends Monitor
    {
        protected LwjglMonitor(final int virtualX, final int virtualY, final String name) {
            super(virtualX, virtualY, name);
        }
    }
    
    public interface SetDisplayModeCallback
    {
        LwjglApplicationConfiguration onFailure(final LwjglApplicationConfiguration p0);
    }
}
