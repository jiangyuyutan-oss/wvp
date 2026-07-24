// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class ServiceRibbon_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<ServiceRibbon_Overlay_GameData> lLayers;
    
    ServiceRibbon_GameData() {
        this.lLayers = new ArrayList<ServiceRibbon_Overlay_GameData>();
    }
    
    protected final ServiceRibbon_Overlay_GameData getServiceRibbon_Overlay(final int i) {
        return this.lLayers.get(i);
    }
    
    protected final void addServiceRibbonOverlay(final ServiceRibbon_Overlay_GameData nOverlay) {
        this.lLayers.add(nOverlay);
    }
    
    protected final void removeServiceRibbon_Overlay(final int i) {
        this.lLayers.remove(i);
    }
    
    protected final int getSize() {
        return this.lLayers.size();
    }
}
