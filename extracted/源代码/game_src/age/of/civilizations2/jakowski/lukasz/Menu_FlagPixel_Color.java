// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class Menu_FlagPixel_Color
{
    private List<Float> lR;
    private List<Float> lG;
    private List<Float> lB;
    private List<Float> lA;
    
    protected Menu_FlagPixel_Color() {
        this.lR = new ArrayList<Float>();
        this.lG = new ArrayList<Float>();
        this.lB = new ArrayList<Float>();
        this.lA = new ArrayList<Float>();
        for (int i = 0; i < CFG.CIV_FLAG_WIDTH; ++i) {
            for (int j = 0; j < CFG.CIV_FLAG_HEIGHT; ++j) {
                this.lR.add(1.0f);
                this.lG.add(1.0f);
                this.lB.add(1.0f);
                this.lA.add(1.0f);
            }
        }
        this.lA.set(0, 0.0f);
        this.lA.set(CFG.CIV_FLAG_WIDTH - 1, 0.0f);
        this.lA.set(CFG.CIV_FLAG_WIDTH * CFG.CIV_FLAG_HEIGHT - 1, 0.0f);
        this.lA.set(CFG.CIV_FLAG_WIDTH * CFG.CIV_FLAG_HEIGHT - 1 - CFG.CIV_FLAG_WIDTH + 1, 0.0f);
    }
    
    protected final float getR(final int ID) {
        return this.lR.get(ID);
    }
    
    protected final void setR(final int ID, final float nR) {
        this.lR.set(ID, nR);
    }
    
    protected final float getG(final int ID) {
        return this.lG.get(ID);
    }
    
    protected final void setG(final int ID, final float nG) {
        this.lG.set(ID, nG);
    }
    
    protected final float getB(final int ID) {
        return this.lB.get(ID);
    }
    
    protected final void setB(final int ID, final float nB) {
        this.lB.set(ID, nB);
    }
    
    protected final float getA(final int ID) {
        return this.lA.get(ID);
    }
    
    protected final void setA(final int ID, final float nA) {
        this.lA.set(ID, nA);
    }
}
