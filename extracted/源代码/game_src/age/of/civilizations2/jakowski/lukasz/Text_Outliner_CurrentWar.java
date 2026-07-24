// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Text_Outliner_CurrentWar extends Text
{
    protected static final float FONT_SCALE = 0.7f;
    private boolean row;
    private int iWarID;
    private int iCivID;
    private Color colorWarScore;
    private boolean sentPeaceTreaty;
    
    protected Text_Outliner_CurrentWar(final int nWarID, final int iPosX, final int iPosY, final int iWidth) {
        super("", CFG.PADDING * 2, iPosX, iPosY, iWidth, Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 4, CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 4));
        this.row = false;
        this.sentPeaceTreaty = false;
        this.iWarID = nWarID;
        this.iCivID = (CFG.game.getWar(nWarID).getIsAggressor(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) ? CFG.game.getWar(nWarID).getDefenderID(0).getCivID() : CFG.game.getWar(nWarID).getAggressorID(0).getCivID());
        try {
            for (int i = 0; i < CFG.game.lPeaceTreaties.size(); ++i) {
                if (CFG.game.getWar(this.iWarID).WAR_TAG.equals(CFG.game.lPeaceTreaties.get(i).peaceTreaty_GameData.WAR_TAG)) {
                    this.sentPeaceTreaty = true;
                    break;
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
        catch (NullPointerException ex2) {
            CFG.exceptionStack(ex2);
        }
        int tempBest = 0;
        if (CFG.game.getWar(nWarID).getIsAggressor(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
            for (int j = 1; j < CFG.game.getWar(nWarID).getDefendersSize(); ++j) {
                if (CFG.game.getCiv(CFG.game.getWar(nWarID).getDefenderID(j).getCivID()).getRankScore() > CFG.game.getCiv(CFG.game.getWar(nWarID).getDefenderID(tempBest).getCivID()).getRankScore()) {
                    tempBest = j;
                }
            }
            this.iCivID = CFG.game.getWar(nWarID).getDefenderID(tempBest).getCivID();
        }
        else {
            for (int j = 1; j < CFG.game.getWar(nWarID).getAggressorsSize(); ++j) {
                if (CFG.game.getCiv(CFG.game.getWar(nWarID).getAggressorID(j).getCivID()).getRankScore() > CFG.game.getCiv(CFG.game.getWar(nWarID).getAggressorID(tempBest).getCivID()).getRankScore()) {
                    tempBest = j;
                }
            }
            this.iCivID = CFG.game.getWar(nWarID).getAggressorID(tempBest).getCivID();
        }
        int tempWarScore = CFG.game.getWar(nWarID).getWarScore();
        if (CFG.game.getWar(nWarID).getIsAggressor(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
            tempWarScore *= -1;
        }
        this.setText(((tempWarScore > 0) ? "+" : "") + tempWarScore + "%");
        if (Math.abs(tempWarScore) >= 100) {
            this.colorWarScore = CFG.COLOR_TEXT_NUM_OF_PROVINCES;
        }
        else if (tempWarScore > 0) {
            this.colorWarScore = CFG.COLOR_TEXT_MODIFIER_POSITIVE;
        }
        else if (tempWarScore == 0) {
            this.colorWarScore = CFG.COLOR_TEXT_MODIFIER_NEUTRAL2;
        }
        else {
            this.colorWarScore = CFG.COLOR_TEXT_MODIFIER_NEGATIVE2;
        }
        if (this.getWidth() > iWidth) {
            this.setWidth(iWidth);
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (this.row) {
            if (isActive || this.getIsHovered()) {
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.8f));
            }
            else {
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.9f));
            }
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight(), true, false);
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.35f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight(), true, false);
            oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, true, false);
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, true, false);
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, true, false);
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, true, false);
            oSB.setColor(Color.WHITE);
        }
        else {
            if (isActive || this.getIsHovered()) {
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.65f));
            }
            else {
                oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.75f));
            }
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight(), true, false);
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.35f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight(), true, false);
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, true, false);
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1, true, false);
            oSB.setColor(Color.WHITE);
        }
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.325f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 - CFG.PADDING - CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 - CFG.PADDING - CFG.CIV_FLAG_WIDTH, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + CFG.CIV_FLAG_HEIGHT - 1 + iTranslateY, this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 - CFG.PADDING - CFG.CIV_FLAG_WIDTH, 1, true, false);
        if (isActive) {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.7f));
        }
        else if (this.getIsHovered()) {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.775f));
        }
        else {
            oSB.setColor(Color.WHITE);
        }
        ImageManager.getImage(Images.diplo_war).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.diplo_war).getHeight() / 2 + iTranslateY);
        CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 - CFG.PADDING - CFG.CIV_FLAG_WIDTH + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - CFG.game.getCiv(this.iCivID).getFlag().getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 - CFG.PADDING - CFG.CIV_FLAG_WIDTH + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.7f);
        if (!this.sentPeaceTreaty || this.getIsHovered() || isActive) {
            CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 - CFG.PADDING - (int)(this.getTextWidth() * 0.7f) - CFG.CIV_FLAG_WIDTH - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) + iTranslateY, isActive ? CFG.COLOR_TEXT_CIV_NAME_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_CIV_NAME_HOVERED : this.colorWarScore));
        }
        else {
            ImageManager.getImage(Images.diplo_truce).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.diplo_war).getWidth() / 2 - CFG.PADDING - CFG.CIV_FLAG_WIDTH - CFG.PADDING - CFG.PADDING / 2 - ImageManager.getImage(Images.diplo_truce).getWidth() + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.diplo_truce).getHeight() / 2 + iTranslateY);
        }
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_NS) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        for (int i = 0; i < CFG.game.getWar(this.iWarID).getAggressorsSize() && i < 5; ++i) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getWar(this.iWarID).getAggressorID(i).getCivID(), 0, 0));
        }
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_rivals, CFG.PADDING, CFG.PADDING));
        for (int i = 0; i < CFG.game.getWar(this.iWarID).getDefendersSize() && i < 5; ++i) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getWar(this.iWarID).getDefenderID(i).getCivID(), 0, 0));
        }
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        final int tempScore = CFG.game.getWar(this.iWarID).getWarScore();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Score") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + ((tempScore == 0) ? CFG.langManager.get("Balanced") : ((tempScore < 0) ? (CFG.game.getWar(this.iWarID).getIsAggressor(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) ? CFG.langManager.get("XInFavourOfYourSide", Math.abs(tempScore) + "%") : CFG.langManager.get("XInFavourOfEnemySide", Math.abs(tempScore) + "%")) : (CFG.game.getWar(this.iWarID).getIsDefender(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) ? CFG.langManager.get("XInFavourOfYourSide", Math.abs(tempScore) + "%") : CFG.langManager.get("XInFavourOfEnemySide", Math.abs(tempScore) + "%")))), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        final int casualties = CFG.game.getWar(this.iWarID).getCasualties_Aggressors() + CFG.game.getWar(this.iWarID).getCasualties_Defenders();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Casualties") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumber_SHORT(casualties), (casualties > 0) ? CFG.COLOR_TEXT_MODIFIER_NEGATIVE2 : CFG.COLOR_TEXT_MODIFIER_NEUTRAL2));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.difficulty_hell, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.row = (nCurrent == 0);
    }
    
    @Override
    protected int getSFX() {
        return SoundsManager.SOUND_CLICK2;
    }
    
    @Override
    public void setText(final String sText) {
        this.sText = sText;
        try {
            CFG.glyphLayout.setText(CFG.fontMain, sText);
            this.iTextWidth = (int)CFG.glyphLayout.width;
            this.iTextHeight = (int)CFG.glyphLayout.height;
            if (this.getHeight() < this.iTextHeight) {
                this.setHeight(this.iTextHeight);
            }
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
    }
    
    @Override
    protected void actionElement(final int iID) {
        if (CFG.menuManager.getVisibleInGame_WarDetails() && Menu_InGame_WarDetails.WAR_ID == this.iWarID) {
            CFG.menuManager.setVisibleInGame_WarDetails(false);
        }
        else {
            Menu_InGame_WarDetails.WAR_ID = this.iWarID;
            CFG.menuManager.rebuildInGame_WarDetails();
        }
    }
}
