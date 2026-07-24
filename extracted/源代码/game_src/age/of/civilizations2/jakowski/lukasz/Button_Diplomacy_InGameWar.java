// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;

class Button_Diplomacy_InGameWar extends Button_Diplomacy
{
    protected Button_Diplomacy_InGameWar(final int iDiploImageID, final List<Integer> nCivs, final int iPosX, final int iPosY, final int iWidth) {
        super(iDiploImageID, nCivs, iPosX, iPosY, iWidth);
    }
    
    @Override
    protected void setAnotherView(final boolean inAnotherView) {
        if (this.iHoveredID >= 0) {
            final int tWarID = CFG.game.getWarID(CFG.getActiveCivInfo(), this.lCivs.get(this.iHoveredID));
            if (tWarID >= 0 && tWarID < CFG.game.getWarsSize()) {
                Menu_InGame_WarDetails.WAR_ID = tWarID;
                CFG.menuManager.rebuildInGame_WarDetails();
            }
            else {
                CFG.game.disableDrawCivilizationRegions(CFG.getActiveCivInfo());
                CFG.setActiveCivInfo(this.lCivs.get(this.iHoveredID));
                try {
                    CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.getActiveCivInfo()).getCapitalProvinceID());
                }
                catch (IndexOutOfBoundsException ex) {}
                CFG.updateActiveCivInfo_InGame();
                if (CFG.viewsManager.getActiveViewID() == ViewsManager.VIEW_DIPLOMACY_MODE) {
                    CFG.game.enableDrawCivilizationRegions(CFG.getActiveCivInfo(), 1);
                }
            }
        }
    }
}
