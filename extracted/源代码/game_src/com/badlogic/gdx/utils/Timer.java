// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.utils;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.LifecycleListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Application;

public class Timer
{
    static final Array<Timer> instances;
    static TimerThread thread;
    private static final int CANCELLED = -1;
    private static final int FOREVER = -2;
    static Timer instance;
    private final Array<Task> tasks;
    
    public static Timer instance() {
        if (Timer.instance == null) {
            Timer.instance = new Timer();
        }
        return Timer.instance;
    }
    
    public Timer() {
        this.tasks = new Array<Task>(false, 8);
        this.start();
    }
    
    public Task postTask(final Task task) {
        return this.scheduleTask(task, 0.0f, 0.0f, 0);
    }
    
    public Task scheduleTask(final Task task, final float delaySeconds) {
        return this.scheduleTask(task, delaySeconds, 0.0f, 0);
    }
    
    public Task scheduleTask(final Task task, final float delaySeconds, final float intervalSeconds) {
        return this.scheduleTask(task, delaySeconds, intervalSeconds, -2);
    }
    
    public Task scheduleTask(final Task task, final float delaySeconds, final float intervalSeconds, final int repeatCount) {
        synchronized (task) {
            if (task.repeatCount != -1) {
                throw new IllegalArgumentException("The same task may not be scheduled twice.");
            }
            task.executeTimeMillis = System.nanoTime() / 1000000L + (long)(delaySeconds * 1000.0f);
            task.intervalMillis = (long)(intervalSeconds * 1000.0f);
            task.repeatCount = repeatCount;
        }
        synchronized (this) {
            this.tasks.add(task);
        }
        wake();
        return task;
    }
    
    public void stop() {
        synchronized (Timer.instances) {
            Timer.instances.removeValue(this, true);
        }
    }
    
    public void start() {
        synchronized (Timer.instances) {
            if (Timer.instances.contains(this, true)) {
                return;
            }
            Timer.instances.add(this);
            if (Timer.thread == null) {
                Timer.thread = new TimerThread();
            }
            wake();
        }
    }
    
    public void clear() {
        synchronized (this) {
            for (int i = 0, n = this.tasks.size; i < n; ++i) {
                this.tasks.get(i).cancel();
            }
            this.tasks.clear();
        }
    }
    
    public boolean isEmpty() {
        synchronized (this) {
            return this.tasks.size == 0;
        }
    }
    
    long update(final long timeMillis, long waitMillis) {
        synchronized (this) {
            for (int i = 0, n = this.tasks.size; i < n; ++i) {
                final Task task = this.tasks.get(i);
                synchronized (task) {
                    if (task.executeTimeMillis > timeMillis) {
                        waitMillis = Math.min(waitMillis, task.executeTimeMillis - timeMillis);
                    }
                    else {
                        if (task.repeatCount != -1) {
                            if (task.repeatCount == 0) {
                                task.repeatCount = -1;
                            }
                            task.app.postRunnable(task);
                        }
                        if (task.repeatCount == -1) {
                            this.tasks.removeIndex(i);
                            --i;
                            --n;
                        }
                        else {
                            task.executeTimeMillis = timeMillis + task.intervalMillis;
                            waitMillis = Math.min(waitMillis, task.intervalMillis);
                            if (task.repeatCount > 0) {
                                final Task task2 = task;
                                --task2.repeatCount;
                            }
                        }
                    }
                }
            }
        }
        return waitMillis;
    }
    
    public void delay(final long delayMillis) {
        synchronized (this) {
            for (int i = 0, n = this.tasks.size; i < n; ++i) {
                final Task task = this.tasks.get(i);
                synchronized (task) {
                    final Task task2 = task;
                    task2.executeTimeMillis += delayMillis;
                }
            }
        }
    }
    
    static void wake() {
        synchronized (Timer.instances) {
            Timer.instances.notifyAll();
        }
    }
    
    public static Task post(final Task task) {
        return instance().postTask(task);
    }
    
    public static Task schedule(final Task task, final float delaySeconds) {
        return instance().scheduleTask(task, delaySeconds);
    }
    
    public static Task schedule(final Task task, final float delaySeconds, final float intervalSeconds) {
        return instance().scheduleTask(task, delaySeconds, intervalSeconds);
    }
    
    public static Task schedule(final Task task, final float delaySeconds, final float intervalSeconds, final int repeatCount) {
        return instance().scheduleTask(task, delaySeconds, intervalSeconds, repeatCount);
    }
    
    static {
        instances = new Array<Timer>(1);
        Timer.instance = new Timer();
    }
    
    public abstract static class Task implements Runnable
    {
        long executeTimeMillis;
        long intervalMillis;
        int repeatCount;
        Application app;
        
        public Task() {
            this.repeatCount = -1;
            this.app = Gdx.app;
            if (this.app == null) {
                throw new IllegalStateException("Gdx.app not available.");
            }
        }
        
        @Override
        public abstract void run();
        
        public synchronized void cancel() {
            this.executeTimeMillis = 0L;
            this.repeatCount = -1;
        }
        
        public synchronized boolean isScheduled() {
            return this.repeatCount != -1;
        }
        
        public synchronized long getExecuteTimeMillis() {
            return this.executeTimeMillis;
        }
    }
    
    static class TimerThread implements Runnable, LifecycleListener
    {
        Files files;
        private long pauseMillis;
        
        public TimerThread() {
            Gdx.app.addLifecycleListener(this);
            this.resume();
        }
        
        @Override
        public void run() {
            while (true) {
                synchronized (Timer.instances) {
                    if (this.files != Gdx.files) {
                        return;
                    }
                    final long timeMillis = System.nanoTime() / 1000000L;
                    long waitMillis = 5000L;
                    for (int i = 0, n = Timer.instances.size; i < n; ++i) {
                        try {
                            waitMillis = Timer.instances.get(i).update(timeMillis, waitMillis);
                        }
                        catch (Throwable ex) {
                            throw new GdxRuntimeException("Task failed: " + Timer.instances.get(i).getClass().getName(), ex);
                        }
                    }
                    if (this.files != Gdx.files) {
                        return;
                    }
                    try {
                        if (waitMillis <= 0L) {
                            continue;
                        }
                        Timer.instances.wait(waitMillis);
                    }
                    catch (InterruptedException ex2) {}
                }
            }
        }
        
        @Override
        public void resume() {
            final long delayMillis = System.nanoTime() / 1000000L - this.pauseMillis;
            synchronized (Timer.instances) {
                for (int i = 0, n = Timer.instances.size; i < n; ++i) {
                    Timer.instances.get(i).delay(delayMillis);
                }
            }
            this.files = Gdx.files;
            final Thread t = new Thread(this, "Timer");
            t.setDaemon(true);
            t.start();
            Timer.thread = this;
        }
        
        @Override
        public void pause() {
            this.pauseMillis = System.nanoTime() / 1000000L;
            synchronized (Timer.instances) {
                this.files = null;
                Timer.wake();
            }
            Timer.thread = null;
        }
        
        @Override
        public void dispose() {
            this.pause();
            Gdx.app.removeLifecycleListener(this);
            Timer.instances.clear();
            Timer.instance = null;
        }
    }
}
