// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Menu_SelectLanguage extends SliderMenu
{
    private List<Image> lFlags;
    private String sText;
    private int iTextWidth;
    
    protected Menu_SelectLanguage() {
        this.lFlags = null;
        this.sText = null;
        this.iTextWidth = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.lFlags = new ArrayList<Image>();
        try {
            final FileHandle tempFileT = Gdx.files.internal("game/languages/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            final String[] tagsSPLITED = tempT.split(";");
            final int tPosX = (CFG.GAME_WIDTH - ImageManager.getImage(Images.top_flag_frame).getWidth() * (tagsSPLITED.length / 2) - CFG.PADDING * tagsSPLITED.length) / 2;
            final int tPosY = CFG.GAME_HEIGHT * 3 / 5 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2;
            int tX = tPosX + CFG.PADDING;
            for (int i = 0; i < tagsSPLITED.length; i += 2) {
                menuElements.add(new Button_Flag_JustFrame(tX, tPosY, true) {
                    @Override
                    protected int getSFX() {
                        return SoundsManager.SOUND_CLICK3;
                    }
                });
                tX += ImageManager.getImage(Images.top_flag_frame).getWidth() + CFG.PADDING * 2;
                try {
                    this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/flagsH/" + tagsSPLITED[i + 1] + ".png")), Texture.TextureFilter.Nearest));
                }
                catch (GdxRuntimeException ex) {
                    try {
                        this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/" + tagsSPLITED[i + 1] + ".png")), Texture.TextureFilter.Nearest));
                    }
                    catch (GdxRuntimeException e) {
                        this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/ran.png")), Texture.TextureFilter.Nearest));
                    }
                    catch (OutOfMemoryError outOfMemoryError) {}
                }
                catch (OutOfMemoryError outOfMemoryError2) {}
            }
            menuElements.add(new Button_Transparent(tX, tPosY, CFG.BUTTON_WIDTH / 2, ImageManager.getImage(Images.top_flag_frame).getHeight(), true));
            tX = CFG.BUTTON_WIDTH / 2;
            if (menuElements.get(0).getPosX() <= 0) {
                for (int i = 0; i < menuElements.size(); ++i) {
                    menuElements.get(i).setPosX(tX);
                    tX += ImageManager.getImage(Images.top_flag_frame).getWidth() + CFG.PADDING * 2;
                }
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            menuElements.add(new Button_Flag_JustFrame(CFG.GAME_WIDTH / 2 - ImageManager.getImage(Images.top_flag_frame).getWidth() / 2, CFG.GAME_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2, true));
        }
        catch (GdxRuntimeException ex3) {
            menuElements.add(new Button_Flag_JustFrame(CFG.GAME_WIDTH / 2 - ImageManager.getImage(Images.top_flag_frame).getWidth() / 2, CFG.GAME_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2, true));
        }
        this.updateLanguage();
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.sText = CFG.langManager.get("SelectLanguage");
        CFG.glyphLayout.setText(CFG.fontMain, this.sText);
        this.iTextWidth = (int)CFG.glyphLayout.width;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        ImageManager.getImage(Images.gradient).draw(oSB, iTranslateX, -ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT / 2);
        ImageManager.getImage(Images.gradient).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT / 2, false, true);
        oSB.setColor(CFG.COLOR_GRADIENT_DARK_BLUE);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getMenuElement(0).getPosY() + this.getMenuElement(0).getHeight() / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, CFG.GAME_WIDTH, ImageManager.getImage(Images.top_flag_frame).getHeight() * 2);
        oSB.setColor(CFG.COLOR_FLAG_FRAME);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getMenuElement(0).getPosY() + this.getMenuElement(0).getHeight() / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, CFG.GAME_WIDTH, 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getMenuElement(0).getPosY() + this.getMenuElement(0).getHeight() / 2 + ImageManager.getImage(Images.top_flag_frame).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, CFG.GAME_WIDTH, 1);
        CFG.drawTextWithShadow(oSB, this.sText, this.getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, this.getMenuElement(0).getPosY() + this.getMenuElement(0).getHeight() / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() - CFG.PADDING - CFG.PADDING / 2 - CFG.TEXT_HEIGHT + iTranslateY, CFG.COLOR_FLAG_FRAME);
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.gameLogo).draw(oSB, CFG.PADDING + iTranslateX, CFG.GAME_HEIGHT - ImageManager.getImage(Images.gameLogo).getHeight() - CFG.PADDING);
        try {
            for (int i = 0; i < this.lFlags.size(); ++i) {
                if (this.getMenuElement(i).getIsInView()) {
                    this.lFlags.get(i).draw(oSB, this.getMenuElement(i).getPosX() + this.getMenuPosX() + iTranslateX, this.getMenuElement(i).getPosY() - this.lFlags.get(i).getHeight() + this.getMenuPosY() + iTranslateY, ImageManager.getImage(Images.top_flag_frame).getWidth(), ImageManager.getImage(Images.top_flag_frame).getHeight());
                }
            }
        }
        catch (NullPointerException ex) {
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.35f));
            for (int j = 0; j < this.getMenuElementsSize(); ++j) {
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getMenuElement(j).getPosX() + this.getMenuPosX() + iTranslateX, this.getMenuElement(j).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getMenuPosY() + iTranslateY, ImageManager.getImage(Images.top_flag_frame).getWidth(), ImageManager.getImage(Images.top_flag_frame).getHeight());
            }
            oSB.setColor(Color.WHITE);
        }
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        if (iID == this.getMenuElementsSize() - 1) {
            return;
        }
        try {
            final FileHandle tempFileT = Gdx.files.internal("game/languages/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            final String[] tagsSPLITED = tempT.split(";");
            CFG.langManager.dispose();
            CFG.langManager = null;
            CFG.langManager = new LanguageManager(tagsSPLITED[iID * 2]);
            CFG.settingsManager.LANGUAGE_TAG = tagsSPLITED[iID * 2];
            CFG.loadFontMain();
            CFG.loadFontBorder();
            CFG.RANDOM_CIVILIZATION = CFG.langManager.get("RandomCivilization");
            CFG.saveSettings();
            if (CFG.VIEW_SHOW_VALUES) {
                CFG.menuManager.updateLanguage();
                CFG.toast.setInView(CFG.langManager.get("LANGUAGENAME"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
        if (CFG.backToMenu == Menu.eMAINMENU) {
            CFG.setDialogType(Dialog.CONFIRM_LANGUAGE);
        }
        else {
            this.onBackPressed();
            Menu_Editor.reloadScenario();
        }
    }
    
    @Override
    protected final void onBackPressed() {
        for (int i = 0; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getCiv(i).setCivName(CFG.langManager.getCiv(CFG.game.getCiv(i).getCivTag()));
        }
        try {
            for (int i = 0; i < this.lFlags.size(); ++i) {
                this.lFlags.get(i).getTexture().dispose();
            }
            this.lFlags.clear();
            this.lFlags = null;
        }
        catch (NullPointerException ex) {
            CFG.exceptionStack(ex);
        }
        CFG.map.getMapCoordinates().centerToRandomMapPosition();
        CFG.menuManager.setViewID(CFG.backToMenu);
        CFG.menuManager.setBackAnimation(true);
        CFG.map.getMapBG().updateWorldMap_Shaders();
    }
}
