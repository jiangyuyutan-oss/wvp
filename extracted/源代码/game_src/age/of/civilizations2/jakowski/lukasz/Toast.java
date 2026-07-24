// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class Toast
{
    protected static final int TIME_INVIEW_SHORT = 1500;
    protected static final int TIME_INVIEW_STANDARD = 2000;
    protected static final int TIME_INVIEW_LONG = 3000;
    protected static final int TIME_INVIEW_VERY_LONG = 4500;
    protected static final int TIME_INVIEW_VERY_VERY_LONG = 6000;
    private static final float TIME_START_OPACITY_PERCENTAGE = 0.4f;
    private boolean inView;
    private List<String> lMessage;
    private List<Integer> lMessageWidth;
    private List<Color> lMessageColor;
    private int iMessagesSize;
    private int iMaxWidth;
    private int iTimeInView;
    private long lTime;
    private float fAlpha;
    protected static float FONT_SCALE;
    
    protected Toast() {
        this.inView = false;
        this.lMessage = new ArrayList<String>();
        this.lMessageWidth = new ArrayList<Integer>();
        this.lMessageColor = new ArrayList<Color>();
        this.iMessagesSize = 0;
        this.iMaxWidth = 0;
        this.iTimeInView = 2000;
        this.lTime = 0L;
        this.fAlpha = 1.0f;
    }
    
    protected final void draw(final SpriteBatch oSB) {
        if (this.lTime + this.iTimeInView < System.currentTimeMillis()) {
            this.inView = false;
        }
        else if (this.lTime + (int)(this.iTimeInView * 0.4f) < System.currentTimeMillis()) {
            this.fAlpha = CFG.getColorStep(255, 0, (int)(System.currentTimeMillis() - this.lTime - (int)(this.iTimeInView * 0.4f)), this.iTimeInView - (int)(this.iTimeInView * 0.4f));
            if (this.fAlpha < 0.0f) {
                this.fAlpha = 0.0f;
            }
        }
        oSB.setColor(1.0f, 1.0f, 1.0f, this.fAlpha);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() - CFG.PADDING * 3, this.getPosY() - (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1) - CFG.PADDING * 2 - ImageManager.getImage(Images.new_game_box).getHeight(), this.getWidth() + CFG.PADDING * 6 - ImageManager.getImage(Images.new_game_box).getWidth(), (int)Math.ceil((this.getHeight() + CFG.PADDING * 4 + (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1)) / 2.0f));
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() + this.getWidth() + CFG.PADDING * 3 - ImageManager.getImage(Images.new_game_box).getWidth(), this.getPosY() - (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1) - CFG.PADDING * 2 - ImageManager.getImage(Images.new_game_box).getHeight(), ImageManager.getImage(Images.new_game_box).getWidth(), (int)Math.ceil((this.getHeight() + CFG.PADDING * 4 + (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1)) / 2.0f), true, false);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() - CFG.PADDING * 3, this.getPosY() + this.getHeight() + CFG.PADDING * 2 - (int)Math.floor((this.getHeight() + CFG.PADDING * 4 + (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1)) / 2.0f) - ImageManager.getImage(Images.new_game_box).getHeight(), this.getWidth() + CFG.PADDING * 6 - ImageManager.getImage(Images.new_game_box).getWidth(), (int)Math.floor((this.getHeight() + CFG.PADDING * 4 + (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1)) / 2.0f), false, true);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() + this.getWidth() + CFG.PADDING * 3 - ImageManager.getImage(Images.new_game_box).getWidth(), this.getPosY() + this.getHeight() + CFG.PADDING * 2 - (int)Math.floor((this.getHeight() + CFG.PADDING * 4 + (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1)) / 2.0f) - ImageManager.getImage(Images.new_game_box).getHeight(), ImageManager.getImage(Images.new_game_box).getWidth(), (int)Math.floor((this.getHeight() + CFG.PADDING * 4 + (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1)) / 2.0f), true, true);
        CFG.fontMain.getData().setScale(Toast.FONT_SCALE);
        for (int i = 0; i < this.iMessagesSize; ++i) {
            try {
                CFG.drawTextWithShadow(oSB, this.lMessage.get(i), CFG.GAME_WIDTH / 2 - this.lMessageWidth.get(i) / 2, this.getPosY() - (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1 - i), new Color(this.lMessageColor.get(i).r, this.lMessageColor.get(i).g, this.lMessageColor.get(i).b, this.fAlpha));
            }
            catch (IndexOutOfBoundsException ex) {
                CFG.drawText(oSB, this.lMessage.get(i), CFG.GAME_WIDTH / 2 - this.lMessageWidth.get(i) / 2, this.getPosY() - (CFG.TEXT_HEIGHT + CFG.PADDING) * (this.iMessagesSize - 1 - i) + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * Toast.FONT_SCALE) / 2.0f), new Color(0.925f, 0.925f, 0.925f, this.fAlpha));
            }
        }
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(Color.WHITE);
        CFG.setRender_3(true);
    }
    
    private final int getPosX() {
        return CFG.GAME_WIDTH / 2 - this.iMaxWidth / 2;
    }
    
    private final int getPosY() {
        return CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT / 2 - CFG.TEXT_HEIGHT;
    }
    
    private final int getWidth() {
        return this.iMaxWidth;
    }
    
    private final int getHeight() {
        return CFG.TEXT_HEIGHT;
    }
    
    protected final boolean getInView() {
        return this.inView;
    }
    
    protected final void setInView(final boolean inView) {
        this.inView = inView;
    }
    
    protected final void setInView(final String sMessage) {
        this.lMessage.clear();
        this.lMessageWidth.clear();
        this.lMessageColor.clear();
        this.lMessage.add(sMessage);
        CFG.glyphLayout.setText(CFG.fontMain, sMessage);
        this.lMessageWidth.add((int)(CFG.glyphLayout.width * Toast.FONT_SCALE));
        this.iMaxWidth = this.lMessageWidth.get(0);
        this.iMessagesSize = this.lMessage.size();
        this.setInView();
    }
    
    protected final void setInView(final String sMessage, final Color tColor) {
        try {
            this.lMessage.clear();
            this.lMessageWidth.clear();
            this.lMessageColor.clear();
            this.lMessage.add(sMessage);
            this.lMessageColor.add(tColor);
            try {
                CFG.glyphLayout.setText(CFG.fontMain, sMessage);
                this.lMessageWidth.add((int)(CFG.glyphLayout.width * Toast.FONT_SCALE));
            }
            catch (NullPointerException ex) {
                try {
                    CFG.glyphLayout.setText(CFG.fontMain, sMessage);
                    this.lMessageWidth.add((int)(CFG.glyphLayout.width * Toast.FONT_SCALE));
                }
                catch (NullPointerException ex2) {}
            }
            this.iMaxWidth = this.lMessageWidth.get(0);
            this.iMessagesSize = this.lMessage.size();
            this.setInView();
        }
        catch (IndexOutOfBoundsException ex3) {}
    }
    
    protected final void setInView(final List<String> nMessages) {
        this.lMessage.clear();
        this.lMessageWidth.clear();
        this.lMessageColor.clear();
        for (int i = 0; i < nMessages.size(); ++i) {
            this.lMessage.add(nMessages.get(i));
            try {
                CFG.glyphLayout.setText(CFG.fontMain, nMessages.get(i));
                this.lMessageWidth.add((int)(CFG.glyphLayout.width * Toast.FONT_SCALE));
            }
            catch (NullPointerException ex) {
                try {
                    CFG.glyphLayout.setText(CFG.fontMain, nMessages.get(i));
                    this.lMessageWidth.add((int)(CFG.glyphLayout.width * Toast.FONT_SCALE));
                }
                catch (NullPointerException ex2) {}
            }
        }
        this.iMaxWidth = 0;
        this.iMessagesSize = this.lMessage.size();
        for (int i = 0; i < this.iMessagesSize; ++i) {
            if (this.iMaxWidth < this.lMessageWidth.get(i)) {
                this.iMaxWidth = this.lMessageWidth.get(i);
            }
        }
        this.setInView();
    }
    
    protected final void setInView(final List<String> nMessages, final List<Color> nColor) {
        this.lMessage.clear();
        this.lMessageWidth.clear();
        this.lMessageColor = nColor;
        for (int i = 0; i < nMessages.size(); ++i) {
            this.lMessage.add(nMessages.get(i));
            try {
                CFG.glyphLayout.setText(CFG.fontMain, nMessages.get(i));
                this.lMessageWidth.add((int)(CFG.glyphLayout.width * Toast.FONT_SCALE));
            }
            catch (NullPointerException ex) {
                try {
                    CFG.glyphLayout.setText(CFG.fontMain, nMessages.get(i));
                    this.lMessageWidth.add((int)(CFG.glyphLayout.width * Toast.FONT_SCALE));
                }
                catch (NullPointerException ex2) {}
            }
        }
        this.iMaxWidth = 0;
        this.iMessagesSize = this.lMessage.size();
        for (int i = 0; i < this.iMessagesSize; ++i) {
            if (this.iMaxWidth < this.lMessageWidth.get(i)) {
                this.iMaxWidth = this.lMessageWidth.get(i);
            }
        }
        this.setInView();
    }
    
    private final void setInView() {
        this.inView = true;
        this.fAlpha = 1.0f;
        this.lTime = System.currentTimeMillis();
        this.iTimeInView = 2000;
    }
    
    protected final void setTimeInView(final int iTimeInView) {
        this.iTimeInView = iTimeInView;
    }
    
    static {
        Toast.FONT_SCALE = 0.9f;
    }
}
