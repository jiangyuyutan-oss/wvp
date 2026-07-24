// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.DataFlavor;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import com.badlogic.gdx.utils.Clipboard;

public class LwjglClipboard implements Clipboard, ClipboardOwner
{
    @Override
    public String getContents() {
        String result = "";
        try {
            final java.awt.datatransfer.Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            final Transferable contents = clipboard.getContents(null);
            final boolean hasTransferableText = contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor);
            if (hasTransferableText) {
                try {
                    result = (String)contents.getTransferData(DataFlavor.stringFlavor);
                }
                catch (Exception ex) {}
            }
        }
        catch (Exception ex2) {}
        return result;
    }
    
    @Override
    public void setContents(final String content) {
        try {
            final StringSelection stringSelection = new StringSelection(content);
            final java.awt.datatransfer.Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringSelection, this);
        }
        catch (Exception ex) {}
    }
    
    @Override
    public void lostOwnership(final java.awt.datatransfer.Clipboard arg0, final Transferable arg1) {
    }
}
