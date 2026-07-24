// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Button_Game_Colonize extends Button_Game
{
    private long lTime;
    private float fAlphaMod;
    private boolean backAnimation;
    private long lTimeAnimation;
    private int animationState;
    protected static final int ANIMATION_T = 1000;
    private int iProvinceID;
    protected static final float TEXT_MAIN_SCALE = 0.9f;
    protected static final float TEXT_TERRAIN_SCALE = 0.8f;
    private String sTerrain;
    private int iTerrainWidth;
    protected static float TEXT_COST_SCALE;
    private int iLeftWidth;
    private int iRightWidth;
    private int iRightIconWidth;
    private String sGold;
    private int iGoldWidth;
    private Color colorGold;
    private String sMovement;
    private int iMovementWidth;
    private Color colorMovement;
    private String sDiplomacy;
    private int iDiplomacyWidth;
    private Color colorDiplomacy;
    
    protected Button_Game_Colonize(final String sText, int nProvinceID, final int iPosX, final int iPosY, final boolean isClickable) {
        super(sText, 0, iPosX, iPosY, isClickable);
        this.lTime = 0L;
        this.fAlphaMod = 0.0f;
        this.backAnimation = false;
        this.lTimeAnimation = System.currentTimeMillis();
        this.animationState = 0;
        this.iProvinceID = 0;
        this.iLeftWidth = 0;
        this.iRightWidth = 0;
        this.iRightIconWidth = 0;
        this.setWidth(CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2);
        nProvinceID = Math.max(nProvinceID, 0);
        try {
            this.iProvinceID = nProvinceID;
            this.sTerrain = CFG.terrainTypesManager.getName(CFG.game.getProvince(nProvinceID).getTerrainTypeID());
            CFG.glyphLayout.setText(CFG.fontMain, this.sTerrain);
            this.iTerrainWidth = (int)(CFG.glyphLayout.width * 0.8f);
            this.iLeftWidth = (int)(Math.max(super.getTextWidth() * 0.9f, (float)this.iTerrainWidth) + CFG.PADDING * 7 + CFG.CIV_FLAG_WIDTH);
            Button_Game_Colonize.TEXT_COST_SCALE = 0.7f;
            while (Button_Game_Colonize.TEXT_COST_SCALE > 0.25f && this.getHeight() - CFG.PADDING * 2 < CFG.TEXT_HEIGHT * Button_Game_Colonize.TEXT_COST_SCALE * 3.0f + CFG.PADDING * 2) {
                Button_Game_Colonize.TEXT_COST_SCALE -= 0.01f;
            }
            final int tempCostGold = DiplomacyManager.getColonizeCost(this.iProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            final int tempCostMovement = DiplomacyManager.getColonizeCost_Movement(this.iProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            this.colorGold = ((CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() >= tempCostGold) ? CFG.COLOR_INGAME_GOLD : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            this.colorDiplomacy = ((CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getDiplomacyPoints() >= CFG.gameAges.getAge(Game_Calendar.CURRENT_AGEID).COLONIZE_COST_DIPLOMACY_POINTS) ? CFG.COLOR_INGAME_DIPLOMACY_POINTS : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            this.colorMovement = ((CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= tempCostMovement) ? CFG.COLOR_INGAME_MOVEMENT : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            this.sGold = CFG.getNumberWithSpaces("" + tempCostGold);
            CFG.glyphLayout.setText(CFG.fontMain, this.sGold);
            this.iGoldWidth = (int)(CFG.glyphLayout.width * Button_Game_Colonize.TEXT_COST_SCALE);
            this.sMovement = "" + tempCostMovement / 10.0f;
            CFG.glyphLayout.setText(CFG.fontMain, this.sMovement);
            this.iMovementWidth = (int)(CFG.glyphLayout.width * Button_Game_Colonize.TEXT_COST_SCALE);
            this.sDiplomacy = "" + CFG.gameAges.getAge(Game_Calendar.CURRENT_AGEID).COLONIZE_COST_DIPLOMACY_POINTS / 10.0f;
            CFG.glyphLayout.setText(CFG.fontMain, this.sDiplomacy);
            this.iDiplomacyWidth = (int)(CFG.glyphLayout.width * Button_Game_Colonize.TEXT_COST_SCALE);
            this.iRightIconWidth = (int)Math.max(Math.max(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(Images.top_gold, Button_Game_Colonize.TEXT_COST_SCALE), ImageManager.getImage(Images.top_diplomacy_points).getWidth() * this.getImageScale(Images.top_diplomacy_points, Button_Game_Colonize.TEXT_COST_SCALE)), ImageManager.getImage(Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points, Button_Game_Colonize.TEXT_COST_SCALE));
            this.iRightWidth = Math.max(Math.max(this.iGoldWidth, this.iMovementWidth), this.iDiplomacyWidth) + CFG.PADDING * 3 + this.iRightIconWidth;
            this.setClickable(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() >= tempCostGold && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= tempCostMovement && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getDiplomacyPoints() >= CFG.gameAges.getAge(Game_Calendar.CURRENT_AGEID).COLONIZE_COST_DIPLOMACY_POINTS);
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            this.setVisible(false);
            this.setClickable(false);
        }
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
        if (this.lTime < System.currentTimeMillis() - 26L) {
            if (this.backAnimation) {
                this.fAlphaMod -= 0.02f;
                if (this.fAlphaMod < 0.0f) {
                    this.backAnimation = false;
                }
            }
            else {
                this.fAlphaMod += 0.02f;
                if (this.fAlphaMod > 0.4f) {
                    this.backAnimation = true;
                }
            }
            this.lTime = System.currentTimeMillis();
        }
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.45f - this.fAlphaMod));
        CFG.setRender_3(true);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - 2);
        if (this.animationState >= 0) {
            if (this.animationState == 0) {
                final float drawPerc = Math.min(1.0f * (System.currentTimeMillis() - this.lTimeAnimation) / 1000.0f, 1.0f);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, this.getIsHovered() ? 0.625f : 0.525f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, (int)((this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, (int)((this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                if (this.lTimeAnimation < System.currentTimeMillis() - 1000L) {
                    ++this.animationState;
                    this.lTimeAnimation = System.currentTimeMillis();
                }
            }
            else {
                final float drawPerc = Math.min(1.0f * (System.currentTimeMillis() - this.lTimeAnimation) / 1000.0f, 1.0f);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, this.getIsHovered() ? 0.625f : 0.525f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + (int)((this.getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - CFG.PADDING * 2 - (int)((this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + (int)((this.getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - CFG.PADDING * 2 - (int)((this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                if (this.lTimeAnimation < System.currentTimeMillis() - 1000L) {
                    this.animationState = 0;
                    this.lTimeAnimation = System.currentTimeMillis();
                }
            }
            CFG.setRender_3(true);
        }
        oSB.setColor(Color.WHITE);
        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getFlag().draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT - CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getFlag().getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT + iTranslateY);
        CFG.fontMain.getData().setScale(0.9f);
        if (isActive) {
            CFG.drawText(oSB, this.getTextToDraw(), this.getPosX() + CFG.PADDING * 3 + CFG.CIV_FLAG_WIDTH + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT / 2 - (int)(this.getTextHeight() * 0.9f / 2.0f) + iTranslateY, this.getColor(isActive));
        }
        else {
            CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + CFG.PADDING * 3 + CFG.CIV_FLAG_WIDTH + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT / 2 - (int)(this.getTextHeight() * 0.9f / 2.0f) + iTranslateY, this.getColor(isActive));
        }
        CFG.terrainTypesManager.getIcon(CFG.game.getProvince(this.iProvinceID).getTerrainTypeID()).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 + CFG.PADDING / 2 - CFG.terrainTypesManager.getIcon(CFG.game.getProvince(this.iProvinceID).getTerrainTypeID()).getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawTextWithShadow(oSB, this.sTerrain, this.getPosX() + CFG.PADDING * 3 + CFG.CIV_FLAG_WIDTH + iTranslateX, this.getPosY() + this.getHeight() / 2 + CFG.PADDING / 2 + CFG.CIV_FLAG_HEIGHT / 2 - (int)(this.getTextHeight() * 0.8f / 2.0f) + iTranslateY, CFG.COLOR_BUTTON_GAME_TEXT);
        CFG.fontMain.getData().setScale(Button_Game_Colonize.TEXT_COST_SCALE);
        CFG.drawTextWithShadow(oSB, this.sMovement, this.getPosX() + this.getWidth() - this.iRightIconWidth - CFG.PADDING * 2 - this.iMovementWidth - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE / 2.0f) + iTranslateY, this.colorMovement);
        CFG.drawTextWithShadow(oSB, this.sGold, this.getPosX() + this.getWidth() - this.iRightIconWidth - CFG.PADDING * 2 - this.iGoldWidth - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE / 2.0f) - (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE) - CFG.PADDING + iTranslateY, this.colorGold);
        CFG.drawTextWithShadow(oSB, this.sDiplomacy, this.getPosX() + this.getWidth() - this.iRightIconWidth - CFG.PADDING * 2 - this.iDiplomacyWidth - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 + (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE / 2.0f) + CFG.PADDING + iTranslateY, this.colorDiplomacy);
        ImageManager.getImage(Images.top_gold).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(Images.top_gold, Button_Game_Colonize.TEXT_COST_SCALE)) + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING - (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE) / 2 - (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE) / 2 - (int)(ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(Images.top_gold, Button_Game_Colonize.TEXT_COST_SCALE) / 2.0f) - ImageManager.getImage(Images.top_gold).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(Images.top_gold, Button_Game_Colonize.TEXT_COST_SCALE)), (int)(ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(Images.top_gold, Button_Game_Colonize.TEXT_COST_SCALE)));
        ImageManager.getImage(Images.top_movement_points).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(ImageManager.getImage(Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points, Button_Game_Colonize.TEXT_COST_SCALE)) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.top_movement_points).getHeight() * this.getImageScale(Images.top_movement_points, Button_Game_Colonize.TEXT_COST_SCALE) / 2.0f) - ImageManager.getImage(Images.top_movement_points).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points, Button_Game_Colonize.TEXT_COST_SCALE)), (int)(ImageManager.getImage(Images.top_movement_points).getHeight() * this.getImageScale(Images.top_movement_points, Button_Game_Colonize.TEXT_COST_SCALE)));
        ImageManager.getImage(Images.top_diplomacy_points).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(ImageManager.getImage(Images.top_diplomacy_points).getWidth() * this.getImageScale(Images.top_diplomacy_points, Button_Game_Colonize.TEXT_COST_SCALE)) + iTranslateX, this.getPosY() + this.getHeight() / 2 + CFG.PADDING + (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE) / 2 + (int)(this.getTextHeight() * Button_Game_Colonize.TEXT_COST_SCALE) - (int)(ImageManager.getImage(Images.top_diplomacy_points).getHeight() * this.getImageScale(Images.top_diplomacy_points, Button_Game_Colonize.TEXT_COST_SCALE)) - ImageManager.getImage(Images.top_diplomacy_points).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.top_diplomacy_points).getWidth() * this.getImageScale(Images.top_diplomacy_points, Button_Game_Colonize.TEXT_COST_SCALE)), (int)(ImageManager.getImage(Images.top_diplomacy_points).getHeight() * this.getImageScale(Images.top_diplomacy_points, Button_Game_Colonize.TEXT_COST_SCALE)));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
    }
    
    @Override
    protected int getWidth() {
        return Math.max(this.iLeftWidth + this.iRightWidth + CFG.PADDING * 4, super.getWidth());
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT) : CFG.COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE);
    }
    
    protected float getImageScale(final int nImageID, final float nTextScale) {
        return CFG.TEXT_HEIGHT * nTextScale / ImageManager.getImage(nImageID).getHeight();
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Colonize"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Cost") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + DiplomacyManager.getColonizeCost(this.iProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())), CFG.COLOR_INGAME_GOLD));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MovementPoints") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + DiplomacyManager.getColonizeCost_Movement(this.iProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) / 10.0f, CFG.COLOR_INGAME_MOVEMENT));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_movement_points, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("DiplomacyPoints") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.gameAges.getAge(Game_Calendar.CURRENT_AGEID).COLONIZE_COST_DIPLOMACY_POINTS / 10.0f, CFG.COLOR_INGAME_DIPLOMACY_POINTS));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_diplomacy_points, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Terrain") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.terrainTypesManager.getName(CFG.game.getProvince(this.iProvinceID).getTerrainTypeID()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
        nData.add(new MenuElement_Hover_v2_Element_Type_Terrain(CFG.game.getProvince(this.iProvinceID).getTerrainTypeID(), CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
    
    static {
        Button_Game_Colonize.TEXT_COST_SCALE = 0.6f;
    }
}
