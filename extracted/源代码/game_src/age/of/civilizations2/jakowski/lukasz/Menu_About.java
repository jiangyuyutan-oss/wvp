// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Menu_About extends SliderMenu
{
    protected Menu_About() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tY = CFG.BUTTON_WIDTH / 2;
        menuElements.add(new Text_Scale("Age of Civilizations II", 0, CFG.BUTTON_WIDTH / 2, tY, 1.0f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "http://www.AgeofCivilizationsGame.com";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("www.AgeofCivilizationsGame.com", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                if (isActive) {
                    oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.85f));
                }
                else if (this.getIsHovered()) {
                    oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.925f));
                }
                ImageManager.getImage(Images.gameLogo).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY);
                oSB.setColor(Color.WHITE);
            }
            
            @Override
            protected int getWidth() {
                return ImageManager.getImage(Images.gameLogo).getWidth();
            }
            
            @Override
            protected int getHeight() {
                return ImageManager.getImage(Images.gameLogo).getHeight();
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("www.AgeofCivilizationsGame.com", 0, CFG.BUTTON_WIDTH / 2, tY, 0.9f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "http://www.AgeofCivilizationsGame.com";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("www.AgeofCivilizationsGame.com", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        tY += CFG.BUTTON_HEIGHT / 4;
        menuElements.add(new Text_Scale("Programmer and Designer", 0, CFG.BUTTON_WIDTH / 2, tY, 1.0f) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("Developer", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale(CFG.getLukaszJakowski(), 0, CFG.BUTTON_WIDTH / 2, tY, 0.9f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getLukaszJakowski(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("One man army"));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("www.LukaszJakowski.pl", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
                final float fScale = CFG.TEXT_HEIGHT * 0.9f / ImageManager.getImage(Images.flag_rect).getHeight();
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 1.0f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(this.getTextWidth() * 0.9f) + CFG.PADDING + iTranslateX, this.getPosY() + 1 + (int)(this.getHeight() / 2.0f - CFG.TEXT_HEIGHT * 0.9f / 2.0f) - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * fScale), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * fScale));
                oSB.setColor(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + (int)(this.getTextWidth() * 0.9f) + CFG.PADDING + iTranslateX, this.getPosY() + 1 + (int)(this.getHeight() / 2.0f - CFG.TEXT_HEIGHT * 0.9f / 2.0f) - ImageManager.getImage(Images.pix255_255_255).getHeight() + (int)(ImageManager.getImage(Images.flag_rect).getHeight() * fScale) / 2 + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * fScale), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * fScale) - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * fScale) / 2);
                oSB.setColor(Color.WHITE);
                ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + (int)(this.getTextWidth() * 0.9f) + CFG.PADDING + iTranslateX, this.getPosY() + 1 + (int)(this.getHeight() / 2.0f - CFG.TEXT_HEIGHT * 0.9f / 2.0f) - ImageManager.getImage(Images.flag_rect).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * fScale), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * fScale));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        tY += CFG.BUTTON_HEIGHT / 4;
        menuElements.add(new Text_Scale("Publisher", 0, CFG.BUTTON_WIDTH / 2, tY, 1.0f) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getLukaszJakowskiGames(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("Poland"));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("www.LukaszJakowski.pl", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale(CFG.getLukaszJakowskiGames(), 0, CFG.BUTTON_WIDTH / 2, tY, 0.9f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getLukaszJakowskiGames(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("Poland"));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("www.LukaszJakowski.pl", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "http://www.LukaszJakowski.pl";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        tY += CFG.BUTTON_HEIGHT / 4;
        menuElements.add(new Text_Scale(CFG.langManager.get("Music"), 0, CFG.BUTTON_WIDTH / 2, tY, 1.0f) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Music"), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("Kevin Macleod", 0, CFG.BUTTON_WIDTH / 2, tY, 0.9f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.23529412f, 0.23137255f, 0.43137255f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.69803923f, 0.13333334f, 0.20392157f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("Kevin Macleod", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("https://www.youtube.com/user/kmmusic", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "https://www.youtube.com/user/kmmusic";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        tY += CFG.BUTTON_HEIGHT / 4;
        menuElements.add(new Text_Scale(CFG.langManager.get("Contact") + ": jakowskidev@gmail.com", 0, CFG.BUTTON_WIDTH / 2, tY, 0.9f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getLukaszJakowski(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(1.0f, 1.0f, 1.0f, 1.0f), 0, 0));
                nData.add(new MenuElement_Hover_v2_Element_Type_Color(new Color(0.8509804f, 0.11764706f, 0.23921569f, 1.0f), 0, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("One man army"));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("www.LukaszJakowski.pl", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Contact") + ": jakowskidev@gmail.com", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("Twitter: @jakowskidev", 0, CFG.BUTTON_WIDTH / 2, tY, 0.9f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.GO_TO_LINK = "http://www.twitter.com/jakowskidev";
                CFG.setDialogType(Dialog.GO_TO_LINK);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("www.twitter.com/jakowskidev", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("2016 - 2018", 0, CFG.BUTTON_WIDTH / 2, tY, 0.85f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        tY += CFG.BUTTON_HEIGHT / 4;
        menuElements.add(new Text_Scale("Special thanks to", 0, CFG.BUTTON_WIDTH / 2, tY, 0.8f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("James Kerr", 0, CFG.BUTTON_WIDTH / 2, tY, 0.75f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("Marcin Jakowski", 0, CFG.BUTTON_WIDTH / 2, tY, 0.75f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("Dementor", 0, CFG.BUTTON_WIDTH / 2, tY, 0.75f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scale("And you!", 0, CFG.BUTTON_WIDTH / 2, tY, 0.75f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.showKeyboard(iID);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        tY += CFG.BUTTON_HEIGHT / 4;
        menuElements.add(new Text_Scale("Translators", 0, CFG.BUTTON_WIDTH / 2, tY, 0.8f) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER : Color.WHITE) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Text_Scrollable("Boaz Geurtsen, Alexis Perrin, Rodrigo Santana, Pavel Maurizio-Tudor, Karolis Griskus, Elliot, Juan Jos\u00e9 V\u00e1squez Coronado, Vincent Desmeulles, Jacky Chiu, Vincenzo Marsala, M\u0101ris Ozols., Raiyuu, ADAM TRUNE\u010cKA, Tien Nguyen, Denny Schm\u00e4cke, Mavel, Gabriele Licata, Vincent Vos, K.Laszlo, V.Bence, K.Tam\u00e1s, Elias Nickel, Pane Peter Masahiro, Alvaro Hu\u00e9rcano Rubens, Jakub Vlcek, Nikita Ukrainian, Kirill Martynyuk, Ilya Rusakov, Vyacheslav Chaschin, Demid Nagapetyan, Pane-Peter-Masahiro, \u0410\u043b\u0435\u043a\u0441\u0430 \u0428\u0443\u0448\u0438\u045b", CFG.BUTTON_WIDTH / 2, tY, (CFG.GAME_WIDTH - CFG.BUTTON_WIDTH) / 4, CFG.COLOR_TEXT_MODIFIER_NEUTRAL) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_TEXT_CIV_NAME_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_CIV_NAME_HOVERED : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Button_Transparent(0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, true) {
            @Override
            protected void actionElement(final int iID) {
                Menu_About.this.onBackPressed();
            }
        });
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        ImageManager.getImage(Images.gradient).draw(oSB, iTranslateX, iTranslateY - ImageManager.getImage(Images.gradient).getHeight(), CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT * 3 / 4);
        oSB.setColor(new Color(0.0123f, 0.0123f, 0.0123f, 0.3f));
        ImageManager.getImage(Images.patt_square).draw(oSB, iTranslateX, iTranslateY - ImageManager.getImage(Images.patt_square).getHeight(), CFG.GAME_WIDTH, this.getHeight(), 0.0f, 0);
        oSB.setColor(Color.WHITE);
        CFG.drawLogo_Square(oSB, CFG.GAME_WIDTH - (CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 2) - CFG.BUTTON_WIDTH / 2 + iTranslateX, CFG.BUTTON_WIDTH / 2 + iTranslateY, CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 2);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }
    
    @Override
    protected final void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eMAINMENU);
        CFG.menuManager.setBackAnimation(true);
    }
}
