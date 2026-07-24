// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Gdx;

class Wonder
{
    protected String sName;
    protected int iPosX;
    protected int iPosY;
    protected int iSinceYear;
    protected int iUntilYear;
    protected Image nImage;
    protected String sWiki;
    protected boolean isAvailable;
    
    protected Wonder(final String sName, final String sImage, final int nPosX, final int nPosY, final int iSinceYear, final int iUntilYear, final String sWiki) {
        this.sName = null;
        this.isAvailable = true;
        this.sName = sName;
        this.iSinceYear = iSinceYear;
        this.iUntilYear = iUntilYear;
        this.iPosX = nPosX;
        this.iPosY = nPosY;
        this.sWiki = sWiki;
        try {
            this.nImage = new Image(new Texture(Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "wonders/" + "images/" + sImage)), Texture.TextureFilter.Linear);
        }
        catch (IndexOutOfBoundsException ex) {
            this.nImage = new Image(new Texture(Gdx.files.internal("UI/pix")), Texture.TextureFilter.Linear);
        }
        catch (NullPointerException ex2) {
            this.nImage = new Image(new Texture(Gdx.files.internal("UI/pix")), Texture.TextureFilter.Linear);
        }
        catch (GdxRuntimeException ex3) {
            this.nImage = new Image(new Texture(Gdx.files.internal("UI/pix")), Texture.TextureFilter.Linear);
        }
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale) {
        this.draw(oSB, nProvinceID, nScale, new Color(1.0f, 1.0f, 1.0f, 0.85f), Images.mount);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final int nImageID) {
        this.draw(oSB, nProvinceID, nScale, new Color(1.0f, 1.0f, 1.0f, 0.85f), nImageID);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final Color nColor) {
        this.draw(oSB, nProvinceID, nScale, nColor, Images.mount);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nProvinceID, final float nScale, final Color nColor, final int nImageID) {
        this.nImage.draw(oSB, (int)((this.iPosX * CFG.map.getMapBG().getMapScale() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - this.nImage.getWidth() / 2), (int)((this.iPosY * CFG.map.getMapBG().getMapScale() + CFG.map.getMapCoordinates().getPosY()) * nScale) - this.nImage.getHeight() / 2);
    }
    
    protected final void dispose() {
        try {
            this.nImage.dispose();
            this.nImage = null;
        }
        catch (NullPointerException ex) {}
        catch (GdxRuntimeException ex2) {}
    }
}
