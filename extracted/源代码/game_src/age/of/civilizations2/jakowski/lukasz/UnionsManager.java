// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.OutputStream;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;

class UnionsManager
{
    protected Union_GameData createUnion_Data;
    protected Unions_GameData unions;
    
    protected UnionsManager() {
        try {
            try {
                final FileHandle file = Gdx.files.local("game/unions/data");
                try {
                    this.unions = (Unions_GameData)CFG.deserialize(file.readBytes());
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
            }
            catch (GdxRuntimeException er) {
                final FileHandle file2 = Gdx.files.internal("game/unions/data");
                try {
                    this.unions = (Unions_GameData)CFG.deserialize(file2.readBytes());
                }
                catch (ClassNotFoundException ex3) {}
                catch (IOException ex4) {}
            }
        }
        catch (GdxRuntimeException e) {
            this.unions = new Unions_GameData();
        }
    }
    
    protected final void saveUnions() {
        if (this.unions.lUnions.size() > 0) {
            final OutputStream osData = null;
            try {
                final FileHandle fileWasteland = Gdx.files.local("game/unions/data");
                fileWasteland.writeBytes(CFG.serialize(this.unions), false);
            }
            catch (IOException ex) {}
            finally {
                if (osData != null) {
                    try {
                        osData.close();
                    }
                    catch (Exception ex2) {}
                }
            }
        }
    }
    
    protected final String getUnionTag(final String nTag) {
        final String[] tData = nTag.split(";");
        for (int i = 0; i < tData.length; ++i) {
            tData[i] = CFG.ideologiesManager.getRealTag(tData[i]);
        }
        for (int i = 0; i < this.unions.lUnions.size(); ++i) {
            for (int j = 0; j < this.unions.lUnions.get(i).lCivsTags.size(); ++j) {
                boolean found = false;
                for (int k = 0; k < tData.length; ++k) {
                    if (tData[k].equals(this.unions.lUnions.get(i).lCivsTags.get(j))) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    break;
                }
                if (j == this.unions.lUnions.get(i).lCivsTags.size() - 1 && tData.length == this.unions.lUnions.get(i).lCivsTags.size()) {
                    for (int k = 0; k < CFG.game.getCivsSize(); ++k) {
                        if (this.unions.lUnions.get(i).lCreateCivTag.equals(CFG.game.getCiv(k).getCivTag())) {
                            return "";
                        }
                    }
                    return this.unions.lUnions.get(i).lCreateCivTag;
                }
            }
        }
        return "";
    }
}
