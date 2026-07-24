// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_CivilizationView extends SliderMenu
{
    protected static int iCivID;
    
    protected Menu_InGame_CivilizationView() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Transparent(0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, true));
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        ImageManager.getImage(Images.gradient).draw(oSB, iTranslateX, -ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT / 2);
        ImageManager.getImage(Images.gradient).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT / 2, false, true);
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.125f));
        ImageManager.getImage(Images.gameLogo).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING - ImageManager.getImage(Images.gameLogo).getWidth() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - ImageManager.getImage(Images.gameLogo).getHeight());
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        this.onBackPressed();
    }
    
    @Override
    protected final void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eINGAME);
        CFG.map.getMapScroll().stopScrollingTheMap();
        CFG.map.getMapBG().updateWorldMap_Shaders();
        CFG.game.disableDrawCivilizationRegions(Menu_InGame_CivilizationView.iCivID);
        CFG.map.getMapScale().setCurrentScale(CFG.game.getPlayer(CFG.PLAYER_TURNID).fBefore_Scale);
        CFG.map.getMapCoordinates().setStartingPosX(CFG.game.getPlayer(CFG.PLAYER_TURNID).iBefore_PosX);
        CFG.map.getMapCoordinates().setStartingPosY(CFG.game.getPlayer(CFG.PLAYER_TURNID).iBefore_PosY);
        CFG.map.getMapCoordinates().updateSecondSideOfMap();
        CFG.game.setActiveProvinceID(CFG.game.getPlayer(CFG.PLAYER_TURNID).iBefore_ActiveProvince);
        CFG.viewsManager.setActiveViewID(CFG.game.getPlayer(CFG.PLAYER_TURNID).iACTIVE_VIEW_MODE);
    }
    
    @Override
    protected void onMenuPressed() {
        this.onBackPressed();
    }
    
    static {
        Menu_InGame_CivilizationView.iCivID = 0;
    }
}
