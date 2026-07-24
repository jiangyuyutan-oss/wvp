// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class ReligionManager
{
    private List<String> lReligionsNames;
    private List<String> lReligionsTags;
    private List<Color> lReligionsColors;
    private List<Image> lReligionsIcons;
    private int iReligionsSize;
    
    protected ReligionManager() {
        this.iReligionsSize = 0;
        this.loadReligions();
    }
    
    protected final void loadReligions() {
        if (this.lReligionsIcons != null && this.lReligionsIcons.size() > 0) {
            for (int i = 0; i < this.lReligionsIcons.size(); ++i) {
                this.lReligionsIcons.get(i).getTexture().dispose();
                this.lReligionsIcons.remove(i--);
            }
        }
        this.lReligionsNames = new ArrayList<String>();
        this.lReligionsTags = new ArrayList<String>();
        this.lReligionsColors = new ArrayList<Color>();
        this.lReligionsIcons = new ArrayList<Image>();
        final List<String> tempTags = CFG.getFileNames("game/religions/");
        this.iReligionsSize = tempTags.size();
        for (int j = 0; j < this.iReligionsSize; ++j) {
            final FileHandle fileData = Gdx.files.internal("game/religions/" + tempTags.get(j));
            try {
                final Religion_GameData tempData = (Religion_GameData)CFG.deserialize(fileData.readBytes());
                this.lReligionsNames.add(CFG.langManager.get(tempData.getName()));
                this.lReligionsTags.add(tempTags.get(j));
                this.lReligionsColors.add(new Color(tempData.getColor().getR(), tempData.getColor().getG(), tempData.getColor().getB(), (float)CFG.settingsManager.PROVINCE_ALPHA));
                try {
                    this.lReligionsIcons.add(new Image(new Texture(Gdx.files.internal("UI/icons/religions/" + tempData.getIconName() + ".png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear));
                }
                catch (GdxRuntimeException ex) {
                    this.lReligionsIcons.add(new Image(new Texture(Gdx.files.internal("UI/icons/religions/notfound.png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear));
                }
            }
            catch (ClassNotFoundException ex2) {}
            catch (IOException ex3) {}
        }
    }
    
    protected final void saveReligionData() {
    }
    
    protected final String getReligionName(final int i) {
        return this.lReligionsNames.get(i);
    }
    
    protected final String getReligionTag(final int i) {
        return this.lReligionsTags.get(i);
    }
    
    protected final Color getReligionColor(final int i) {
        return this.lReligionsColors.get(i);
    }
    
    protected final Image getReligionIcon(final int i) {
        return this.lReligionsIcons.get(i);
    }
    
    protected final int getReligionsSize() {
        return this.iReligionsSize;
    }
}
