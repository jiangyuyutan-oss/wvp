// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Start_The_Game_Data
{
    private long lTime;
    private float fProvincesAlpha;
    private float fCapitalsAlpha;
    private float fWastelandAlpha;
    private float fStaightLinePercentage;
    private float fDashedLinePercentage;
    private boolean ready;
    private boolean reverse;
    private final int TIME_PROVINCE_ALPHA = 3250;
    private final int TIME_CAPITALS_PROVINCE_ALPHA = 1500;
    private final int TIME_STRAIGHT_LINE = 1250;
    private final int TIME_DASHED_LINE = 3500;
    protected final float TIMER_MODFIER_END_GAME = 1.3f;
    
    protected Start_The_Game_Data(final boolean reverse) {
        this.ready = false;
        this.reverse = false;
        if (reverse) {
            this.lTime = System.currentTimeMillis();
            this.fProvincesAlpha = (float)CFG.settingsManager.PROVINCE_ALPHA;
            this.fCapitalsAlpha = (float)CFG.settingsManager.PROVINCE_ALPHA;
            this.fWastelandAlpha = CFG.settingsManager.PROVINCE_ALPHA_WASTELAND * 255.0f;
            this.fStaightLinePercentage = 100.0f;
            this.fDashedLinePercentage = 100.0f;
        }
        else {
            this.lTime = System.currentTimeMillis();
            this.fProvincesAlpha = 0.0f;
            this.fCapitalsAlpha = 0.0f;
            this.fWastelandAlpha = 0.0f;
            this.fStaightLinePercentage = 2.0f;
            this.fDashedLinePercentage = 2.0f;
        }
        this.reverse = reverse;
    }
    
    protected final void updateData() {
        if (this.reverse) {
            this.fProvincesAlpha -= Math.abs((System.currentTimeMillis() - this.lTime) / 4225.0f * CFG.settingsManager.PROVINCE_ALPHA);
            this.fCapitalsAlpha = this.fProvincesAlpha;
            if (this.fProvincesAlpha < 0.0f) {
                this.fProvincesAlpha = 0.0f;
                this.fCapitalsAlpha = 0.0f;
            }
            this.fWastelandAlpha -= Math.abs((System.currentTimeMillis() - this.lTime) / 4225.0f * (CFG.settingsManager.PROVINCE_ALPHA_WASTELAND * 255.0f));
            if (this.fWastelandAlpha < 0.0f) {
                this.fWastelandAlpha = 0.0f;
            }
            this.fStaightLinePercentage -= (System.currentTimeMillis() - this.lTime) / 4550.0f * 98.0f;
            if (this.fStaightLinePercentage < 0.0f) {
                this.fStaightLinePercentage = 0.0f;
                this.ready = true;
            }
            this.fDashedLinePercentage -= (System.currentTimeMillis() - this.lTime) / 1625.0f * 98.0f;
            if (this.fDashedLinePercentage < 0.0f) {
                this.fDashedLinePercentage = 0.0f;
            }
            this.lTime = System.currentTimeMillis();
        }
        else {
            this.fProvincesAlpha += Math.abs((System.currentTimeMillis() - this.lTime) / 3250.0f * CFG.settingsManager.PROVINCE_ALPHA);
            if (this.fProvincesAlpha > CFG.settingsManager.PROVINCE_ALPHA) {
                this.fProvincesAlpha = (float)CFG.settingsManager.PROVINCE_ALPHA;
            }
            this.fWastelandAlpha += Math.abs((System.currentTimeMillis() - this.lTime) / 3250.0f * (CFG.settingsManager.PROVINCE_ALPHA_WASTELAND * 255.0f));
            if (this.fWastelandAlpha > CFG.settingsManager.PROVINCE_ALPHA_WASTELAND * 255.0f) {
                this.fWastelandAlpha = CFG.settingsManager.PROVINCE_ALPHA_WASTELAND * 255.0f;
            }
            this.fCapitalsAlpha += Math.abs((System.currentTimeMillis() - this.lTime) / 1500.0f * CFG.settingsManager.PROVINCE_ALPHA);
            if (this.fCapitalsAlpha > CFG.settingsManager.PROVINCE_ALPHA) {
                this.fCapitalsAlpha = (float)CFG.settingsManager.PROVINCE_ALPHA;
            }
            this.fStaightLinePercentage += (System.currentTimeMillis() - this.lTime) / 1250.0f * 98.0f;
            if (this.fStaightLinePercentage > 100.0f) {
                this.fStaightLinePercentage = 100.0f;
            }
            this.fDashedLinePercentage += (System.currentTimeMillis() - this.lTime) / 3500.0f * 98.0f;
            if (this.fDashedLinePercentage > 100.0f) {
                this.fDashedLinePercentage = 100.0f;
                this.ready = true;
                Menu_StartTheGame.done();
            }
            this.lTime = System.currentTimeMillis();
        }
    }
    
    protected final int getProvincesAlpha() {
        return (int)Math.abs(this.fProvincesAlpha);
    }
    
    protected final int getCapitalsAlpha() {
        return (int)Math.abs(this.fCapitalsAlpha);
    }
    
    protected final int getWastelandAlpha() {
        return (int)Math.abs(this.fWastelandAlpha);
    }
    
    protected final float getStraightLinePercentage() {
        return this.fStaightLinePercentage / 100.0f;
    }
    
    protected final float getDashedLinePercentage() {
        return this.fDashedLinePercentage / 100.0f;
    }
    
    protected final boolean getIsDone() {
        return this.ready;
    }
}
