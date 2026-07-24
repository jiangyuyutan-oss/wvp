// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Alliances_Names_GameData_Bundle implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<String> sWords;
    
    protected Alliances_Names_GameData_Bundle(final String nWord) {
        (this.sWords = new ArrayList<String>()).add(nWord);
    }
    
    protected final void addWord(final String nWord) {
        this.sWords.add(nWord);
    }
    
    protected final void removeWord(final int i) {
        this.sWords.remove(i);
    }
    
    protected final String getWord(final int i) {
        return this.sWords.get(i);
    }
    
    protected final String setWord(final int i, final String nWord) {
        return this.sWords.set(i, nWord);
    }
    
    protected final int getWordsSize() {
        return this.sWords.size();
    }
}
