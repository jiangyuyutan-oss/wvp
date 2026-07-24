// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import javax.swing.JFrame;
import java.awt.Image;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import javax.swing.JDialog;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.Icon;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.Container;
import javax.swing.OverlayLayout;
import java.awt.LayoutManager;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import java.awt.AWTException;
import java.awt.HeadlessException;
import java.awt.GraphicsEnvironment;
import java.util.ArrayList;
import java.awt.Robot;
import java.awt.Canvas;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.utils.IntSet;
import java.util.List;
import com.badlogic.gdx.utils.Pool;
import java.awt.event.KeyListener;
import java.awt.event.MouseWheelListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import com.badlogic.gdx.Input;

public class LwjglAWTInput implements Input, MouseMotionListener, MouseListener, MouseWheelListener, KeyListener
{
    Pool<KeyEvent> usedKeyEvents;
    Pool<TouchEvent> usedTouchEvents;
    private final LwjglAWTCanvas lwjglAwtCanvas;
    List<KeyEvent> keyEvents;
    List<TouchEvent> touchEvents;
    int touchX;
    int touchY;
    int deltaX;
    int deltaY;
    boolean touchDown;
    boolean justTouched;
    int keyCount;
    boolean[] keys;
    boolean keyJustPressed;
    boolean[] justPressedKeys;
    IntSet pressedButtons;
    InputProcessor processor;
    Canvas canvas;
    boolean catched;
    Robot robot;
    long currentEventTimeStamp;
    
    public LwjglAWTInput(final LwjglAWTCanvas lwjglAwtCanvas) {
        this.usedKeyEvents = new Pool<KeyEvent>(16, 1000) {
            @Override
            protected KeyEvent newObject() {
                return new KeyEvent();
            }
        };
        this.usedTouchEvents = new Pool<TouchEvent>(16, 1000) {
            @Override
            protected TouchEvent newObject() {
                return new TouchEvent();
            }
        };
        this.keyEvents = new ArrayList<KeyEvent>();
        this.touchEvents = new ArrayList<TouchEvent>();
        this.touchX = 0;
        this.touchY = 0;
        this.deltaX = 0;
        this.deltaY = 0;
        this.touchDown = false;
        this.justTouched = false;
        this.keyCount = 0;
        this.keys = new boolean[256];
        this.keyJustPressed = false;
        this.justPressedKeys = new boolean[256];
        this.pressedButtons = new IntSet();
        this.catched = false;
        this.robot = null;
        this.lwjglAwtCanvas = lwjglAwtCanvas;
        this.setListeners(lwjglAwtCanvas.getCanvas());
        try {
            this.robot = new Robot(GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice());
        }
        catch (HeadlessException ex) {}
        catch (AWTException ex2) {}
    }
    
    public void setListeners(final Canvas canvas) {
        if (this.canvas != null) {
            canvas.removeMouseListener(this);
            canvas.removeMouseMotionListener(this);
            canvas.removeMouseWheelListener(this);
            canvas.removeKeyListener(this);
        }
        canvas.addMouseListener(this);
        canvas.addMouseMotionListener(this);
        canvas.addMouseWheelListener(this);
        canvas.addKeyListener(this);
        canvas.setFocusTraversalKeysEnabled(false);
        this.canvas = canvas;
    }
    
    @Override
    public float getAccelerometerX() {
        return 0.0f;
    }
    
    @Override
    public float getAccelerometerY() {
        return 0.0f;
    }
    
    @Override
    public float getAccelerometerZ() {
        return 0.0f;
    }
    
    @Override
    public void getTextInput(final TextInputListener listener, final String title, final String text, final String hint) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                final JPanel panel = new JPanel(new FlowLayout());
                final JPanel textPanel = new JPanel() {
                    @Override
                    public boolean isOptimizedDrawingEnabled() {
                        return false;
                    }
                };
                textPanel.setLayout(new OverlayLayout(textPanel));
                panel.add(textPanel);
                final JTextField textField = new JTextField(20);
                textField.setText(text);
                textField.setAlignmentX(0.0f);
                textPanel.add(textField);
                final JLabel placeholderLabel = new JLabel(hint);
                placeholderLabel.setForeground(Color.GRAY);
                placeholderLabel.setAlignmentX(0.0f);
                textPanel.add(placeholderLabel, 0);
                textField.getDocument().addDocumentListener(new DocumentListener() {
                    @Override
                    public void removeUpdate(final DocumentEvent arg0) {
                        this.updated();
                    }
                    
                    @Override
                    public void insertUpdate(final DocumentEvent arg0) {
                        this.updated();
                    }
                    
                    @Override
                    public void changedUpdate(final DocumentEvent arg0) {
                        this.updated();
                    }
                    
                    private void updated() {
                        if (textField.getText().length() == 0) {
                            placeholderLabel.setVisible(true);
                        }
                        else {
                            placeholderLabel.setVisible(false);
                        }
                    }
                });
                final JOptionPane pane = new JOptionPane(panel, 3, 2, null, null, null);
                pane.setInitialValue(null);
                pane.setComponentOrientation(JOptionPane.getRootFrame().getComponentOrientation());
                final Border border = textField.getBorder();
                placeholderLabel.setBorder(new EmptyBorder(border.getBorderInsets(textField)));
                final JDialog dialog = pane.createDialog(null, title);
                pane.selectInitialValue();
                dialog.addWindowFocusListener(new WindowFocusListener() {
                    @Override
                    public void windowLostFocus(final WindowEvent arg0) {
                    }
                    
                    @Override
                    public void windowGainedFocus(final WindowEvent arg0) {
                        textField.requestFocusInWindow();
                    }
                });
                dialog.setVisible(true);
                dialog.dispose();
                final Object selectedValue = pane.getValue();
                if (selectedValue != null && selectedValue instanceof Integer && (int)selectedValue == 0) {
                    listener.input(textField.getText());
                }
                else {
                    listener.canceled();
                }
            }
        });
    }
    
    @Override
    public int getX() {
        return this.touchX;
    }
    
    @Override
    public int getX(final int pointer) {
        if (pointer == 0) {
            return this.touchX;
        }
        return 0;
    }
    
    @Override
    public int getY() {
        return this.touchY;
    }
    
    @Override
    public int getY(final int pointer) {
        if (pointer == 0) {
            return this.touchY;
        }
        return 0;
    }
    
    @Override
    public synchronized boolean isKeyPressed(final int key) {
        if (key == -1) {
            return this.keyCount > 0;
        }
        return key >= 0 && key <= 255 && this.keys[key];
    }
    
    @Override
    public synchronized boolean isKeyJustPressed(final int key) {
        if (key == -1) {
            return this.keyJustPressed;
        }
        return key >= 0 && key <= 255 && this.justPressedKeys[key];
    }
    
    @Override
    public boolean isTouched() {
        return this.touchDown;
    }
    
    @Override
    public boolean isTouched(final int pointer) {
        return pointer == 0 && this.touchDown;
    }
    
    void processEvents() {
        synchronized (this) {
            this.justTouched = false;
            if (this.keyJustPressed) {
                this.keyJustPressed = false;
                for (int i = 0; i < this.justPressedKeys.length; ++i) {
                    this.justPressedKeys[i] = false;
                }
            }
            if (this.processor != null) {
                final InputProcessor processor = this.processor;
                for (int len = this.keyEvents.size(), j = 0; j < len; ++j) {
                    final KeyEvent e = this.keyEvents.get(j);
                    this.currentEventTimeStamp = e.timeStamp;
                    switch (e.type) {
                        case 0: {
                            processor.keyDown(e.keyCode);
                            this.keyJustPressed = true;
                            this.justPressedKeys[e.keyCode] = true;
                            break;
                        }
                        case 1: {
                            processor.keyUp(e.keyCode);
                            break;
                        }
                        case 2: {
                            processor.keyTyped(e.keyChar);
                            break;
                        }
                    }
                    this.usedKeyEvents.free(e);
                }
                for (int len = this.touchEvents.size(), j = 0; j < len; ++j) {
                    final TouchEvent e2 = this.touchEvents.get(j);
                    this.currentEventTimeStamp = e2.timeStamp;
                    switch (e2.type) {
                        case 0: {
                            processor.touchDown(e2.x, e2.y, e2.pointer, e2.button);
                            this.justTouched = true;
                            break;
                        }
                        case 1: {
                            processor.touchUp(e2.x, e2.y, e2.pointer, e2.button);
                            break;
                        }
                        case 2: {
                            processor.touchDragged(e2.x, e2.y, e2.pointer);
                            break;
                        }
                        case 3: {
                            processor.mouseMoved(e2.x, e2.y);
                            break;
                        }
                        case 4: {
                            processor.scrolled(e2.scrollAmount);
                            break;
                        }
                    }
                    this.usedTouchEvents.free(e2);
                }
            }
            else {
                for (int len2 = this.touchEvents.size(), k = 0; k < len2; ++k) {
                    final TouchEvent event = this.touchEvents.get(k);
                    if (event.type == 0) {
                        this.justTouched = true;
                    }
                    this.usedTouchEvents.free(event);
                }
                for (int len2 = this.keyEvents.size(), k = 0; k < len2; ++k) {
                    this.usedKeyEvents.free(this.keyEvents.get(k));
                }
            }
            if (this.touchEvents.size() == 0) {
                this.deltaX = 0;
                this.deltaY = 0;
            }
            this.keyEvents.clear();
            this.touchEvents.clear();
        }
    }
    
    @Override
    public void setCatchBackKey(final boolean catchBack) {
    }
    
    @Override
    public boolean isCatchBackKey() {
        return false;
    }
    
    @Override
    public void setCatchMenuKey(final boolean catchMenu) {
    }
    
    @Override
    public boolean isCatchMenuKey() {
        return false;
    }
    
    @Override
    public void setOnscreenKeyboardVisible(final boolean visible) {
    }
    
    @Override
    public void mouseDragged(final MouseEvent e) {
        synchronized (this) {
            final TouchEvent event = this.usedTouchEvents.obtain();
            event.pointer = 0;
            event.x = e.getX();
            event.y = e.getY();
            event.type = 2;
            event.timeStamp = System.nanoTime();
            this.touchEvents.add(event);
            this.deltaX = event.x - this.touchX;
            this.deltaY = event.y - this.touchY;
            this.touchX = event.x;
            this.touchY = event.y;
            this.checkCatched(e);
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    @Override
    public void mouseMoved(final MouseEvent e) {
        synchronized (this) {
            final TouchEvent event = this.usedTouchEvents.obtain();
            event.pointer = 0;
            event.x = e.getX();
            event.y = e.getY();
            event.type = 3;
            event.timeStamp = System.nanoTime();
            this.touchEvents.add(event);
            this.deltaX = event.x - this.touchX;
            this.deltaY = event.y - this.touchY;
            this.touchX = event.x;
            this.touchY = event.y;
            this.checkCatched(e);
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    @Override
    public void mouseClicked(final MouseEvent arg0) {
    }
    
    @Override
    public void mouseEntered(final MouseEvent e) {
        this.touchX = e.getX();
        this.touchY = e.getY();
        this.checkCatched(e);
        this.lwjglAwtCanvas.graphics.requestRendering();
    }
    
    @Override
    public void mouseExited(final MouseEvent e) {
        this.checkCatched(e);
        this.lwjglAwtCanvas.graphics.requestRendering();
    }
    
    private void checkCatched(final MouseEvent e) {
        if (this.catched && this.robot != null && this.canvas.isShowing()) {
            final int x = Math.max(0, Math.min(e.getX(), this.canvas.getWidth()) - 1) + this.canvas.getLocationOnScreen().x;
            final int y = Math.max(0, Math.min(e.getY(), this.canvas.getHeight()) - 1) + this.canvas.getLocationOnScreen().y;
            if (e.getX() < 0 || e.getX() >= this.canvas.getWidth() || e.getY() < 0 || e.getY() >= this.canvas.getHeight()) {
                this.robot.mouseMove(x, y);
            }
        }
    }
    
    private int toGdxButton(final int swingButton) {
        if (swingButton == 1) {
            return 0;
        }
        if (swingButton == 2) {
            return 2;
        }
        if (swingButton == 3) {
            return 1;
        }
        return 0;
    }
    
    @Override
    public void mousePressed(final MouseEvent e) {
        synchronized (this) {
            final TouchEvent event = this.usedTouchEvents.obtain();
            event.pointer = 0;
            event.x = e.getX();
            event.y = e.getY();
            event.type = 0;
            event.button = this.toGdxButton(e.getButton());
            event.timeStamp = System.nanoTime();
            this.touchEvents.add(event);
            this.deltaX = event.x - this.touchX;
            this.deltaY = event.y - this.touchY;
            this.touchX = event.x;
            this.touchY = event.y;
            this.touchDown = true;
            this.pressedButtons.add(event.button);
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    @Override
    public void mouseReleased(final MouseEvent e) {
        synchronized (this) {
            final TouchEvent event = this.usedTouchEvents.obtain();
            event.pointer = 0;
            event.x = e.getX();
            event.y = e.getY();
            event.button = this.toGdxButton(e.getButton());
            event.type = 1;
            event.timeStamp = System.nanoTime();
            this.touchEvents.add(event);
            this.deltaX = event.x - this.touchX;
            this.deltaY = event.y - this.touchY;
            this.touchX = event.x;
            this.touchY = event.y;
            this.pressedButtons.remove(event.button);
            if (this.pressedButtons.size == 0) {
                this.touchDown = false;
            }
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    @Override
    public void mouseWheelMoved(final MouseWheelEvent e) {
        synchronized (this) {
            final TouchEvent event = this.usedTouchEvents.obtain();
            event.pointer = 0;
            event.type = 4;
            event.scrollAmount = e.getWheelRotation();
            event.timeStamp = System.nanoTime();
            this.touchEvents.add(event);
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    @Override
    public void keyPressed(final java.awt.event.KeyEvent e) {
        synchronized (this) {
            final KeyEvent event = this.usedKeyEvents.obtain();
            event.keyChar = '\0';
            event.keyCode = translateKeyCode(e.getKeyCode());
            event.type = 0;
            event.timeStamp = System.nanoTime();
            this.keyEvents.add(event);
            if (!this.keys[event.keyCode]) {
                ++this.keyCount;
                this.keys[event.keyCode] = true;
            }
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    @Override
    public void keyReleased(final java.awt.event.KeyEvent e) {
        synchronized (this) {
            final KeyEvent event = this.usedKeyEvents.obtain();
            event.keyChar = '\0';
            event.keyCode = translateKeyCode(e.getKeyCode());
            event.type = 1;
            event.timeStamp = System.nanoTime();
            this.keyEvents.add(event);
            if (this.keys[event.keyCode]) {
                --this.keyCount;
                this.keys[event.keyCode] = false;
            }
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    @Override
    public void keyTyped(final java.awt.event.KeyEvent e) {
        synchronized (this) {
            final KeyEvent event = this.usedKeyEvents.obtain();
            event.keyChar = e.getKeyChar();
            event.keyCode = 0;
            event.type = 2;
            event.timeStamp = System.nanoTime();
            this.keyEvents.add(event);
            this.lwjglAwtCanvas.graphics.requestRendering();
        }
    }
    
    protected static int translateKeyCode(final int keyCode) {
        switch (keyCode) {
            case 107: {
                return 81;
            }
            case 109: {
                return 69;
            }
            case 48: {
                return 7;
            }
            case 49: {
                return 8;
            }
            case 50: {
                return 9;
            }
            case 51: {
                return 10;
            }
            case 52: {
                return 11;
            }
            case 53: {
                return 12;
            }
            case 54: {
                return 13;
            }
            case 55: {
                return 14;
            }
            case 56: {
                return 15;
            }
            case 57: {
                return 16;
            }
            case 65: {
                return 29;
            }
            case 66: {
                return 30;
            }
            case 67: {
                return 31;
            }
            case 68: {
                return 32;
            }
            case 69: {
                return 33;
            }
            case 70: {
                return 34;
            }
            case 71: {
                return 35;
            }
            case 72: {
                return 36;
            }
            case 73: {
                return 37;
            }
            case 74: {
                return 38;
            }
            case 75: {
                return 39;
            }
            case 76: {
                return 40;
            }
            case 77: {
                return 41;
            }
            case 78: {
                return 42;
            }
            case 79: {
                return 43;
            }
            case 80: {
                return 44;
            }
            case 81: {
                return 45;
            }
            case 82: {
                return 46;
            }
            case 83: {
                return 47;
            }
            case 84: {
                return 48;
            }
            case 85: {
                return 49;
            }
            case 86: {
                return 50;
            }
            case 87: {
                return 51;
            }
            case 88: {
                return 52;
            }
            case 89: {
                return 53;
            }
            case 90: {
                return 54;
            }
            case 18: {
                return 57;
            }
            case 65406: {
                return 58;
            }
            case 92: {
                return 73;
            }
            case 44: {
                return 55;
            }
            case 127: {
                return 112;
            }
            case 37: {
                return 21;
            }
            case 39: {
                return 22;
            }
            case 38: {
                return 19;
            }
            case 40: {
                return 20;
            }
            case 10: {
                return 66;
            }
            case 36: {
                return 3;
            }
            case 45: {
                return 69;
            }
            case 46: {
                return 56;
            }
            case 521: {
                return 81;
            }
            case 59: {
                return 74;
            }
            case 16: {
                return 59;
            }
            case 47: {
                return 76;
            }
            case 32: {
                return 62;
            }
            case 9: {
                return 61;
            }
            case 8: {
                return 67;
            }
            case 17: {
                return 129;
            }
            case 27: {
                return 131;
            }
            case 35: {
                return 132;
            }
            case 155: {
                return 133;
            }
            case 33: {
                return 92;
            }
            case 34: {
                return 93;
            }
            case 112: {
                return 244;
            }
            case 113: {
                return 245;
            }
            case 114: {
                return 246;
            }
            case 115: {
                return 247;
            }
            case 116: {
                return 248;
            }
            case 117: {
                return 249;
            }
            case 118: {
                return 250;
            }
            case 119: {
                return 251;
            }
            case 120: {
                return 252;
            }
            case 121: {
                return 253;
            }
            case 122: {
                return 254;
            }
            case 123: {
                return 255;
            }
            case 513: {
                return 243;
            }
            case 96: {
                return 7;
            }
            case 97: {
                return 8;
            }
            case 98: {
                return 9;
            }
            case 99: {
                return 10;
            }
            case 100: {
                return 11;
            }
            case 101: {
                return 12;
            }
            case 102: {
                return 13;
            }
            case 103: {
                return 14;
            }
            case 104: {
                return 15;
            }
            case 105: {
                return 16;
            }
            default: {
                return 0;
            }
        }
    }
    
    @Override
    public void setInputProcessor(final InputProcessor processor) {
        synchronized (this) {
            this.processor = processor;
        }
    }
    
    @Override
    public InputProcessor getInputProcessor() {
        return this.processor;
    }
    
    @Override
    public void vibrate(final int milliseconds) {
    }
    
    @Override
    public boolean justTouched() {
        return this.justTouched;
    }
    
    @Override
    public boolean isButtonPressed(final int button) {
        return this.pressedButtons.contains(button);
    }
    
    @Override
    public void vibrate(final long[] pattern, final int repeat) {
    }
    
    @Override
    public void cancelVibrate() {
    }
    
    @Override
    public float getAzimuth() {
        return 0.0f;
    }
    
    @Override
    public float getPitch() {
        return 0.0f;
    }
    
    @Override
    public float getRoll() {
        return 0.0f;
    }
    
    @Override
    public boolean isPeripheralAvailable(final Peripheral peripheral) {
        return peripheral == Peripheral.HardwareKeyboard;
    }
    
    @Override
    public int getRotation() {
        return 0;
    }
    
    @Override
    public Orientation getNativeOrientation() {
        return Orientation.Landscape;
    }
    
    @Override
    public void setCursorCatched(final boolean catched) {
        this.catched = catched;
        this.showCursor(!catched);
    }
    
    private void showCursor(final boolean visible) {
        if (!visible) {
            final Toolkit t = Toolkit.getDefaultToolkit();
            final Image i = new BufferedImage(1, 1, 2);
            final Cursor noCursor = t.createCustomCursor(i, new Point(0, 0), "none");
            final JFrame frame = findJFrame(this.canvas);
            frame.setCursor(noCursor);
        }
        else {
            final JFrame frame2 = findJFrame(this.canvas);
            frame2.setCursor(Cursor.getDefaultCursor());
        }
    }
    
    protected static JFrame findJFrame(final Component component) {
        for (Container parent = component.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof JFrame) {
                return (JFrame)parent;
            }
        }
        return null;
    }
    
    @Override
    public boolean isCursorCatched() {
        return this.catched;
    }
    
    @Override
    public int getDeltaX() {
        return this.deltaX;
    }
    
    @Override
    public int getDeltaX(final int pointer) {
        if (pointer == 0) {
            return this.deltaX;
        }
        return 0;
    }
    
    @Override
    public int getDeltaY() {
        return this.deltaY;
    }
    
    @Override
    public int getDeltaY(final int pointer) {
        if (pointer == 0) {
            return this.deltaY;
        }
        return 0;
    }
    
    @Override
    public void setCursorPosition(final int x, final int y) {
        if (this.robot != null) {
            this.robot.mouseMove(this.canvas.getLocationOnScreen().x + x, this.canvas.getLocationOnScreen().y + y);
        }
    }
    
    @Override
    public long getCurrentEventTime() {
        return this.currentEventTimeStamp;
    }
    
    @Override
    public void getRotationMatrix(final float[] matrix) {
    }
    
    @Override
    public float getGyroscopeX() {
        return 0.0f;
    }
    
    @Override
    public float getGyroscopeY() {
        return 0.0f;
    }
    
    @Override
    public float getGyroscopeZ() {
        return 0.0f;
    }
    
    class KeyEvent
    {
        static final int KEY_DOWN = 0;
        static final int KEY_UP = 1;
        static final int KEY_TYPED = 2;
        long timeStamp;
        int type;
        int keyCode;
        char keyChar;
    }
    
    class TouchEvent
    {
        static final int TOUCH_DOWN = 0;
        static final int TOUCH_UP = 1;
        static final int TOUCH_DRAGGED = 2;
        static final int TOUCH_MOVED = 3;
        static final int TOUCH_SCROLLED = 4;
        long timeStamp;
        int type;
        int x;
        int y;
        int pointer;
        int button;
        int scrollAmount;
    }
}
