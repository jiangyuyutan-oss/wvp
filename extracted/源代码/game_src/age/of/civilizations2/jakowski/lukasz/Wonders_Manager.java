// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class Wonders_Manager
{
    protected List<Wonder> lWonders;
    protected List<Integer> wonders_Provinces;
    
    Wonders_Manager() {
        this.lWonders = null;
        this.wonders_Provinces = new ArrayList<Integer>();
    }
    
    protected final void buildWondersProvinceID() {
        this.wonders_Provinces.clear();
        for (int i = 0, iSize = this.lWonders.size(); i < iSize; ++i) {
            for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (CFG.game.getProvince(j).getMinX() <= this.lWonders.get(i).iPosX * CFG.map.getMapBG().getMapScale() && CFG.game.getProvince(j).getMaxX() >= this.lWonders.get(i).iPosX * CFG.map.getMapBG().getMapScale() && CFG.game.getProvince(j).getMinY() <= this.lWonders.get(i).iPosY * CFG.map.getMapBG().getMapScale() && CFG.game.getProvince(j).getMaxY() >= this.lWonders.get(i).iPosY * CFG.map.getMapBG().getMapScale() && CFG.game.pathContains(j, this.lWonders.get(i).iPosX * CFG.map.getMapBG().getMapScale(), this.lWonders.get(i).iPosY * CFG.map.getMapBG().getMapScale())) {
                    CFG.game.getProvince(j).addWonder(this.lWonders.get(i));
                    this.wonders_Provinces.add(j);
                    break;
                }
            }
        }
        this.lWonders.clear();
        this.lWonders = null;
    }
}
