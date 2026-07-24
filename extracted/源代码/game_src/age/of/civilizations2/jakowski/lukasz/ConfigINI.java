// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;

class ConfigINI
{
    protected static int iWidth;
    protected static int iHeight;
    protected static boolean fullscreen;
    protected static int iSamples;
    protected static boolean vSync;
    protected static boolean landscape;
    protected static int iUIScale;
    
    protected static final void readConfig() {
        try {
            final FileHandle file = Gdx.files.local("config.ini");
            final String tempTags = file.readString();
            final String[] tSplited = tempTags.replace("\n", "").split(";");
            for (int i = 0; i < tSplited.length; ++i) {
                final String[] tempR = tSplited[i].split("=");
                try {
                    if (tempR[0].equals("FULLSCREEN")) {
                        ConfigINI.fullscreen = Boolean.parseBoolean(tempR[1]);
                    }
                    else if (tempR[0].equals("WIDTH")) {
                        ConfigINI.iWidth = Integer.parseInt(tempR[1]);
                    }
                    else if (tempR[0].equals("HEIGHT")) {
                        ConfigINI.iHeight = Integer.parseInt(tempR[1]);
                    }
                    else if (tempR[0].equals("ANTIALIASING")) {
                        ConfigINI.iSamples = Integer.parseInt(tempR[1]);
                    }
                    else if (tempR[0].equals("VSYNC")) {
                        ConfigINI.vSync = Boolean.parseBoolean(tempR[1]);
                    }
                    else if (tempR[0].equals("LANDSCAPE")) {
                        ConfigINI.landscape = Boolean.parseBoolean(tempR[1]);
                    }
                    else if (tempR[0].equals("UISCALE")) {
                        ConfigINI.iUIScale = Integer.parseInt(tempR[1]);
                    }
                }
                catch (IndexOutOfBoundsException ex) {
                    ConfigINI.iWidth = -1;
                    ConfigINI.iHeight = -1;
                    ConfigINI.fullscreen = true;
                    ConfigINI.iSamples = -1;
                    ConfigINI.vSync = false;
                    ConfigINI.landscape = true;
                    ConfigINI.iUIScale = -1;
                    break;
                }
                catch (IllegalArgumentException ex2) {
                    ConfigINI.iWidth = -1;
                    ConfigINI.iHeight = -1;
                    ConfigINI.fullscreen = true;
                    ConfigINI.iSamples = -1;
                    ConfigINI.vSync = false;
                    ConfigINI.landscape = true;
                    ConfigINI.iUIScale = -1;
                    break;
                }
            }
        }
        catch (GdxRuntimeException ex3) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
    }
    
    protected static final void saveConfig() {
        final FileHandle fileSave = Gdx.files.local("config.ini");
        fileSave.writeString("FULLSCREEN=" + ConfigINI.fullscreen + ";\n", false);
        fileSave.writeString("WIDTH=" + ConfigINI.iWidth + ";\n", true);
        fileSave.writeString("HEIGHT=" + ConfigINI.iHeight + ";\n", true);
        fileSave.writeString("ANTIALIASING=" + ConfigINI.iSamples + ";\n", true);
        fileSave.writeString("VSYNC=" + ConfigINI.vSync + ";\n", true);
        fileSave.writeString("LANDSCAPE=" + ConfigINI.landscape + ";\n", true);
        fileSave.writeString("UISCALE=" + ConfigINI.iUIScale + ";", true);
    }
    
    static {
        ConfigINI.iWidth = -1;
        ConfigINI.iHeight = -1;
        ConfigINI.fullscreen = true;
        ConfigINI.iSamples = -1;
        ConfigINI.vSync = false;
        ConfigINI.landscape = true;
        ConfigINI.iUIScale = -1;
    }
}
