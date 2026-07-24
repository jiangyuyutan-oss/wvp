// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;
import java.util.List;

public class Menu_ChooseScenario_Title extends SliderMenu
{
    protected static boolean drawBigPreview;
    protected static boolean drawPreview;
    protected static int iPreviewScenarioID;
    private static Image previewImage;
    private static List<String> sTexts;
    private static final int BIGGER_SCALE = 2;
    
    protected Menu_ChooseScenario_Title() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempCenterPosition = (CFG.BUTTON_HEIGHT * 3 - CFG.BUTTON_HEIGHT * 2 - CFG.PADDING) / 2;
        final int nBUTTON_WIDTH = (CFG.isAndroid() && !CFG.LANDSCAPE) ? CFG.BUTTON_WIDTH : (CFG.BUTTON_WIDTH * 2);
        menuElements.add(new Button_Game(null, -1, CFG.GAME_WIDTH - nBUTTON_WIDTH - CFG.PADDING * 2, CFG.PADDING + tempCenterPosition, nBUTTON_WIDTH, true) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_TEXT_CIV_NAME : (this.getClickable() ? CFG.COLOR_TEXT_RANK : new Color(0.674f, 0.09f, 0.066f, 0.5f));
            }
        });
        menuElements.add(new Button_Game(null, -1, CFG.GAME_WIDTH - nBUTTON_WIDTH - CFG.PADDING * 2, tempCenterPosition + CFG.BUTTON_HEIGHT + CFG.PADDING * 2, nBUTTON_WIDTH, true) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_TEXT_CIV_NAME : (this.getClickable() ? CFG.COLOR_TEXT_RANK : new Color(0.674f, 0.09f, 0.066f, 0.5f));
            }
        });
        menuElements.add(new Button_Transparent(CFG.PADDING, CFG.PADDING, CFG.PADDING, CFG.PADDING, true) {
            @Override
            protected int getWidth() {
                try {
                    return (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE);
                }
                catch (NullPointerException ex) {
                    return super.getWidth();
                }
            }
            
            @Override
            protected int getHeight() {
                try {
                    return (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE);
                }
                catch (NullPointerException ex) {
                    return super.getHeight();
                }
            }
        });
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false), 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT * 3 + CFG.PADDING, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("LoadScenario"));
        this.getMenuElement(1).setText(CFG.langManager.get("Back"));
        this.getTitle().setText(CFG.langManager.get("ChooseScenario"));
    }
    
    protected static final void loadPreview(final int nPreviewID) {
        if (Menu_ChooseScenario_Title.iPreviewScenarioID != nPreviewID) {
            Menu_ChooseScenario_Title.iPreviewScenarioID = nPreviewID;
            loadPreview();
        }
    }
    
    protected static final void loadPreview() {
        disposePreview();
        try {
            if (CFG.game.getGameScenarios().getScenarioIsInternal(Menu_ChooseScenario_Title.iPreviewScenarioID)) {
                Menu_ChooseScenario_Title.previewImage = new Image(new Texture(Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.game.getGameScenarios().getScenarioTag(Menu_ChooseScenario_Title.iPreviewScenarioID) + "/" + "preview.png")), Texture.TextureFilter.Linear);
            }
            else {
                Menu_ChooseScenario_Title.previewImage = new Image(new Texture(Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.game.getGameScenarios().getScenarioTag(Menu_ChooseScenario_Title.iPreviewScenarioID) + "/" + "preview.png")), Texture.TextureFilter.Linear);
            }
        }
        catch (GdxRuntimeException ex) {}
        (Menu_ChooseScenario_Title.sTexts = new ArrayList<String>()).add(CFG.langManager.get(CFG.game.getGameScenarios().getScenarioName(Menu_ChooseScenario_Title.iPreviewScenarioID)));
        Menu_ChooseScenario_Title.sTexts.add(CFG.gameAges.getAge(CFG.game.getGameScenarios().getScenarioAge(Menu_ChooseScenario_Title.iPreviewScenarioID)).getName() + " | " + CFG.game.getGameScenarios().getScenarioDay(Menu_ChooseScenario_Title.iPreviewScenarioID) + " " + Game_Calendar.getMonthName(CFG.game.getGameScenarios().getScenarioMonth(Menu_ChooseScenario_Title.iPreviewScenarioID)) + " " + CFG.gameAges.getYear(CFG.game.getGameScenarios().getScenarioYear(Menu_ChooseScenario_Title.iPreviewScenarioID)));
        Menu_ChooseScenario_Title.sTexts.add(CFG.langManager.get("Civilizations") + ": " + CFG.game.getGameScenarios().getNumOfCivs(Menu_ChooseScenario_Title.iPreviewScenarioID));
        Menu_ChooseScenario_Title.sTexts.add(CFG.langManager.get("Events") + ": " + CFG.langManager.get("No"));
        Menu_ChooseScenario_Title.sTexts.add(CFG.langManager.get("Author") + ": " + CFG.game.getGameScenarios().getScenarioAuthor(Menu_ChooseScenario_Title.iPreviewScenarioID));
        if (CFG.game.getGameScenarios().getScenarioWiki(Menu_ChooseScenario_Title.iPreviewScenarioID).length() > 0) {
            Menu_ChooseScenario_Title.sTexts.add(CFG.langManager.get("Wiki") + ": " + CFG.game.getGameScenarios().getScenarioWiki(Menu_ChooseScenario_Title.iPreviewScenarioID).replace('_', ' '));
        }
        Menu_ChooseScenario_Title.drawBigPreview = false;
    }
    
    protected static final void disposePreview() {
        if (Menu_ChooseScenario_Title.previewImage != null) {
            Menu_ChooseScenario_Title.previewImage.getTexture().dispose();
            Menu_ChooseScenario_Title.previewImage = null;
            Menu_ChooseScenario_Title.sTexts.clear();
            Menu_ChooseScenario_Title.sTexts = null;
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.slider_gradient).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() * 3 / 4, this.getHeight() - CFG.PADDING);
        ImageManager.getImage(Images.slider_gradient).draw2(oSB, this.getPosX() + this.getWidth() - this.getWidth() * 3 / 4 + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() * 3 / 4, this.getHeight() - CFG.PADDING, true, false);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.25f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - CFG.PADDING);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.55f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 3 + CFG.PADDING - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - CFG.PADDING - 6);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.3f));
        ImageManager.getImage(Images.patt2).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.patt2).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - CFG.PADDING);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.65f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING * 3);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 3 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING * 3, false, true);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 2 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING - ImageManager.getImage(Images.pix255_255_255).getHeight() - 1 + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + this.getMenuElement(0).getPosX() - CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getMenuElement(1).getPosY() + this.getMenuElement(1).getHeight() - this.getMenuElement(0).getPosY());
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() - 1 + this.getMenuElement(0).getPosX() - CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getMenuElement(1).getPosY() + this.getMenuElement(1).getHeight() - this.getMenuElement(0).getPosY());
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + 1 + this.getMenuElement(0).getPosX() - CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getMenuElement(1).getPosY() + this.getMenuElement(1).getHeight() - this.getMenuElement(0).getPosY());
        oSB.setColor(Color.WHITE);
        if (Menu_ChooseScenario_Title.drawPreview && !Menu_ChooseScenario_Title.drawBigPreview) {
            oSB.setColor(Color.BLACK);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE));
            oSB.setColor(Color.WHITE);
            Menu_ChooseScenario_Title.previewImage.draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - Menu_ChooseScenario_Title.previewImage.getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE));
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth(), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight());
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth() + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, CFG.map.getMapBG().getMinimap().getWidth(), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight(), true);
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth(), CFG.map.getMapBG().getMinimap().getHeight(), false, true);
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth() + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, CFG.map.getMapBG().getMinimap().getWidth(), CFG.map.getMapBG().getMinimap().getHeight(), true, true);
            oSB.setColor(CFG.COLOR_MINIMAP_BORDER);
            CFG.drawRect(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - 1 + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE));
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
            CFG.drawRect(oSB, this.getPosX() + 1 + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE) - 2, (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * CFG.GUI_SCALE) - 2);
            oSB.setColor(Color.WHITE);
            CFG.drawTextWithShadow(oSB, Menu_ChooseScenario_Title.sTexts.get(0), this.getPosX() + CFG.PADDING * 3 + (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE) + iTranslateX, this.getPosY() + CFG.PADDING * 4 + iTranslateY, CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.fontMain.getData().setScale(0.9f);
            for (int i = 1; i < Menu_ChooseScenario_Title.sTexts.size(); ++i) {
                CFG.drawTextWithShadow(oSB, Menu_ChooseScenario_Title.sTexts.get(i), this.getPosX() + CFG.PADDING * 3 + (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * CFG.GUI_SCALE) + iTranslateX, this.getPosY() + CFG.PADDING * 6 + ((int)(CFG.TEXT_HEIGHT * 0.9f) + CFG.PADDING) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
            }
            CFG.fontMain.getData().setScale(1.0f);
        }
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        if (Menu_ChooseScenario_Title.drawPreview && Menu_ChooseScenario_Title.drawBigPreview) {
            oSB.setColor(Color.BLACK);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE));
            oSB.setColor(Color.WHITE);
            Menu_ChooseScenario_Title.previewImage.draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - Menu_ChooseScenario_Title.previewImage.getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE));
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth(), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight());
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth() + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, CFG.map.getMapBG().getMinimap().getWidth(), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight(), true);
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth(), CFG.map.getMapBG().getMinimap().getHeight(), false, true);
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING + (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth() + iTranslateX, this.getPosY() + CFG.PADDING * 2 - CFG.map.getMapBG().getMinimap().getHeight() + (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, CFG.map.getMapBG().getMinimap().getWidth(), CFG.map.getMapBG().getMinimap().getHeight(), true, true);
            oSB.setColor(CFG.COLOR_MINIMAP_BORDER);
            CFG.drawRect(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 - 1 + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE), (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE));
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
            CFG.drawRect(oSB, this.getPosX() + 1 + CFG.PADDING + iTranslateX, this.getPosY() + CFG.PADDING * 2 + iTranslateY, (int)(Menu_ChooseScenario_Title.previewImage.getWidth() * 2 * CFG.GUI_SCALE) - 2, (int)(Menu_ChooseScenario_Title.previewImage.getHeight() * 2 * CFG.GUI_SCALE) - 2);
            oSB.setColor(Color.WHITE);
        }
    }
    
    protected static final void clickLoadScenario() {
        CFG.game.setActiveProvinceID(-1);
        CFG.viewsManager.disableAllViews();
        CFG.game.setScenarioID(Menu_ChooseScenario_Title.iPreviewScenarioID);
        CFG.game.loadScenario(false);
        CFG.game.initPlayers();
        CFG.menuManager.setViewID(CFG.goToMenu);
        Menu_ChooseScenario_Title.drawPreview = false;
        disposePreview();
        CFG.menuManager.disposeChooseScenarioFlags();
        CFG.menuManager.rebuildCivilizations_Info_Players();
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                clickLoadScenario();
                break;
            }
            case 1: {
                this.onBackPressed();
                Menu_ChooseScenario_Title.drawPreview = false;
                disposePreview();
                CFG.menuManager.disposeChooseScenarioFlags();
                break;
            }
            case 2: {
                Menu_ChooseScenario_Title.drawBigPreview = !Menu_ChooseScenario_Title.drawBigPreview;
                break;
            }
        }
        Game_Render_Province.updateDrawProvinces();
    }
    
    @Override
    protected final void onBackPressed() {
        CFG.game.setActiveProvinceID(-1);
        CFG.menuManager.setViewID(CFG.backToMenu);
        CFG.menuManager.setBackAnimation(true);
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        if (visible) {
            Menu_ChooseScenario_Title.drawPreview = true;
            Menu_ChooseScenario_Title.iPreviewScenarioID = CFG.game.getScenarioID();
            loadPreview();
        }
        else {
            Menu_ChooseScenario_Title.drawPreview = false;
            disposePreview();
            CFG.menuManager.disposeChooseScenarioFlags();
        }
        Menu_ChooseScenario_Title.drawBigPreview = false;
        super.setVisible(visible);
    }
    
    static {
        Menu_ChooseScenario_Title.drawBigPreview = false;
        Menu_ChooseScenario_Title.drawPreview = false;
        Menu_ChooseScenario_Title.iPreviewScenarioID = 0;
        Menu_ChooseScenario_Title.previewImage = null;
    }
}
