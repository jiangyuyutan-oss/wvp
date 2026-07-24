// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.utils;

public class SerializationException extends RuntimeException
{
    private StringBuffer trace;
    
    public SerializationException() {
    }
    
    public SerializationException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public SerializationException(final String message) {
        super(message);
    }
    
    public SerializationException(final Throwable cause) {
        super("", cause);
    }
    
    public boolean causedBy(final Class type) {
        return this.causedBy(this, type);
    }
    
    private boolean causedBy(final Throwable ex, final Class type) {
        final Throwable cause = ex.getCause();
        return cause != null && cause != ex && (type.isAssignableFrom(cause.getClass()) || this.causedBy(cause, type));
    }
    
    @Override
    public String getMessage() {
        if (this.trace == null) {
            return super.getMessage();
        }
        final StringBuffer buffer = new StringBuffer(512);
        buffer.append(super.getMessage());
        if (buffer.length() > 0) {
            buffer.append('\n');
        }
        buffer.append("Serialization trace:");
        buffer.append(this.trace);
        return buffer.toString();
    }
    
    public void addTrace(final String info) {
        if (info == null) {
            throw new IllegalArgumentException("info cannot be null.");
        }
        if (this.trace == null) {
            this.trace = new StringBuffer(512);
        }
        this.trace.append('\n');
        this.trace.append(info);
    }
}
