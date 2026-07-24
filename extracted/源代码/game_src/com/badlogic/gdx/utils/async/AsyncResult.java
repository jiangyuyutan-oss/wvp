// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.utils.async;

import java.util.concurrent.ExecutionException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.concurrent.Future;

public class AsyncResult<T>
{
    private final Future<T> future;
    
    AsyncResult(final Future<T> future) {
        this.future = future;
    }
    
    public boolean isDone() {
        return this.future.isDone();
    }
    
    public T get() {
        try {
            return this.future.get();
        }
        catch (InterruptedException ex) {
            return null;
        }
        catch (ExecutionException ex2) {
            throw new GdxRuntimeException(ex2.getCause());
        }
    }
}
