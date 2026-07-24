// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Menu_GameEditor_Lines extends SliderMenu
{
    private List<Image> lImages;
    private List<Boolean> lFlipX;
    
    protected Menu_GameEditor_Lines() {
        this.lImages = new ArrayList<Image>();
        this.lFlipX = new ArrayList<Boolean>();
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, CFG.PADDING, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        final FileHandle tempFileT = Gdx.files.internal("game/lines/Age_of_Civilizations");
        final String tempT = tempFileT.readString();
        final String[] tagsSPLITED = tempT.split(";");
        for (int i = 0; i < tagsSPLITED.length; ++i) {
            final FileHandle tGameData = Gdx.files.internal("game/lines/" + tagsSPLITED[i]);
            try {
                CFG.editorLine_GameData = (Line_GameData)CFG.deserialize(tGameData.readBytes());
                if (CFG.editorLine_GameData.getRapeatImage()) {
                    this.lImages.add(new Image(new Texture(Gdx.files.internal("game/lines/" + CFG.editorLine_GameData.getImageName() + ".png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat));
                }
                else {
                    this.lImages.add(new Image(new Texture(Gdx.files.internal("game/lines/" + CFG.editorLine_GameData.getImageName() + ".png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
                }
                this.lFlipX.add(CFG.editorLine_GameData.getFlipX());
                menuElements.add(new Button_Menu_LR("", (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * (i + 1) + CFG.PADDING * (i + 2), CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
            }
            catch (ClassNotFoundException ex) {}
            catch (IOException ex2) {}
            catch (GdxRuntimeException ex3) {}
        }
        this.initMenu(null, 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4 - CFG.BUTTON_HEIGHT - CFG.PADDING, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("AddNewStyle"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        try {
            for (int i = 0; i < this.getMenuElementsSize() - 1; ++i) {
                this.lImages.get(i).draw2(oSB, this.getPosX() + this.getMenuElement(i + 1).getPosX() + this.getMenuElement(i + 1).getWidth() / 2 - this.getMenuElement(i + 1).getWidth() / 4 + iTranslateX, this.getMenuPosY() + this.getMenuElement(i + 1).getPosY() + this.getMenuElement(i + 1).getHeight() / 2 - this.lImages.get(i).getHeight() / 2 - this.lImages.get(i).getHeight(), this.getMenuElement(i + 1).getWidth() / 2, this.lImages.get(i).getHeight(), this.lFlipX.get(i), false);
            }
        }
        catch (NullPointerException ex) {}
        catch (IndexOutOfBoundsException ex2) {}
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                (CFG.editorLine_GameData = new Line_GameData()).setImageName("");
                CFG.menuManager.setViewID(Menu.eGAME_EDITOR_LINES_EDIT);
                this.onBackPressed();
                break;
            }
            default: {
                final FileHandle tempFileT = Gdx.files.internal("game/lines/Age_of_Civilizations");
                final String tempT = tempFileT.readString();
                final String[] tagsSPLITED = tempT.split(";");
                final FileHandle tGameData = Gdx.files.internal("game/lines/" + tagsSPLITED[iID - 1]);
                try {
                    CFG.editorLine_GameData = (Line_GameData)CFG.deserialize(tGameData.readBytes());
                    CFG.menuManager.setViewID(Menu.eGAME_EDITOR_LINES_EDIT);
                    this.onBackPressed();
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
                catch (GdxRuntimeException ex3) {}
                break;
            }
        }
    }
    
    @Override
    protected void onBackPressed() {
        for (int i = 0; i < this.lImages.size(); ++i) {
            this.lImages.get(i).getTexture().dispose();
            this.lImages.set(i, null);
        }
        this.lImages.clear();
        this.lImages = null;
        this.lFlipX.clear();
    }
}
