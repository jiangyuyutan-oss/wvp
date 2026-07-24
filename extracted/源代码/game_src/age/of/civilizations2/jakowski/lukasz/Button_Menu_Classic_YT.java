// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Menu_Classic_YT extends Button_Menu
{
    protected Button_Menu_Classic_YT(final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super(null, 0, iPosX, iPosY, iWidth, iHeight, isClickable);
    }
    
    protected Button_Menu_Classic_YT(final int nID, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super(null, nID, iPosX, iPosY, iWidth, iHeight, isClickable);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive || this.getIsHovered()) {
            ImageManager.getImage(Images.btnh_menu_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), true, false);
        }
        else {
            ImageManager.getImage(Images.btn_menu_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), true, false);
        }
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65f));
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight());
        if (this.getClickable()) {
            if (isActive) {
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 1.0f));
            }
            else if (this.getIsHovered()) {
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.65f));
            }
            else {
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, Menu_Main.ICONS_ALPHA));
            }
        }
        else {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.05f));
        }
        ImageManager.getImage(Images.logo_yt).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.logo_yt).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.logo_yt).getHeight() / 2 + iTranslateY);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
    }
    
    @Override
    protected void buildElementHover() {
        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("YouTube") + ".", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        this.menuElementHover = new MenuElement_Hover_v2(nElements);
    }
    
    @Override
    protected int getCurrent() {
        return this.iTextPositionX;
    }
}
