// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Gdx;
import java.io.Serializable;

public class Flag_OverlayImage implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iOverlayID;
    protected Image imageOverlay;
    
    protected Flag_OverlayImage(final int iOverlayID) {
        this.iOverlayID = 0;
        this.iOverlayID = iOverlayID;
        this.imageOverlay = new Image(new Texture(Gdx.files.internal("game/flags_editor/overlays/" + CFG.flagManager.lOverlays.get(iOverlayID).sName + ".png")), Texture.TextureFilter.Linear);
    }
}
