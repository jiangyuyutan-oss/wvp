// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.util.UUID;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;

class SteamSharedLibraryLoader
{
    private static final PLATFORM OS;
    private static final boolean IS_64_BIT;
    private static final String SHARED_LIBRARY_EXTRACT_DIRECTORY;
    private static final String SHARED_LIBRARY_EXTRACT_PATH;
    private static final String SDK_REDISTRIBUTABLE_BIN_PATH;
    private static final String SDK_LIBRARY_PATH;
    static final boolean DEBUG;
    
    private static String getPlatformLibName(final String libName) {
        switch (SteamSharedLibraryLoader.OS) {
            case Windows: {
                return libName + (SteamSharedLibraryLoader.IS_64_BIT ? "64" : "") + ".dll";
            }
            case Linux: {
                return "lib" + libName + ".so";
            }
            case MacOS: {
                return "lib" + libName + ".dylib";
            }
            default: {
                throw new RuntimeException("Unknown host architecture");
            }
        }
    }
    
    static String getSdkRedistributableBinPath() {
        File path = null;
        switch (SteamSharedLibraryLoader.OS) {
            case Windows: {
                path = new File(SteamSharedLibraryLoader.SDK_REDISTRIBUTABLE_BIN_PATH, SteamSharedLibraryLoader.IS_64_BIT ? "win64" : "");
                break;
            }
            case Linux: {
                path = new File(SteamSharedLibraryLoader.SDK_REDISTRIBUTABLE_BIN_PATH, "linux64");
                break;
            }
            case MacOS: {
                path = new File(SteamSharedLibraryLoader.SDK_REDISTRIBUTABLE_BIN_PATH, "osx32");
                break;
            }
            default: {
                return null;
            }
        }
        return path.exists() ? path.getPath() : null;
    }
    
    static String getSdkLibraryPath() {
        File path = null;
        switch (SteamSharedLibraryLoader.OS) {
            case Windows: {
                path = new File(SteamSharedLibraryLoader.SDK_LIBRARY_PATH, SteamSharedLibraryLoader.IS_64_BIT ? "win64" : "win32");
                break;
            }
            case Linux: {
                path = new File(SteamSharedLibraryLoader.SDK_LIBRARY_PATH, "linux64");
                break;
            }
            case MacOS: {
                path = new File(SteamSharedLibraryLoader.SDK_LIBRARY_PATH, "osx32");
                break;
            }
            default: {
                return null;
            }
        }
        return path.exists() ? path.getPath() : null;
    }
    
    static void loadLibrary(final String libraryName, final String libraryPath) throws SteamException {
        try {
            final String librarySystemName = getPlatformLibName(libraryName);
            File librarySystemPath = discoverExtractLocation(SteamSharedLibraryLoader.SHARED_LIBRARY_EXTRACT_DIRECTORY + "/" + Version.getVersion(), librarySystemName);
            if (libraryPath == null) {
                extractLibrary(librarySystemPath, librarySystemName);
            }
            else {
                final File librarySourcePath = new File(libraryPath, librarySystemName);
                if (SteamSharedLibraryLoader.OS != PLATFORM.Windows) {
                    extractLibrary(librarySystemPath, librarySourcePath);
                }
                else {
                    librarySystemPath = librarySourcePath;
                }
            }
            final String absolutePath = librarySystemPath.getCanonicalPath();
            System.load(absolutePath);
        }
        catch (IOException e) {
            throw new SteamException(e);
        }
    }
    
    private static void extractLibrary(final File librarySystemPath, final String librarySystemName) throws IOException {
        extractLibrary(librarySystemPath, SteamSharedLibraryLoader.class.getResourceAsStream("/" + librarySystemName));
    }
    
    private static void extractLibrary(final File librarySystemPath, final File librarySourcePath) throws IOException {
        extractLibrary(librarySystemPath, new FileInputStream(librarySourcePath));
    }
    
    private static void extractLibrary(final File librarySystemPath, final InputStream input) throws IOException {
        if (input != null) {
            try (final FileOutputStream output = new FileOutputStream(librarySystemPath)) {
                final byte[] buffer = new byte[4096];
                while (true) {
                    final int length = input.read(buffer);
                    if (length == -1) {
                        break;
                    }
                    output.write(buffer, 0, length);
                }
                output.close();
            }
            catch (IOException e) {
                if (!librarySystemPath.exists()) {
                    throw e;
                }
            }
            finally {
                input.close();
            }
            return;
        }
        throw new IOException("Failed to read input stream for " + librarySystemPath.getCanonicalPath());
    }
    
    private static File discoverExtractLocation(final String folderName, final String fileName) throws IOException {
        if (SteamSharedLibraryLoader.SHARED_LIBRARY_EXTRACT_PATH != null) {
            final File path = new File(SteamSharedLibraryLoader.SHARED_LIBRARY_EXTRACT_PATH, fileName);
            if (canWrite(path)) {
                return path;
            }
        }
        File path = new File(System.getProperty("java.io.tmpdir") + "/" + folderName, fileName);
        if (canWrite(path)) {
            return path;
        }
        try {
            final File file = File.createTempFile(folderName, null);
            if (file.delete()) {
                path = new File(file, fileName);
                if (canWrite(path)) {
                    return path;
                }
            }
        }
        catch (IOException ex) {}
        path = new File(System.getProperty("user.home") + "/." + folderName, fileName);
        if (canWrite(path)) {
            return path;
        }
        path = new File(".tmp/" + folderName, fileName);
        if (canWrite(path)) {
            return path;
        }
        throw new IOException("No suitable extraction path found");
    }
    
    private static boolean canWrite(final File file) {
        final File folder = file.getParentFile();
        if (file.exists()) {
            if (!file.canWrite() || !canExecute(file)) {
                return false;
            }
        }
        else {
            if (!folder.exists() && !folder.mkdirs()) {
                return false;
            }
            if (!folder.isDirectory()) {
                return false;
            }
        }
        final File testFile = new File(folder, UUID.randomUUID().toString());
        try {
            new FileOutputStream(testFile).close();
            return canExecute(testFile);
        }
        catch (IOException e) {
            return false;
        }
        finally {
            testFile.delete();
        }
    }
    
    private static boolean canExecute(final File file) {
        try {
            if (file.canExecute()) {
                return true;
            }
            if (file.setExecutable(true)) {
                return file.canExecute();
            }
        }
        catch (Exception ex) {}
        return false;
    }
    
    static {
        SHARED_LIBRARY_EXTRACT_DIRECTORY = System.getProperty("com.codedisaster.steamworks.SharedLibraryExtractDirectory", "steamworks4j");
        SHARED_LIBRARY_EXTRACT_PATH = System.getProperty("com.codedisaster.steamworks.SharedLibraryExtractPath", null);
        SDK_REDISTRIBUTABLE_BIN_PATH = System.getProperty("com.codedisaster.steamworks.SDKRedistributableBinPath", "sdk/redistributable_bin");
        SDK_LIBRARY_PATH = System.getProperty("com.codedisaster.steamworks.SDKLibraryPath", "sdk/public/steam/lib");
        DEBUG = Boolean.parseBoolean(System.getProperty("com.codedisaster.steamworks.Debug", "false"));
        final String osName = System.getProperty("os.name");
        final String osArch = System.getProperty("os.arch");
        if (osName.contains("Windows")) {
            OS = PLATFORM.Windows;
        }
        else if (osName.contains("Linux")) {
            OS = PLATFORM.Linux;
        }
        else {
            if (!osName.contains("Mac")) {
                throw new RuntimeException("Unknown host architecture: " + osName + ", " + osArch);
            }
            OS = PLATFORM.MacOS;
        }
        IS_64_BIT = (osArch.equals("amd64") || osArch.equals("x86_64"));
    }
    
    enum PLATFORM
    {
        Windows, 
        Linux, 
        MacOS;
    }
}
