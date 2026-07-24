// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;

class Ideology
{
    private String sName;
    private String extraTag;
    protected int GOV_GROUP_ID;
    protected String AI_TYPE;
    private Image iCrownImage;
    private Image iCrownVassalImage;
    private Image iCrownImageScaled;
    protected float MIN_GOODS;
    protected float MIN_INVESTMENTS;
    protected float RESEARCH_COST;
    protected float ACCEPTABLE_TAXATION;
    protected float MILITARY_UPKEEP;
    protected float ADMINISTRATION_COST;
    protected float ADMINISTRATION_COST_DISTANCE;
    protected float ADMINISTRATION_COST_CAPITAL;
    protected float INCOME_TAXATION;
    protected float INCOME_PRODUCTION;
    protected int COST_OF_MOVE;
    protected int COST_OF_MOVE_SAME_PROVINCE;
    protected int COST_OF_MOVE_OWN_PROVINCE;
    protected int COST_OF_DISBAND;
    protected int COST_OF_PLUNDER;
    protected int COST_OF_RECRUIT;
    protected int DEFENSE_BONUS;
    protected int CAN_BECOME_CIVILIZED;
    protected float CIVILIZE_TECH_LEVEL;
    protected int AVAILABLE_SINCE_AGE_ID;
    protected boolean REVOLUTIONARY;
    private Color oColor;
    
    protected final float getMin_Goods(final int nCivID) {
        return this.MIN_GOODS;
    }
    
    protected final float getMin_Goods() {
        return this.MIN_GOODS;
    }
    
    protected Ideology(final String sName, final String extraTag, final int iR, final int iG, final int iB, float MIN_GOODS, float MIN_INVESTMENTS, int COST_OF_MOVE, int COST_OF_MOVE_SAME_PROVINCE, int COST_OF_MOVE_OWN_PROVINCE, float RESEARCH_COST, float ACCEPTABLE_TAXATION, int DEFENSE_BONUS, float MILITARY_UPKEEP, float ADMINISTRATION_COST, float ADMINISTRATION_COST_DISTANCE, float INCOME_TAXATION, float INCOME_PRODUCTION, int COST_OF_RECRUIT, int COST_OF_DISBAND, int COST_OF_PLUNDER, final int CAN_BECOME_CIVILIZED, final int AVAILABLE_SINCE_AGE_ID, float ADMINISTRATION_COST_CAPITAL, float CIVILIZE_TECH_LEVEL, final String AI_TYPE, final boolean REVOLUTIONARY, final int GOV_GROUP_ID) {
        this.iCrownImage = null;
        this.iCrownVassalImage = null;
        this.iCrownImageScaled = null;
        this.MIN_GOODS = 0.15f;
        this.MIN_INVESTMENTS = 0.1f;
        this.RESEARCH_COST = 0.15f;
        this.ACCEPTABLE_TAXATION = 0.25f;
        this.MILITARY_UPKEEP = 1.0f;
        this.ADMINISTRATION_COST = 1.0f;
        this.ADMINISTRATION_COST_DISTANCE = 1.0f;
        this.ADMINISTRATION_COST_CAPITAL = 0.6f;
        this.INCOME_TAXATION = 1.0f;
        this.INCOME_PRODUCTION = 1.0f;
        this.COST_OF_MOVE = 6;
        this.COST_OF_MOVE_SAME_PROVINCE = 4;
        this.COST_OF_MOVE_OWN_PROVINCE = 2;
        this.COST_OF_DISBAND = 20;
        this.COST_OF_PLUNDER = 12;
        this.COST_OF_RECRUIT = 2;
        this.DEFENSE_BONUS = 2;
        this.CAN_BECOME_CIVILIZED = -1;
        this.CIVILIZE_TECH_LEVEL = 1.0f;
        this.AVAILABLE_SINCE_AGE_ID = 0;
        this.REVOLUTIONARY = false;
        this.sName = sName;
        this.extraTag = extraTag;
        this.oColor = new Color(iR / 255.0f, iG / 255.0f, iB / 255.0f, 0.425f);
        this.GOV_GROUP_ID = GOV_GROUP_ID;
        if (RESEARCH_COST < 0.01f) {
            RESEARCH_COST = 0.01f;
        }
        if (ACCEPTABLE_TAXATION < 0.01f) {
            ACCEPTABLE_TAXATION = 0.01f;
        }
        if (ACCEPTABLE_TAXATION > 0.99f) {
            ACCEPTABLE_TAXATION = 0.99f;
        }
        if (MIN_GOODS < 0.01) {
            MIN_GOODS = 0.01f;
        }
        if (MIN_GOODS > 1.0f) {
            MIN_GOODS = 1.0f;
        }
        if (MIN_INVESTMENTS < 0.01) {
            MIN_INVESTMENTS = 0.01f;
        }
        if (MIN_INVESTMENTS > 1.0f) {
            MIN_INVESTMENTS = 1.0f;
        }
        this.ACCEPTABLE_TAXATION = ACCEPTABLE_TAXATION;
        this.MIN_GOODS = MIN_GOODS;
        this.MIN_INVESTMENTS = MIN_INVESTMENTS;
        this.RESEARCH_COST = RESEARCH_COST;
        if (COST_OF_MOVE < 0) {
            COST_OF_MOVE = 0;
        }
        if (COST_OF_MOVE_SAME_PROVINCE < 0) {
            COST_OF_MOVE_SAME_PROVINCE = 0;
        }
        if (COST_OF_MOVE_OWN_PROVINCE < 0) {
            COST_OF_MOVE_OWN_PROVINCE = 0;
        }
        if (COST_OF_DISBAND < 0) {
            COST_OF_DISBAND = 0;
        }
        if (COST_OF_PLUNDER < 0) {
            COST_OF_PLUNDER = 0;
        }
        this.COST_OF_MOVE = COST_OF_MOVE;
        this.COST_OF_MOVE_SAME_PROVINCE = COST_OF_MOVE_SAME_PROVINCE;
        this.COST_OF_MOVE_OWN_PROVINCE = COST_OF_MOVE_OWN_PROVINCE;
        this.COST_OF_DISBAND = COST_OF_DISBAND;
        this.COST_OF_PLUNDER = COST_OF_PLUNDER;
        if (DEFENSE_BONUS < -40) {
            DEFENSE_BONUS = 40;
        }
        if (DEFENSE_BONUS > 40) {
            DEFENSE_BONUS = 40;
        }
        this.DEFENSE_BONUS = DEFENSE_BONUS;
        if (MILITARY_UPKEEP < 0.1) {
            MILITARY_UPKEEP = 0.1f;
        }
        this.MILITARY_UPKEEP = MILITARY_UPKEEP;
        if (ADMINISTRATION_COST < 0.1f) {
            ADMINISTRATION_COST = 0.1f;
        }
        this.ADMINISTRATION_COST = ADMINISTRATION_COST;
        if (ADMINISTRATION_COST_DISTANCE < 0.01) {
            ADMINISTRATION_COST_DISTANCE = 0.01f;
        }
        this.ADMINISTRATION_COST_DISTANCE = ADMINISTRATION_COST_DISTANCE;
        if (INCOME_TAXATION < 0.01) {
            INCOME_TAXATION = 0.01f;
        }
        this.INCOME_TAXATION = INCOME_TAXATION;
        if (INCOME_PRODUCTION < 0.01f) {
            INCOME_PRODUCTION = 0.01f;
        }
        this.INCOME_PRODUCTION = INCOME_PRODUCTION;
        if (COST_OF_RECRUIT < 1) {
            COST_OF_RECRUIT = 1;
        }
        this.COST_OF_RECRUIT = COST_OF_RECRUIT;
        this.CAN_BECOME_CIVILIZED = CAN_BECOME_CIVILIZED;
        this.AVAILABLE_SINCE_AGE_ID = AVAILABLE_SINCE_AGE_ID;
        if (ADMINISTRATION_COST_CAPITAL < 0.01) {
            ADMINISTRATION_COST_CAPITAL = 0.01f;
        }
        else if (ADMINISTRATION_COST_CAPITAL > 1.0f) {
            ADMINISTRATION_COST_CAPITAL = 1.0f;
        }
        this.ADMINISTRATION_COST_CAPITAL = ADMINISTRATION_COST_CAPITAL;
        if (CIVILIZE_TECH_LEVEL < 0.01) {
            CIVILIZE_TECH_LEVEL = 0.01f;
        }
        this.CIVILIZE_TECH_LEVEL = CIVILIZE_TECH_LEVEL;
        this.REVOLUTIONARY = REVOLUTIONARY;
        this.AI_TYPE = AI_TYPE;
        try {
            this.iCrownImage = new Image(new Texture(Gdx.files.internal("UI/icons/crowns/crown" + extraTag + ".png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear);
        }
        catch (GdxRuntimeException e) {
            this.iCrownImage = new Image(new Texture(Gdx.files.internal("UI/icons/crowns/crown.png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear);
        }
        try {
            this.iCrownVassalImage = new Image(new Texture(Gdx.files.internal("UI/icons/crowns/crown_x" + extraTag + ".png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear);
        }
        catch (GdxRuntimeException e) {
            this.iCrownVassalImage = new Image(new Texture(Gdx.files.internal("UI/icons/crowns/crown_x.png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear);
        }
        try {
            this.iCrownImageScaled = new Image(new Texture(Gdx.files.internal("UI/" + CFG.getRescouresPath() + "crowns/" + "crown" + extraTag + ".png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear);
        }
        catch (GdxRuntimeException e) {
            this.iCrownImageScaled = new Image(new Texture(Gdx.files.internal("UI/" + CFG.getRescouresPath() + "crowns/" + "crown.png"), Pixmap.Format.RGBA8888, true), Texture.TextureFilter.Linear);
        }
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
    }
    
    protected final String getExtraTag() {
        return this.extraTag;
    }
    
    protected final void setExtraTag(final String extraTag) {
        this.extraTag = extraTag;
    }
    
    protected final Color getColor() {
        return this.oColor;
    }
    
    protected final Image getiCrownImage() {
        return this.iCrownImage;
    }
    
    protected final Image getiCrownVassalImage() {
        return this.iCrownVassalImage;
    }
    
    protected final Image getCrownImageScaled() {
        return this.iCrownImageScaled;
    }
}
