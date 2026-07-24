// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Leader_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private LeaderOfCiv_GameData leaderOfCiv;
    private List<String> sCivs;
    
    Leader_GameData() {
        this.leaderOfCiv = new LeaderOfCiv_GameData();
        this.sCivs = new ArrayList<String>();
    }
    
    protected final void addCiv(final String nTag) {
        if (this.sCivs != null && this.sCivs.equals(nTag)) {
            return;
        }
        for (int i = 0; i < this.sCivs.size(); ++i) {
            if (this.sCivs.get(i).equals(nTag)) {
                return;
            }
        }
        this.sCivs.add(nTag);
    }
    
    protected final void removeCiv(final int i) {
        this.sCivs.remove(i);
    }
    
    protected final String getCiv(final int i) {
        return this.sCivs.get(i);
    }
    
    protected final int getCivsSize() {
        return this.sCivs.size();
    }
    
    protected final LeaderOfCiv_GameData getLeaderOfCiv() {
        return this.leaderOfCiv;
    }
    
    protected final void setLeaderOfCiv(final LeaderOfCiv_GameData leaderOfCiv) {
        this.leaderOfCiv = leaderOfCiv;
    }
}
