// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz.desktop;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import age.of.civilizations2.jakowski.lukasz.LinkHandler;
import age.of.civilizations2.jakowski.lukasz.AoCGame;
import com.codedisaster.steamworks.SteamException;
import com.codedisaster.steamworks.SteamAPI;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

public class DesktopLauncher
{
    public static void main(final String[] arg) {
        final LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
        config.title = "Age of Civilizations II";
        config.addIcon("ic_32x32.png", Files.FileType.Internal);
        config.resizable = false;
        int tWidth = -1;
        int tHeight = -1;
        boolean tFullscreen = true;
        int tSamples = -1;
        boolean tVSync = false;
        FileReader fr = null;
        String sLine = "";
        System.out.println(System.getProperty("file.encoding"));
        try {
            fr = new FileReader("config.ini");
            final BufferedReader bfr = new BufferedReader(fr);
            while ((sLine = bfr.readLine()) != null) {
                final String[] tempR = sLine.replace(";", "").split("=");
                try {
                    if (tempR[0].equals("FULLSCREEN")) {
                        tFullscreen = Boolean.parseBoolean(tempR[1]);
                    }
                    else if (tempR[0].equals("WIDTH")) {
                        tWidth = Integer.parseInt(tempR[1]);
                    }
                    else if (tempR[0].equals("HEIGHT")) {
                        tHeight = Integer.parseInt(tempR[1]);
                    }
                    else if (tempR[0].equals("ANTIALIASING")) {
                        tSamples = Integer.parseInt(tempR[1]);
                    }
                    else {
                        if (!tempR[0].equals("VSYNC")) {
                            continue;
                        }
                        tVSync = Boolean.parseBoolean(tempR[1]);
                    }
                }
                catch (IndexOutOfBoundsException ex) {
                    tWidth = -1;
                    tHeight = -1;
                    tFullscreen = true;
                    tSamples = -1;
                    tVSync = false;
                    break;
                }
                catch (IllegalArgumentException ex2) {
                    tWidth = -1;
                    tHeight = -1;
                    tFullscreen = true;
                    tSamples = -1;
                    tVSync = false;
                    break;
                }
            }
            fr.close();
        }
        catch (IOException ex3) {
            tWidth = -1;
            tHeight = -1;
            tFullscreen = true;
            tSamples = -1;
            tVSync = false;
        }
        if (tSamples != -1) {
            config.samples = tSamples;
        }
        config.vSyncEnabled = tVSync;
        if (tWidth <= 0 && tHeight <= 0) {
            config.setFromDisplayMode(LwjglApplicationConfiguration.getDesktopDisplayMode());
            config.fullscreen = tFullscreen;
        }
        else {
            config.width = tWidth;
            config.height = tHeight;
            config.fullscreen = tFullscreen;
        }
        try {
            SteamAPI.loadLibraries();
            if (!SteamAPI.init()) {}
        }
        catch (SteamException ex4) {}
        final LwjglApplication lwjglApplication = new LwjglApplication(new AoCGame(new DesktopLinkHandler()), config);
    }
}
