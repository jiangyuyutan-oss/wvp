// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Tribute_Vassal extends Button_Build
{
    private int iIdelogyID;
    private int iCivID;
    
    protected Button_Tribute_Vassal(final String sText, final int nIdelogyID, final int iPosX, final int iPosY, final int nCivID) {
        super(sText, Images.diplo_vassal, 0, 0, iPosX, iPosY, Button_Diplomacy.iDiploWidth, true, false, 0, 0.0f);
        this.setHeight(CFG.TEXT_HEIGHT + CFG.PADDING * 2 + CFG.PADDING * 4);
        this.iIdelogyID = nIdelogyID;
        this.iCivID = nCivID;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        try {
            CFG.ideologiesManager.getIdeology(this.iIdelogyID).getCrownImageScaled().draw(oSB, this.getPosX() + Button_Diplomacy.iDiploWidth / 2 - CFG.ideologiesManager.getIdeology(this.iIdelogyID).getCrownImageScaled().getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.ideologiesManager.getIdeology(this.iIdelogyID).getCrownImageScaled().getHeight() / 2 + iTranslateY);
        }
        catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(this.iImageID).draw(oSB, this.getPosX() + Button_Diplomacy.iDiploWidth / 2 - ImageManager.getImage(this.iImageID).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(this.iImageID).getHeight() / 2 + iTranslateY);
        }
    }
    
    @Override
    protected void buildElementHover() {
        this.menuElementHover = CFG.ideologiesManager.getIdeologyHover_Just(this.iIdelogyID);
    }
    
    @Override
    protected void actionElement(final int iID) {
        if (CFG.game.getCiv(this.iCivID).getCapitalProvinceID() >= 0) {
            CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getCiv(this.iCivID).getCapitalProvinceID());
            CFG.toast.setInView(CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getCapitalProvinceID()).getName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
        }
    }
}
