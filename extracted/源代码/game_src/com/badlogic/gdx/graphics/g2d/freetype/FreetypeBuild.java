// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d.freetype;

import com.badlogic.gdx.jnigen.BuildConfig;
import com.badlogic.gdx.jnigen.AntScriptGenerator;
import com.badlogic.gdx.jnigen.NativeCodeGenerator;
import com.badlogic.gdx.jnigen.BuildTarget;

public class FreetypeBuild
{
    public static void main(final String[] args) throws Exception {
        final String[] headers = { "freetype-2.6.2/include" };
        final String[] sources = { "freetype-2.6.2/src/base/ftsystem.c", "freetype-2.6.2/src/base/ftinit.c", "freetype-2.6.2/src/base/ftdebug.c", "freetype-2.6.2/src/base/ftbase.c", "freetype-2.6.2/src/base/ftbbox.c", "freetype-2.6.2/src/base/ftglyph.c", "freetype-2.6.2/src/base/ftbdf.c", "freetype-2.6.2/src/base/ftbitmap.c", "freetype-2.6.2/src/base/ftcid.c", "freetype-2.6.2/src/base/ftfstype.c", "freetype-2.6.2/src/base/ftgasp.c", "freetype-2.6.2/src/base/ftgxval.c", "freetype-2.6.2/src/base/ftlcdfil.c", "freetype-2.6.2/src/base/ftmm.c", "freetype-2.6.2/src/base/ftotval.c", "freetype-2.6.2/src/base/ftpatent.c", "freetype-2.6.2/src/base/ftpfr.c", "freetype-2.6.2/src/base/ftstroke.c", "freetype-2.6.2/src/base/ftsynth.c", "freetype-2.6.2/src/base/fttype1.c", "freetype-2.6.2/src/base/ftwinfnt.c", "freetype-2.6.2/src/base/ftxf86.c", "freetype-2.6.2/src/bdf/bdf.c", "freetype-2.6.2/src/cff/cff.c", "freetype-2.6.2/src/cid/type1cid.c", "freetype-2.6.2/src/pcf/pcf.c", "freetype-2.6.2/src/pfr/pfr.c", "freetype-2.6.2/src/sfnt/sfnt.c", "freetype-2.6.2/src/truetype/truetype.c", "freetype-2.6.2/src/type1/type1.c", "freetype-2.6.2/src/type42/type42.c", "freetype-2.6.2/src/winfonts/winfnt.c", "freetype-2.6.2/src/raster/raster.c", "freetype-2.6.2/src/smooth/smooth.c", "freetype-2.6.2/src/autofit/autofit.c", "freetype-2.6.2/src/cache/ftcache.c", "freetype-2.6.2/src/gzip/ftgzip.c", "freetype-2.6.2/src/lzw/ftlzw.c", "freetype-2.6.2/src/bzip2/ftbzip2.c", "freetype-2.6.2/src/gxvalid/gxvalid.c", "freetype-2.6.2/src/otvalid/otvalid.c", "freetype-2.6.2/src/psaux/psaux.c", "freetype-2.6.2/src/pshinter/pshinter.c", "freetype-2.6.2/src/psnames/psnames.c" };
        final BuildTarget win32home = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Windows, false);
        win32home.compilerPrefix = "";
        win32home.buildFileName = "build-windows32home.xml";
        win32home.excludeFromMasterBuildFile = true;
        win32home.headerDirs = headers;
        win32home.cIncludes = sources;
        final StringBuilder sb = new StringBuilder();
        final BuildTarget buildTarget = win32home;
        buildTarget.cFlags = sb.append(buildTarget.cFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb2 = new StringBuilder();
        final BuildTarget buildTarget2 = win32home;
        buildTarget2.cppFlags = sb2.append(buildTarget2.cppFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final BuildTarget win32 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Windows, false);
        win32.headerDirs = headers;
        win32.cIncludes = sources;
        final StringBuilder sb3 = new StringBuilder();
        final BuildTarget buildTarget3 = win32;
        buildTarget3.cFlags = sb3.append(buildTarget3.cFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb4 = new StringBuilder();
        final BuildTarget buildTarget4 = win32;
        buildTarget4.cppFlags = sb4.append(buildTarget4.cppFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final BuildTarget win33 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Windows, true);
        win33.headerDirs = headers;
        win33.cIncludes = sources;
        final StringBuilder sb5 = new StringBuilder();
        final BuildTarget buildTarget5 = win33;
        buildTarget5.cFlags = sb5.append(buildTarget5.cFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb6 = new StringBuilder();
        final BuildTarget buildTarget6 = win33;
        buildTarget6.cppFlags = sb6.append(buildTarget6.cppFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final BuildTarget lin32 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Linux, false);
        lin32.headerDirs = headers;
        lin32.cIncludes = sources;
        final StringBuilder sb7 = new StringBuilder();
        final BuildTarget buildTarget7 = lin32;
        buildTarget7.cFlags = sb7.append(buildTarget7.cFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb8 = new StringBuilder();
        final BuildTarget buildTarget8 = lin32;
        buildTarget8.cppFlags = sb8.append(buildTarget8.cppFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final BuildTarget lin33 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Linux, true);
        lin33.headerDirs = headers;
        lin33.cIncludes = sources;
        final StringBuilder sb9 = new StringBuilder();
        final BuildTarget buildTarget9 = lin33;
        buildTarget9.cFlags = sb9.append(buildTarget9.cFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb10 = new StringBuilder();
        final BuildTarget buildTarget10 = lin33;
        buildTarget10.cppFlags = sb10.append(buildTarget10.cppFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final BuildTarget mac = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.MacOsX, false);
        mac.headerDirs = headers;
        mac.cIncludes = sources;
        final StringBuilder sb11 = new StringBuilder();
        final BuildTarget buildTarget11 = mac;
        buildTarget11.cFlags = sb11.append(buildTarget11.cFlags).append(" -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb12 = new StringBuilder();
        final BuildTarget buildTarget12 = mac;
        buildTarget12.cppFlags = sb12.append(buildTarget12.cppFlags).append(" -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb13 = new StringBuilder();
        final BuildTarget buildTarget13 = mac;
        buildTarget13.linkerFlags = sb13.append(buildTarget13.linkerFlags).append(" -framework CoreServices -framework Carbon").toString();
        final BuildTarget mac2 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.MacOsX, true);
        mac2.headerDirs = headers;
        mac2.cIncludes = sources;
        final StringBuilder sb14 = new StringBuilder();
        final BuildTarget buildTarget14 = mac2;
        buildTarget14.cFlags = sb14.append(buildTarget14.cFlags).append(" -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb15 = new StringBuilder();
        final BuildTarget buildTarget15 = mac2;
        buildTarget15.cppFlags = sb15.append(buildTarget15.cppFlags).append(" -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb16 = new StringBuilder();
        final BuildTarget buildTarget16 = mac2;
        buildTarget16.linkerFlags = sb16.append(buildTarget16.linkerFlags).append(" -framework CoreServices -framework Carbon").toString();
        final BuildTarget android = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Android, false);
        android.headerDirs = headers;
        android.cIncludes = sources;
        final StringBuilder sb17 = new StringBuilder();
        final BuildTarget buildTarget17 = android;
        buildTarget17.cFlags = sb17.append(buildTarget17.cFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb18 = new StringBuilder();
        final BuildTarget buildTarget18 = android;
        buildTarget18.cppFlags = sb18.append(buildTarget18.cppFlags).append(" -std=c99 -DFT2_BUILD_LIBRARY").toString();
        final BuildTarget ios = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.IOS, false);
        ios.headerDirs = headers;
        ios.cIncludes = sources;
        final StringBuilder sb19 = new StringBuilder();
        final BuildTarget buildTarget19 = ios;
        buildTarget19.cFlags = sb19.append(buildTarget19.cFlags).append(" -DFT2_BUILD_LIBRARY").toString();
        final StringBuilder sb20 = new StringBuilder();
        final BuildTarget buildTarget20 = ios;
        buildTarget20.cppFlags = sb20.append(buildTarget20.cppFlags).append(" -DFT2_BUILD_LIBRARY").toString();
        new NativeCodeGenerator().generate();
        new AntScriptGenerator().generate(new BuildConfig("gdx-freetype"), new BuildTarget[] { win32home, win32, win33, lin32, lin33, mac, mac2, android, ios });
    }
}
