// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.MissingResourceException;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.I18NBundle;
import java.util.Locale;
import com.badlogic.gdx.files.FileHandle;

class LanguageManager
{
    protected static boolean translationsKeysMode;
    private FileHandle fileHandle;
    private Locale locale;
    private I18NBundle bundle;
    private FileHandle fileHandleCivs;
    private Locale localeCivs;
    private I18NBundle bundleCivs;
    private FileHandle fileHandleLoading;
    private Locale localeLoading;
    private I18NBundle bundleLoading;
    protected int iLoading_NumOfTexts;
    private KeyOutput keyOutput;
    
    protected final void updateKeyOutput() {
        if (LanguageManager.translationsKeysMode) {
            this.keyOutput = new KeyOutput() {
                @Override
                public String get(final String key) {
                    return "[" + key + "]";
                }
                
                @Override
                public String get(final String key, final int iValue) {
                    return "[" + key + "]";
                }
                
                @Override
                public String get(final String key, final String sValue) {
                    return "[" + key + "]";
                }
                
                @Override
                public String get(final String key, final String sValue, final String sValue2) {
                    return "[" + key + "]";
                }
            };
        }
        else {
            this.keyOutput = new KeyOutput() {
                @Override
                public String get(final String key) {
                    try {
                        return LanguageManager.this.bundle.get(key);
                    }
                    catch (MissingResourceException ex) {
                        Gdx.app.log("AoC", "MissingResourceException: " + key);
                        return key;
                    }
                }
                
                @Override
                public String get(final String key, final int iValue) {
                    try {
                        return LanguageManager.this.bundle.format(key, iValue);
                    }
                    catch (MissingResourceException ex) {
                        Gdx.app.log("AoC", "MissingResourceException: " + key);
                        return key;
                    }
                }
                
                @Override
                public String get(final String key, final String sValue) {
                    try {
                        return LanguageManager.this.bundle.format(key, sValue);
                    }
                    catch (MissingResourceException ex) {
                        Gdx.app.log("AoC", "MissingResourceException: " + key);
                        return key;
                    }
                }
                
                @Override
                public String get(final String key, final String sValue, final String sValue2) {
                    try {
                        return LanguageManager.this.bundle.format(key, sValue, sValue2);
                    }
                    catch (MissingResourceException ex) {
                        Gdx.app.log("AoC", "MissingResourceException: " + key);
                        return key;
                    }
                }
            };
        }
    }
    
    protected LanguageManager(final String nTag) {
        this.iLoading_NumOfTexts = 0;
        this.fileHandle = Gdx.files.internal("game/languages/Bundle");
        this.locale = new Locale(nTag);
        this.bundle = I18NBundle.createBundle(this.fileHandle, this.locale);
        this.initCivsBundle(nTag);
        this.initLoadingBundle(nTag);
        this.updateKeyOutput();
    }
    
    protected final void initCivsBundle(final String nTag) {
        this.fileHandleCivs = Gdx.files.internal("game/languages/civilizations/Bundle");
        this.localeCivs = new Locale(nTag);
        this.bundleCivs = I18NBundle.createBundle(this.fileHandleCivs, this.localeCivs);
    }
    
    protected final void initLoadingBundle(final String nTag) {
        this.fileHandleLoading = Gdx.files.internal("game/languages/loading/Bundle");
        this.localeLoading = new Locale(nTag);
        this.bundleLoading = I18NBundle.createBundle(this.fileHandleLoading, this.localeLoading);
        Gdx.app.log("", "num: " + this.getLoading("NumOfTexts"));
        try {
            this.iLoading_NumOfTexts = Integer.parseInt(this.getLoading("NumOfTexts"));
        }
        catch (IllegalArgumentException ex) {
            this.iLoading_NumOfTexts = 0;
        }
    }
    
    protected final void dispose() {
        this.fileHandle = null;
        this.locale = null;
        this.bundle = null;
        this.fileHandleCivs = null;
        this.localeCivs = null;
        this.bundleCivs = null;
        this.fileHandleLoading = null;
        this.localeLoading = null;
        this.bundleLoading = null;
    }
    
    protected String get(final String key) {
        return this.keyOutput.get(key);
    }
    
    protected String get(final String key, final int nValue) {
        return this.keyOutput.get(key, nValue);
    }
    
    protected String get(final String key, final String nValue) {
        return this.keyOutput.get(key, nValue);
    }
    
    protected String get(final String key, final String nValue, final String nValue2) {
        return this.keyOutput.get(key, nValue, nValue2);
    }
    
    protected String getCiv(final String key) {
        try {
            return this.bundleCivs.get(key);
        }
        catch (MissingResourceException ex) {
            if (key.indexOf(95) > 0) {
                try {
                    return this.bundleCivs.get(key.substring(0, key.indexOf(95)));
                }
                catch (MissingResourceException ex2) {}
            }
            try {
                if (CFG.isAndroid()) {
                    try {
                        final FileHandle file = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(key) + "/" + CFG.ideologiesManager.getRealTag(key) + "_NM");
                        return file.readString();
                    }
                    catch (GdxRuntimeException er) {
                        final FileHandle file2 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(key) + "/" + CFG.ideologiesManager.getRealTag(key) + "_NM");
                        return file2.readString();
                    }
                }
                final FileHandle file = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(key) + "/" + CFG.ideologiesManager.getRealTag(key) + "_NM");
                return file.readString();
            }
            catch (GdxRuntimeException ex3) {
                Gdx.app.log("AoC", "CivMissingResourceException: " + key);
                return key;
            }
        }
    }
    
    protected String getLoading(final String key) {
        try {
            return this.bundleLoading.get(key);
        }
        catch (MissingResourceException ex) {
            return "";
        }
        catch (NullPointerException ex2) {
            CFG.loadingTime = 0L;
            return "";
        }
    }
    
    static {
        LanguageManager.translationsKeysMode = false;
    }
    
    interface KeyOutput
    {
        String get(final String p0);
        
        String get(final String p0, final int p1);
        
        String get(final String p0, final String p1);
        
        String get(final String p0, final String p1, final String p2);
    }
}
