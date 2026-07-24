// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx;

import com.badlogic.gdx.utils.Array;

public class InputMultiplexer implements InputProcessor
{
    private Array<InputProcessor> processors;
    
    public InputMultiplexer() {
        this.processors = new Array<InputProcessor>(4);
    }
    
    public InputMultiplexer(final InputProcessor... processors) {
        this.processors = new Array<InputProcessor>(4);
        for (int i = 0; i < processors.length; ++i) {
            this.processors.add(processors[i]);
        }
    }
    
    public void addProcessor(final int index, final InputProcessor processor) {
        if (processor == null) {
            throw new NullPointerException("processor cannot be null");
        }
        this.processors.insert(index, processor);
    }
    
    public void removeProcessor(final int index) {
        this.processors.removeIndex(index);
    }
    
    public void addProcessor(final InputProcessor processor) {
        if (processor == null) {
            throw new NullPointerException("processor cannot be null");
        }
        this.processors.add(processor);
    }
    
    public void removeProcessor(final InputProcessor processor) {
        this.processors.removeValue(processor, true);
    }
    
    public int size() {
        return this.processors.size;
    }
    
    public void clear() {
        this.processors.clear();
    }
    
    public void setProcessors(final Array<InputProcessor> processors) {
        this.processors = processors;
    }
    
    public Array<InputProcessor> getProcessors() {
        return this.processors;
    }
    
    @Override
    public boolean keyDown(final int keycode) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).keyDown(keycode)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean keyUp(final int keycode) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).keyUp(keycode)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean keyTyped(final char character) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).keyTyped(character)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean touchDown(final int screenX, final int screenY, final int pointer, final int button) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).touchDown(screenX, screenY, pointer, button)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean touchUp(final int screenX, final int screenY, final int pointer, final int button) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).touchUp(screenX, screenY, pointer, button)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean touchDragged(final int screenX, final int screenY, final int pointer) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).touchDragged(screenX, screenY, pointer)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean mouseMoved(final int screenX, final int screenY) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).mouseMoved(screenX, screenY)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean scrolled(final int amount) {
        for (int i = 0, n = this.processors.size; i < n; ++i) {
            if (this.processors.get(i).scrolled(amount)) {
                return true;
            }
        }
        return false;
    }
}
