// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class Text_AchievementCiv extends Text
{
    protected static final float FONT_SCALE = 0.8f;
    private Image civFlag;
    private String sTag;
    private boolean gameWon;
    private int iSRID;
    private List<Color> lColors;
    
    protected Text_AchievementCiv(final String sTag, final int iPosX, final int iPosY, final int iWidth, final String nTagID, final boolean gameWon) {
        super(CFG.langManager.getCiv(sTag), 0, iPosX, iPosY, iWidth, Math.max(CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
        this.gameWon = false;
        this.iSRID = 0;
        this.lColors = new ArrayList<Color>();
        this.loadFlag(this.sTag = sTag);
        this.gameWon = gameWon;
        final boolean modified = false;
        Civilization_GameData3 tempSR = null;
        String tempTag = nTagID;
        while (true) {
            if (tempTag.indexOf(";") > 0) {
                final String[] tData = tempTag.split(";");
                tempTag = tData[0];
                try {
                    try {
                        final FileHandle fileSR = Gdx.files.internal("game/civilizations/" + tempTag);
                        tempSR = (Civilization_GameData3)CFG.deserialize(fileSR.readBytes());
                    }
                    catch (GdxRuntimeException ex) {
                        try {
                            final FileHandle fileSR2 = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(tempTag));
                            tempSR = (Civilization_GameData3)CFG.deserialize(fileSR2.readBytes());
                        }
                        catch (GdxRuntimeException esx) {
                            try {
                                final FileHandle fileSR3 = Gdx.files.local("game/civilizations_editor/" + tempTag + "/" + tempTag);
                                tempSR = (Civilization_GameData3)CFG.deserialize(fileSR3.readBytes());
                            }
                            catch (GdxRuntimeException exr) {
                                try {
                                    final FileHandle fileSR4 = Gdx.files.internal("game/civilizations_editor/" + tempTag + "/" + tempTag);
                                    tempSR = (Civilization_GameData3)CFG.deserialize(fileSR4.readBytes());
                                }
                                catch (GdxRuntimeException eqr) {
                                    try {
                                        final FileHandle fileSR5 = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(tempTag) + "/" + CFG.ideologiesManager.getRealTag(tempTag));
                                        tempSR = (Civilization_GameData3)CFG.deserialize(fileSR5.readBytes());
                                    }
                                    catch (GdxRuntimeException eqrt) {
                                        final FileHandle fileSR6 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(tempTag) + "/" + CFG.ideologiesManager.getRealTag(tempTag));
                                        tempSR = (Civilization_GameData3)CFG.deserialize(fileSR6.readBytes());
                                    }
                                }
                            }
                        }
                    }
                }
                catch (ClassNotFoundException e) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(e);
                    }
                }
                catch (IOException e2) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(e2);
                    }
                }
                if (tempSR.sr_GameData != null) {
                    this.iSRID = CFG.serviceRibbon_Manager.getSRID(tempSR.sr_GameData.getSRTAG());
                    if (modified) {
                        this.iSRID -= 2;
                        if (this.iSRID < 0) {
                            this.iSRID = CFG.serviceRibbon_Manager.getSRSize() - 1;
                        }
                    }
                    for (int i = 0; i < tempSR.sr_GameData.getColors().size(); ++i) {
                        this.lColors.add(new Color(tempSR.sr_GameData.getColor(i).getR(), tempSR.sr_GameData.getColor(i).getG(), tempSR.sr_GameData.getColor(i).getB(), 1.0f));
                    }
                    if (modified && this.lColors.size() < CFG.serviceRibbon_Manager.getSR(this.iSRID).getSize()) {
                        int iLeft = CFG.serviceRibbon_Manager.getSR(this.iSRID).getSize() - this.lColors.size();
                        this.lColors.add(new Color(1.0f, 1.0f, 1.0f, 1.0f));
                        final int n = --iLeft;
                        --iLeft;
                        if (n > 0) {
                            this.lColors.add(new Color(0.3137255f, 0.3137255f, 0.3137255f, 1.0f));
                        }
                        if (iLeft-- > 0) {
                            this.lColors.add(new Color(0.2509804f, 0.32941177f, 0.5882353f, 1.0f));
                        }
                        if (iLeft-- > 0) {
                            this.lColors.add(new Color(0.88235295f, 0.8156863f, 0.27058825f, 1.0f));
                        }
                        while (iLeft-- > 0) {
                            this.lColors.add(CFG.getRandomColor());
                        }
                    }
                }
                return;
            }
            continue;
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.55f));
        ImageManager.getImage(Images.patt2).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.patt2).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.175f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight());
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight(), true, false);
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.625f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + CFG.CIV_FLAG_WIDTH + CFG.PADDING * 4 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getHeight());
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.275f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.475f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1, true, false);
        oSB.setColor(Color.WHITE);
        CFG.serviceRibbon_Manager.drawSRLevel(oSB, this.getPosX() + this.getWidth() - CFG.SERVICE_RIBBON_WIDTH - CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.SERVICE_RIBBON_HEIGHT / 2 + iTranslateY, 5, 0, 0, this.iSRID, this.lColors);
        if (!this.gameWon) {
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.425f));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getWidth() - CFG.SERVICE_RIBBON_WIDTH - CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.SERVICE_RIBBON_HEIGHT / 2 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, CFG.SERVICE_RIBBON_WIDTH, CFG.SERVICE_RIBBON_HEIGHT);
            oSB.setColor(Color.WHITE);
        }
        this.civFlag.draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - this.civFlag.getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawText(oSB, this.getText(), this.getPosX() + CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH + CFG.PADDING * 4 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f) / 2 + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    protected final void loadFlag(final String nTag) {
        this.disposeFlag();
        try {
            try {
                this.civFlag = new Image(new Texture(Gdx.files.internal("game/flags/" + nTag + ".png")), Texture.TextureFilter.Nearest);
            }
            catch (GdxRuntimeException e) {
                try {
                    this.civFlag = new Image(new Texture(Gdx.files.internal("game/flags/" + CFG.ideologiesManager.getRealTag(nTag) + ".png")), Texture.TextureFilter.Nearest);
                }
                catch (GdxRuntimeException ex) {
                    if (CFG.isAndroid()) {
                        try {
                            this.civFlag = new Image(new Texture(Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nTag) + "/" + CFG.ideologiesManager.getRealTag(nTag) + "_FL.png")), Texture.TextureFilter.Nearest);
                        }
                        catch (GdxRuntimeException erq) {
                            this.civFlag = new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nTag) + "/" + CFG.ideologiesManager.getRealTag(nTag) + "_FL.png")), Texture.TextureFilter.Nearest);
                        }
                        return;
                    }
                    this.civFlag = new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nTag) + "/" + CFG.ideologiesManager.getRealTag(nTag) + "_FL.png")), Texture.TextureFilter.Nearest);
                }
            }
        }
        catch (GdxRuntimeException ex2) {
            this.civFlag = new Image(new Texture(Gdx.files.internal("game/flags/ran.png")), Texture.TextureFilter.Nearest);
        }
    }
    
    private final void disposeFlag() {
        if (this.civFlag != null) {
            this.civFlag.getTexture().dispose();
            this.civFlag = null;
        }
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_HOVERED : Color.WHITE) : CFG.COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE);
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.wikipedia));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Wiki") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getWikiInormationsLink_Clear(this.sTag), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
    
    @Override
    protected void actionElement(final int iID) {
        CFG.EDITOR_ACTIVE_GAMEDATA_TAG = this.sTag;
        CFG.setDialogType(Dialog.GO_TO_WIKI);
    }
}
