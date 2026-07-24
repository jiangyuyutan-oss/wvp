// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import com.badlogic.gdx.Application;
import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import com.badlogic.gdx.ApplicationListener;
import java.awt.Canvas;
import java.applet.Applet;

public class LwjglApplet extends Applet
{
    final Canvas canvas;
    LwjglApplication app;
    
    public LwjglApplet(final ApplicationListener listener, final LwjglApplicationConfiguration config) {
        LwjglNativesLoader.load = false;
        this.canvas = new Canvas() {
            @Override
            public final void addNotify() {
                super.addNotify();
                LwjglApplet.this.app = new LwjglAppletApplication(listener, LwjglApplet.this.canvas, config);
            }
            
            @Override
            public final void removeNotify() {
                LwjglApplet.this.app.stop();
                super.removeNotify();
            }
        };
        this.setLayout(new BorderLayout());
        this.canvas.setIgnoreRepaint(true);
        this.add(this.canvas);
        this.canvas.setFocusable(true);
        this.canvas.requestFocus();
    }
    
    public LwjglApplet(final ApplicationListener listener) {
        LwjglNativesLoader.load = false;
        this.canvas = new Canvas() {
            @Override
            public final void addNotify() {
                super.addNotify();
                LwjglApplet.this.app = new LwjglAppletApplication(listener, LwjglApplet.this.canvas);
            }
            
            @Override
            public final void removeNotify() {
                LwjglApplet.this.app.stop();
                super.removeNotify();
            }
        };
        this.setLayout(new BorderLayout());
        this.canvas.setIgnoreRepaint(true);
        this.add(this.canvas);
        this.canvas.setFocusable(true);
        this.canvas.requestFocus();
    }
    
    @Override
    public void destroy() {
        this.remove(this.canvas);
        super.destroy();
    }
    
    class LwjglAppletApplication extends LwjglApplication
    {
        public LwjglAppletApplication(final ApplicationListener listener, final Canvas canvas) {
            super(listener, canvas);
        }
        
        public LwjglAppletApplication(final ApplicationListener listener, final Canvas canvas, final LwjglApplicationConfiguration config) {
            super(listener, config, canvas);
        }
        
        @Override
        public Application.ApplicationType getType() {
            return Application.ApplicationType.Applet;
        }
    }
}
