// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.OutputStream;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;

public class Editor_ShiftPort extends Editor
{
    private int iDiff;
    
    public Editor_ShiftPort() {
        this.iDiff = 1;
    }
    
    @Override
    protected void keyDown(final int keycode) {
        if (CFG.game.getActiveProvinceID() >= 0) {
            int tempX = 0;
            int tempY = 0;
            final FileHandle fileProvinceData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + CFG.game.getActiveProvinceID());
            try {
                final Province_GameData2 tData = (Province_GameData2)CFG.deserialize(fileProvinceData.readBytes());
                tempX = tData.iPort_ShiftX;
                tempY = tData.iPort_ShiftY;
                if (Gdx.input.isKeyPressed(51)) {
                    ++this.iDiff;
                }
                if (Gdx.input.isKeyPressed(45)) {
                    --this.iDiff;
                    if (this.iDiff < 1) {
                        this.iDiff = 1;
                    }
                }
                if (Gdx.input.isKeyPressed(21)) {
                    tempX -= this.iDiff;
                }
                if (Gdx.input.isKeyPressed(22)) {
                    tempX += this.iDiff;
                }
                if (Gdx.input.isKeyPressed(19)) {
                    tempY -= this.iDiff;
                }
                if (Gdx.input.isKeyPressed(20)) {
                    tempY += this.iDiff;
                }
                tData.iPort_ShiftX = tempX;
                tData.iPort_ShiftY = tempY;
                final OutputStream osProvince = null;
                try {
                    final FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + CFG.game.getActiveProvinceID());
                    fileProvince.writeBytes(CFG.serialize(tData), false);
                }
                catch (IOException ex) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                    if (osProvince != null) {
                        try {
                            osProvince.close();
                        }
                        catch (Exception ex2) {
                            if (CFG.LOGS) {
                                CFG.exceptionStack(ex2);
                            }
                        }
                    }
                }
                finally {
                    if (osProvince != null) {
                        try {
                            osProvince.close();
                        }
                        catch (Exception ex3) {
                            if (CFG.LOGS) {
                                CFG.exceptionStack(ex3);
                            }
                        }
                    }
                }
                savePortPosition(tempX, tempY);
            }
            catch (ClassNotFoundException e) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }
            catch (IOException e2) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e2);
                }
            }
            catch (GdxRuntimeException e3) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e3);
                }
            }
        }
    }
    
    protected static final void savePortPosition(final int tempX, final int tempY) {
        CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateProvincePort(tempX, tempY);
    }
    
    @Override
    public String toString() {
        return "SHIFT PORT: " + CFG.game.getActiveProvinceID() + "\nSHIFT: " + this.iDiff + " Q--, W++";
    }
}
