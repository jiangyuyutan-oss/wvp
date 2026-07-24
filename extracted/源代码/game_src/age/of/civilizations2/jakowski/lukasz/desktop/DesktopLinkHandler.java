// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz.desktop;

import com.badlogic.gdx.Gdx;
import age.of.civilizations2.jakowski.lukasz.LinkHandler;

public class DesktopLinkHandler implements LinkHandler
{
    @Override
    public void openPage(final String AppURI, final String WebURL) {
        Gdx.net.openURI(WebURL);
    }
}
