// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Editor
{
    private boolean inUse;
    
    Editor() {
        this.inUse = false;
    }
    
    protected void keyDown(final int keycode) {
    }
    
    protected void keyUp(final int keycode) {
    }
    
    protected void touchDown(final int screenX, final int screenY, final int pointer, final int button) {
    }
    
    protected void touchDragged(final int screenX, final int screenY, final int pointer) {
    }
    
    protected void touchUp(final int screenX, final int screenY, final int pointer, final int button) {
    }
    
    protected void draw(final SpriteBatch oSB) {
        CFG.fontMain.getData().setScale(0.9f);
        CFG.glyphLayout.setText(CFG.fontMain, this.toString());
        oSB.setColor(0.08f, 0.012f, 0.038f, 0.95f);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, 0, -ImageManager.getImage(Images.slider_gradient).getHeight(), (int)CFG.glyphLayout.width + CFG.PADDING * 6, (int)CFG.glyphLayout.height + CFG.PADDING * 4);
        oSB.setColor(CFG.COLOR_FLAG_FRAME);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, 0, -ImageManager.getImage(Images.slider_gradient).getHeight() + 1, (int)CFG.glyphLayout.width + CFG.PADDING * 6, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, 0, -ImageManager.getImage(Images.slider_gradient).getHeight() + (int)CFG.glyphLayout.height + CFG.PADDING * 4 - 2, (int)CFG.glyphLayout.width + CFG.PADDING * 6, 1);
        oSB.setColor(Color.WHITE);
        CFG.drawTextWithShadow(oSB, this.toString(), CFG.PADDING, CFG.PADDING * 2, Color.WHITE);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    protected final boolean getInUse() {
        return this.inUse;
    }
    
    protected void setInUse(final boolean inUse) {
        this.inUse = inUse;
    }
    
    @Override
    public String toString() {
        return "EDITOR";
    }
}
