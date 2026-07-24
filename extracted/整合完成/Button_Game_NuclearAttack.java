/**
 * ============================================================
 * [核弹系统新增] 核攻击按钮
 * ============================================================
 * 显示核攻击选项按钮：攻击成本(金钱+移动力+外交点数)、地形、动画特效。
 * 核弹系统新增点：
 *   getNuclearAttackCost() — 核攻击成本计算
 *   top_nuclear_weapons 图标
 *   getNuclearWeapons() >= 1 可点击条件
 * ============================================================
 */
package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Button_Game;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.DiplomacyManager;
import age.of.civilizations2.jakowski.lukasz.Game_Calendar;
import age.of.civilizations2.jakowski.lukasz.ImageManager;
import age.of.civilizations2.jakowski.lukasz.Images;
import age.of.civilizations2.jakowski.lukasz.MenuElement_Hover_v2;
import age.of.civilizations2.jakowski.lukasz.MenuElement_Hover_v2_Element2;
import age.of.civilizations2.jakowski.lukasz.MenuElement_Hover_v2_Element_Type_Image;
import age.of.civilizations2.jakowski.lukasz.MenuElement_Hover_v2_Element_Type_Space;
import age.of.civilizations2.jakowski.lukasz.MenuElement_Hover_v2_Element_Type_Terrain;
import age.of.civilizations2.jakowski.lukasz.MenuElement_Hover_v2_Element_Type_Text;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Button_Game_NuclearAttack
extends Button_Game {
    private long lTime = 0L;
    private float fAlphaMod = 0.0f;
    private boolean backAnimation = false;
    private long lTimeAnimation = System.currentTimeMillis();
    private int animationState = 0;
    protected static final int ANIMATION_T = 1000;
    private int iProvinceID = 0;
    protected static final float TEXT_MAIN_SCALE = 0.9f;
    protected static final float TEXT_TERRAIN_SCALE = 0.8f;
    private String sTerrain;
    private int iTerrainWidth;
    protected static float TEXT_COST_SCALE = 0.6f;
    private int iLeftWidth = 0;
    private int iRightWidth = 0;
    private int iRightIconWidth = 0;
    private String sGold;
    private int iGoldWidth;
    private Color colorGold;
    private String sMovement;
    private int iMovementWidth;
    private Color colorMovement;
    private String sDiplomacy;
    private int iDiplomacyWidth;
    private Color colorDiplomacy;

    protected Button_Game_NuclearAttack(String sText, int nProvinceID, int iPosX, int iPosY, boolean isClickable) {
        super(sText, 0, iPosX, iPosY, isClickable);
        this.setWidth(CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2);
        nProvinceID = Math.max(nProvinceID, 0);
        try {
            this.iProvinceID = nProvinceID;
            this.sTerrain = CFG.terrainTypesManager.getName(CFG.game.getProvince(nProvinceID).getTerrainTypeID());
            CFG.glyphLayout.setText(CFG.fontMain, (CharSequence)this.sTerrain);
            this.iTerrainWidth = (int)(CFG.glyphLayout.width * 0.8f);
            this.iLeftWidth = (int)(Math.max((float)super.getTextWidth() * 0.9f, (float)this.iTerrainWidth) + (float)(CFG.PADDING * 7) + (float)CFG.CIV_FLAG_WIDTH);
            for (TEXT_COST_SCALE = 0.7f; TEXT_COST_SCALE > 0.25f && !((float)(this.getHeight() - CFG.PADDING * 2) >= (float)CFG.TEXT_HEIGHT * TEXT_COST_SCALE * 3.0f + (float)(CFG.PADDING * 2)); TEXT_COST_SCALE -= 0.01f) {
            }
            int tempCostGold = DiplomacyManager.getNuclearAttackCost((int)this.iProvinceID, (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            int tempCostMovement = DiplomacyManager.getColonizeCost_Movement((int)this.iProvinceID, (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            this.colorGold = CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() >= (long)tempCostGold ? CFG.COLOR_INGAME_GOLD : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2;
            this.colorDiplomacy = CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getDiplomacyPoints() >= CFG.gameAges.getAge((int)Game_Calendar.CURRENT_AGEID).COLONIZE_COST_DIPLOMACY_POINTS ? CFG.COLOR_INGAME_DIPLOMACY_POINTS : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2;
            this.colorMovement = CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= tempCostMovement * 2 ? CFG.COLOR_INGAME_MOVEMENT : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2;
            this.sGold = CFG.getNumberWithSpaces((String)("" + tempCostGold));
            CFG.glyphLayout.setText(CFG.fontMain, (CharSequence)this.sGold);
            this.iGoldWidth = (int)(CFG.glyphLayout.width * TEXT_COST_SCALE);
            this.sMovement = "" + (float)tempCostMovement / 10.0f * 2.0f;
            CFG.glyphLayout.setText(CFG.fontMain, (CharSequence)this.sMovement);
            this.iMovementWidth = (int)(CFG.glyphLayout.width * TEXT_COST_SCALE);
            this.sDiplomacy = "1";
            CFG.glyphLayout.setText(CFG.fontMain, (CharSequence)this.sDiplomacy);
            this.iDiplomacyWidth = (int)(CFG.glyphLayout.width * TEXT_COST_SCALE);
            this.iRightIconWidth = (int)Math.max(Math.max((float)ImageManager.getImage((int)Images.top_gold).getWidth() * this.getImageScale(Images.top_gold, TEXT_COST_SCALE), (float)ImageManager.getImage((int)Images.top_nuclear_weapons).getWidth() * this.getImageScale(Images.top_nuclear_weapons, TEXT_COST_SCALE)), (float)ImageManager.getImage((int)Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points, TEXT_COST_SCALE));
            this.iRightWidth = Math.max(Math.max(this.iGoldWidth, this.iMovementWidth), this.iDiplomacyWidth) + CFG.PADDING * 3 + this.iRightIconWidth;
            this.setClickable(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() >= (long)tempCostGold && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= tempCostMovement && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNuclearWeapons() >= 1);
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack((Throwable)ex);
            this.setVisible(false);
            this.setClickable(false);
        }
    }

    protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
        super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
        if (this.lTime < System.currentTimeMillis() - 26L) {
            if (this.backAnimation) {
                this.fAlphaMod -= 0.02f;
                if (this.fAlphaMod < 0.0f) {
                    this.backAnimation = false;
                }
            } else {
                this.fAlphaMod += 0.02f;
                if (this.fAlphaMod > 0.4f) {
                    this.backAnimation = true;
                }
            }
            this.lTime = System.currentTimeMillis();
        }
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.45f - this.fAlphaMod));
        CFG.setRender_3((boolean)true);
        ImageManager.getImage((int)Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage((int)Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - 2);
        if (this.animationState >= 0) {
            if (this.animationState == 0) {
                float drawPerc = Math.min(1.0f * (float)(System.currentTimeMillis() - this.lTimeAnimation) / 1000.0f, 1.0f);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, this.getIsHovered() ? 0.625f : 0.525f));
                ImageManager.getImage((int)Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() - ImageManager.getImage((int)Images.line_32_off1).getHeight() + iTranslateY, (int)((float)(this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                ImageManager.getImage((int)Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage((int)Images.line_32_off1).getHeight() + iTranslateY, (int)((float)(this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                if (this.lTimeAnimation < System.currentTimeMillis() - 1000L) {
                    ++this.animationState;
                    this.lTimeAnimation = System.currentTimeMillis();
                }
            } else {
                float drawPerc = Math.min(1.0f * (float)(System.currentTimeMillis() - this.lTimeAnimation) / 1000.0f, 1.0f);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, this.getIsHovered() ? 0.625f : 0.525f));
                ImageManager.getImage((int)Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + (int)((float)(this.getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, this.getPosY() - ImageManager.getImage((int)Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - CFG.PADDING * 2 - (int)((float)(this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                ImageManager.getImage((int)Images.line_32_off1).draw(oSB, this.getPosX() + CFG.PADDING + (int)((float)(this.getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage((int)Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - CFG.PADDING * 2 - (int)((float)(this.getWidth() - CFG.PADDING * 2) * drawPerc), 1);
                if (this.lTimeAnimation < System.currentTimeMillis() - 1000L) {
                    this.animationState = 0;
                    this.lTimeAnimation = System.currentTimeMillis();
                }
            }
            CFG.setRender_3((boolean)true);
        }
        oSB.setColor(Color.WHITE);
        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getFlag().draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT - CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getFlag().getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        ImageManager.getImage((int)Images.flag_rect).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT + iTranslateY);
        CFG.fontMain.getData().setScale(0.9f);
        if (isActive) {
            CFG.drawText((SpriteBatch)oSB, (String)this.getTextToDraw(), (int)(this.getPosX() + CFG.PADDING * 3 + CFG.CIV_FLAG_WIDTH + iTranslateX), (int)(this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT / 2 - (int)((float)this.getTextHeight() * 0.9f / 2.0f) + iTranslateY), (Color)this.getColor(isActive));
        } else {
            CFG.drawTextWithShadow((SpriteBatch)oSB, (String)this.getTextToDraw(), (int)(this.getPosX() + CFG.PADDING * 3 + CFG.CIV_FLAG_WIDTH + iTranslateX), (int)(this.getPosY() + this.getHeight() / 2 - CFG.PADDING / 2 - CFG.CIV_FLAG_HEIGHT / 2 - (int)((float)this.getTextHeight() * 0.9f / 2.0f) + iTranslateY), (Color)this.getColor(isActive));
        }
        CFG.terrainTypesManager.getIcon(CFG.game.getProvince(this.iProvinceID).getTerrainTypeID()).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 + CFG.PADDING / 2 - CFG.terrainTypesManager.getIcon(CFG.game.getProvince(this.iProvinceID).getTerrainTypeID()).getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawTextWithShadow((SpriteBatch)oSB, (String)this.sTerrain, (int)(this.getPosX() + CFG.PADDING * 3 + CFG.CIV_FLAG_WIDTH + iTranslateX), (int)(this.getPosY() + this.getHeight() / 2 + CFG.PADDING / 2 + CFG.CIV_FLAG_HEIGHT / 2 - (int)((float)this.getTextHeight() * 0.8f / 2.0f) + iTranslateY), (Color)CFG.COLOR_BUTTON_GAME_TEXT);
        CFG.fontMain.getData().setScale(TEXT_COST_SCALE);
        CFG.drawTextWithShadow((SpriteBatch)oSB, (String)this.sMovement, (int)(this.getPosX() + this.getWidth() - this.iRightIconWidth - CFG.PADDING * 2 - this.iMovementWidth - CFG.PADDING + iTranslateX), (int)(this.getPosY() + this.getHeight() / 2 - (int)((float)this.getTextHeight() * TEXT_COST_SCALE / 2.0f) + iTranslateY), (Color)this.colorMovement);
        CFG.drawTextWithShadow((SpriteBatch)oSB, (String)this.sGold, (int)(this.getPosX() + this.getWidth() - this.iRightIconWidth - CFG.PADDING * 2 - this.iGoldWidth - CFG.PADDING + iTranslateX), (int)(this.getPosY() + this.getHeight() / 2 - (int)((float)this.getTextHeight() * TEXT_COST_SCALE / 2.0f) - (int)((float)this.getTextHeight() * TEXT_COST_SCALE) - CFG.PADDING + iTranslateY), (Color)this.colorGold);
        CFG.drawTextWithShadow((SpriteBatch)oSB, (String)this.sDiplomacy, (int)(this.getPosX() + this.getWidth() - this.iRightIconWidth - CFG.PADDING * 2 - this.iDiplomacyWidth - CFG.PADDING + iTranslateX), (int)(this.getPosY() + this.getHeight() / 2 + (int)((float)this.getTextHeight() * TEXT_COST_SCALE / 2.0f) + CFG.PADDING + iTranslateY), (Color)Color.YELLOW);
        ImageManager.getImage((int)Images.top_gold).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)((float)ImageManager.getImage((int)Images.top_gold).getWidth() * this.getImageScale(Images.top_gold, TEXT_COST_SCALE)) + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.PADDING - (int)((float)this.getTextHeight() * TEXT_COST_SCALE) / 2 - (int)((float)this.getTextHeight() * TEXT_COST_SCALE) / 2 - (int)((float)ImageManager.getImage((int)Images.top_gold).getHeight() * this.getImageScale(Images.top_gold, TEXT_COST_SCALE) / 2.0f) - ImageManager.getImage((int)Images.top_gold).getHeight() + iTranslateY, (int)((float)ImageManager.getImage((int)Images.top_gold).getWidth() * this.getImageScale(Images.top_gold, TEXT_COST_SCALE)), (int)((float)ImageManager.getImage((int)Images.top_gold).getHeight() * this.getImageScale(Images.top_gold, TEXT_COST_SCALE)));
        ImageManager.getImage((int)Images.top_movement_points).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)((float)ImageManager.getImage((int)Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points, TEXT_COST_SCALE)) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)((float)ImageManager.getImage((int)Images.top_movement_points).getHeight() * this.getImageScale(Images.top_movement_points, TEXT_COST_SCALE) / 2.0f) - ImageManager.getImage((int)Images.top_movement_points).getHeight() + iTranslateY, (int)((float)ImageManager.getImage((int)Images.top_movement_points).getWidth() * this.getImageScale(Images.top_movement_points, TEXT_COST_SCALE)), (int)((float)ImageManager.getImage((int)Images.top_movement_points).getHeight() * this.getImageScale(Images.top_movement_points, TEXT_COST_SCALE)));
        ImageManager.getImage((int)Images.top_nuclear_weapons).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)((float)ImageManager.getImage((int)Images.top_nuclear_weapons).getWidth() * this.getImageScale(Images.top_nuclear_weapons, TEXT_COST_SCALE)) + iTranslateX, this.getPosY() + this.getHeight() / 2 + CFG.PADDING + (int)((float)this.getTextHeight() * TEXT_COST_SCALE) / 2 + (int)((float)this.getTextHeight() * TEXT_COST_SCALE) - (int)((float)ImageManager.getImage((int)Images.top_nuclear_weapons).getHeight() * this.getImageScale(Images.top_nuclear_weapons, TEXT_COST_SCALE)) - ImageManager.getImage((int)Images.top_nuclear_weapons).getHeight() + iTranslateY, (int)((float)ImageManager.getImage((int)Images.top_nuclear_weapons).getWidth() * this.getImageScale(Images.top_nuclear_weapons, TEXT_COST_SCALE)), (int)((float)ImageManager.getImage((int)Images.top_nuclear_weapons).getHeight() * this.getImageScale(Images.top_nuclear_weapons, TEXT_COST_SCALE)));
        CFG.fontMain.getData().setScale(1.0f);
    }

    protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
    }

    protected int getWidth() {
        return Math.max(this.iLeftWidth + this.iRightWidth + CFG.PADDING * 4, super.getWidth());
    }

    protected Color getColor(boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT) : CFG.COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE);
    }

    protected float getImageScale(int nImageID, float nTextScale) {
        return (float)CFG.TEXT_HEIGHT * nTextScale / (float)ImageManager.getImage((int)nImageID).getHeight();
    }

    protected void buildElementHover() {
        ArrayList<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        ArrayList<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Cost") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces((String)("" + DiplomacyManager.getNuclearAttackCost((int)this.iProvinceID, (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()))), CFG.COLOR_INGAME_GOLD));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MovementPoints") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (float)DiplomacyManager.getColonizeCost_Movement((int)this.iProvinceID, (int)CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) / 10.0f * 2.0f, CFG.COLOR_INGAME_MOVEMENT));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_movement_points, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("NuclearWeapon") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("1", Color.YELLOW));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_nuclear_weapons, CFG.PADDING, 0));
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
}
