// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_Uncolonized extends SliderMenu
{
    protected static final float FONT_SCALE = 0.8f;
    protected static final float FONT_SCALE2 = 0.7f;
    private String sUncolonized;
    private int iUncolonizedWidth;
    private String sRequiredTech;
    private int isRequiredTechWidth;
    private String sRequiredTech2;
    private int isRequiredTechWidth2;
    
    protected Menu_InGame_Uncolonized() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Transparent(0, 0, 1, 1, false));
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);
        this.sUncolonized = CFG.langManager.get("UncolonizedProvince");
        CFG.glyphLayout.setText(CFG.fontMain, this.sUncolonized);
        this.iUncolonizedWidth = (int)(CFG.glyphLayout.width * 0.7f);
        this.sRequiredTech = CFG.langManager.get("RequiredTechnologyLevel") + ": ";
        CFG.glyphLayout.setText(CFG.fontMain, this.sRequiredTech);
        this.isRequiredTechWidth = (int)(CFG.glyphLayout.width * 0.8f);
        this.sRequiredTech2 = "" + (int)(Game_Calendar.COLONIZATION_TECH_LEVEL * 100.0f) / 100.0f;
        CFG.glyphLayout.setText(CFG.fontMain, this.sRequiredTech2);
        this.isRequiredTechWidth2 = (int)(CFG.glyphLayout.width * 0.8f);
    }
    
    private final int getPosX2() {
        return CFG.GAME_WIDTH / 2 - this.getWidth2() / 2;
    }
    
    private final int getPosY2() {
        return CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - CFG.PADDING - this.getHeight2();
    }
    
    private final int getWidth2() {
        return (int)(Math.max(this.iUncolonizedWidth + CFG.PADDING * 2, this.isRequiredTechWidth + this.isRequiredTechWidth2 + (int)(ImageManager.getImage(Images.technology).getWidth() * this.getImageScale(Images.technology)) + CFG.PADDING * 3) * 1.5f);
    }
    
    private final int getHeight2() {
        return (CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 2 + CFG.PADDING * 2;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        final float tAlpha = 1.0f;
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.85f * tAlpha));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), this.getHeight2());
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.8f * tAlpha));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() - 2 + this.getHeight2() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f * tAlpha));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() - 1 + this.getHeight2() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.3f * tAlpha));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() + CFG.PADDING * 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), CFG.TEXT_HEIGHT);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f * tAlpha));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() - 1 + CFG.PADDING * 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX2() + iTranslateX, this.getPosY2() + CFG.TEXT_HEIGHT + CFG.PADDING * 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth2(), 1);
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, tAlpha));
        ImageManager.getImage(Images.technology).draw(oSB, this.getPosX2() + this.getWidth2() / 2 - (this.isRequiredTechWidth + this.isRequiredTechWidth2 + (int)(ImageManager.getImage(Images.technology).getWidth() * this.getImageScale(Images.technology)) + CFG.PADDING) / 2 + this.isRequiredTechWidth + this.isRequiredTechWidth2 + CFG.PADDING + iTranslateX, this.getPosY2() + this.getHeight2() / 2 + CFG.PADDING + CFG.TEXT_HEIGHT / 2 - (int)(ImageManager.getImage(Images.technology).getHeight() * this.getImageScale(Images.technology)) / 2 - ImageManager.getImage(Images.technology).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.technology).getWidth() * this.getImageScale(Images.technology)), (int)(ImageManager.getImage(Images.technology).getHeight() * this.getImageScale(Images.technology)));
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawText(oSB, this.sUncolonized, this.getPosX2() + this.getWidth2() / 2 - this.iUncolonizedWidth / 2 + iTranslateX, this.getPosY2() + CFG.PADDING * 2 + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7f) / 2.0f) + iTranslateY, new Color(1.0f, 1.0f, 1.0f, 1.0f * tAlpha));
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawText(oSB, this.sRequiredTech, this.getPosX2() + this.getWidth2() / 2 - (this.isRequiredTechWidth + this.isRequiredTechWidth2 + (int)(ImageManager.getImage(Images.technology).getWidth() * this.getImageScale(Images.technology)) + CFG.PADDING) / 2 + iTranslateX, this.getPosY2() + this.getHeight2() / 2 + CFG.PADDING + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.8f) / 2.0f) + iTranslateY, new Color(CFG.COLOR_TEXT_MODIFIER_NEUTRAL.r, CFG.COLOR_TEXT_MODIFIER_NEUTRAL.g, CFG.COLOR_TEXT_MODIFIER_NEUTRAL.b, CFG.COLOR_TEXT_NUM_OF_PROVINCES.a * tAlpha));
        CFG.drawText(oSB, this.sRequiredTech2, this.getPosX2() + this.getWidth2() / 2 + this.isRequiredTechWidth - (this.isRequiredTechWidth + this.isRequiredTechWidth2 + (int)(ImageManager.getImage(Images.technology).getWidth() * this.getImageScale(Images.technology)) + CFG.PADDING) / 2 + iTranslateX, this.getPosY2() + this.getHeight2() / 2 + CFG.PADDING + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.8f) / 2.0f) + iTranslateY, new Color(CFG.COLOR_TEXT_MODIFIER_NEGATIVE2.r, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2.g, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2.b, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2.a * tAlpha));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    private final float getImageScale(final int nImageID) {
        return (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight() < 1.0f) ? (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(nImageID).getHeight()) : 1.0f;
    }
}
