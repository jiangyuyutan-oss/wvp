// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import java.util.List;

class ImageManager
{
    private static List<Image> images;
    
    protected static final int addImage(final String imageName) {
        return addImage(imageName, Texture.TextureFilter.Linear);
    }
    
    protected static final int addImage(final String imageName, final Texture.TextureFilter nTextureFilter) {
        return addImage(imageName, Pixmap.Format.RGBA8888, nTextureFilter);
    }
    
    protected static final int addImage(final String imageName, final Pixmap.Format nFormat, final Texture.TextureFilter nTextureFilter) {
        ImageManager.images.add(new Image(new Texture(Gdx.files.internal(imageName), nFormat, true), nTextureFilter));
        return ImageManager.images.size() - 1;
    }
    
    protected static final int addImage(final String imageName, final Pixmap.Format nFormat, final Texture.TextureFilter nTextureFilter, final Texture.TextureWrap nTextureWrap) {
        ImageManager.images.add(new Image(new Texture(Gdx.files.internal(imageName), nFormat, true), nTextureFilter, nTextureWrap));
        return ImageManager.images.size() - 1;
    }
    
    protected static final Image getImage(final int ID) {
        return ImageManager.images.get(ID);
    }
    
    protected static final int getImagesSize() {
        return ImageManager.images.size();
    }
    
    static {
        ImageManager.images = new ArrayList<Image>();
    }
}
