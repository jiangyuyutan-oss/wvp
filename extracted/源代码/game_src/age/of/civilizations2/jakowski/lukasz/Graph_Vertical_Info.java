// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class Graph_Vertical_Info
{
    private List<String> lTexts;
    private int iTextsSize;
    private List<Integer> lTextWidths;
    private List<Color> lColors;
    private boolean moveable;
    private boolean moveRight;
    private int iTextWidth;
    private int iTextPosX;
    private long lTime;
    private List<Integer> lSortedIDs;
    
    protected Graph_Vertical_Info(final List<String> nTexts, final List<Color> nColors, final int iWidth, final boolean nSortText) {
        this.lTexts = null;
        this.iTextsSize = 0;
        this.lTextWidths = null;
        this.lColors = null;
        this.moveable = false;
        this.moveRight = false;
        this.iTextWidth = 0;
        this.iTextPosX = 0;
        this.lTime = 0L;
        this.lSortedIDs = null;
        this.iTextsSize = nTexts.size();
        this.lTexts = new ArrayList<String>();
        this.lColors = new ArrayList<Color>();
        this.lSortedIDs = new ArrayList<Integer>();
        final List<Boolean> tempAdded = new ArrayList<Boolean>();
        for (int i = 0; i < this.iTextsSize; ++i) {
            this.lSortedIDs.add(i);
            tempAdded.add(false);
        }
        if (nSortText) {
            while (nTexts.size() != this.lTexts.size()) {
                int nMinID = 0;
                for (int j = 0; j < this.iTextsSize; ++j) {
                    if (!tempAdded.get(j)) {
                        nMinID = j;
                        break;
                    }
                }
                for (int j = nMinID + 1; j < this.iTextsSize; ++j) {
                    if (!tempAdded.get(j) && CFG.compareAlphabetic_TwoString(nTexts.get(nMinID), nTexts.get(j))) {
                        nMinID = j;
                    }
                }
                this.lTexts.add(nTexts.get(nMinID));
                this.lColors.add(nColors.get(nMinID));
                tempAdded.set(nMinID, true);
                this.lSortedIDs.set(nMinID, this.lTexts.size() - 1);
            }
        }
        else {
            this.lTexts = nTexts;
            this.lColors = nColors;
        }
        this.lTextWidths = new ArrayList<Integer>();
        CFG.fontMain.getData().setScale(0.7f);
        for (int i = 0; i < this.iTextsSize; ++i) {
            CFG.glyphLayout.setText(CFG.fontMain, this.lTexts.get(i));
            this.iTextWidth += (int)CFG.glyphLayout.width;
            this.lTextWidths.add((int)CFG.glyphLayout.width);
        }
        CFG.fontMain.getData().setScale(1.0f);
        this.iTextWidth += CFG.PADDING * this.iTextsSize + CFG.PADDING * (this.iTextsSize - 1) + (int)(CFG.TEXT_HEIGHT * 0.7f * this.iTextsSize);
        this.updateMoveable(iWidth);
    }
    
    protected final void updateMoveable(final int iWidth) {
        if (this.iTextWidth > iWidth) {
            this.moveable = true;
            this.resetMoveable();
        }
        else {
            this.resetMoveable();
            this.moveable = false;
            this.iTextPosX = iWidth / 2 - this.iTextWidth / 2;
        }
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth) {
        if (this.moveable) {
            final Rectangle clipBounds = new Rectangle((float)nPosX, (float)(CFG.GAME_HEIGHT - nPosY), (float)nWidth, (float)(-(int)(CFG.TEXT_HEIGHT * 0.7f) - CFG.PADDING));
            oSB.flush();
            ScissorStack.pushScissors(clipBounds);
            if (this.lTime < System.currentTimeMillis() - 45L) {
                this.lTime = System.currentTimeMillis();
                if (this.moveRight) {
                    --this.iTextPosX;
                    if (-this.iTextPosX + nWidth >= this.iTextWidth + CFG.PADDING) {
                        this.moveRight = !this.moveRight;
                    }
                    CFG.setRender_3(true);
                }
                else {
                    ++this.iTextPosX;
                    if (this.iTextPosX >= 0) {
                        this.moveRight = !this.moveRight;
                    }
                    CFG.setRender_3(true);
                }
            }
            else {
                CFG.setRender_3(true);
            }
        }
        int i = 0;
        int tempOffsetX = 0;
        while (i < this.iTextsSize) {
            oSB.setColor(this.lColors.get(i));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + tempOffsetX + this.iTextPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), (int)(CFG.TEXT_HEIGHT * 0.7f), (int)(CFG.TEXT_HEIGHT * 0.7f));
            oSB.setColor(new Color(this.lColors.get(i).r, this.lColors.get(i).g, this.lColors.get(i).b, 0.7f));
            ImageManager.getImage(Images.gradient).draw(oSB, nPosX + tempOffsetX + this.iTextPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), (int)(CFG.TEXT_HEIGHT * 0.7f), (int)(CFG.TEXT_HEIGHT * 0.7f));
            tempOffsetX += (int)(CFG.TEXT_HEIGHT * 0.7f) + CFG.PADDING;
            CFG.drawTextWithShadow(oSB, this.lTexts.get(i), nPosX + tempOffsetX + this.iTextPosX, nPosY, new Color(this.lColors.get(i).r, this.lColors.get(i).g, this.lColors.get(i).b, 0.7f));
            tempOffsetX += this.lTextWidths.get(i) + CFG.PADDING;
            ++i;
        }
        if (this.moveable) {
            try {
                oSB.flush();
                ScissorStack.popScissors();
            }
            catch (IllegalStateException ex) {}
        }
    }
    
    protected final void resetMoveable() {
        this.iTextPosX = 0;
        this.moveRight = true;
    }
    
    protected final int getTextSize() {
        return this.iTextsSize;
    }
    
    protected final String getText(final int i) {
        return this.lTexts.get(i);
    }
    
    protected final int getSortedID(final int i) {
        return this.lSortedIDs.get(i);
    }
    
    protected final List<Color> getColors() {
        return this.lColors;
    }
}
