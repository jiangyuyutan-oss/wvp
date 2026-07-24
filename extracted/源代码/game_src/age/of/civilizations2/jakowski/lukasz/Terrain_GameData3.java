// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Terrain_GameData3 implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sName;
    private String sIconName;
    private Color_GameData oColor;
    private float fMovementCost;
    private float fDefensiveModifier;
    private float fPopulationGrowthModifier;
    private float fEconomyGrowthModifier;
    private float fMilitaryUpkeepModifier;
    private float fBuildCostModifier;
    private float fBaseDevelopmentLevel;
    private int iBaseProvinceValue;
    
    protected Terrain_GameData3() {
        this.sName = "";
        this.sIconName = "";
        this.fMovementCost = 0.0f;
        this.fDefensiveModifier = 0.0f;
        this.fMilitaryUpkeepModifier = 0.0f;
        this.fPopulationGrowthModifier = 0.0f;
        this.fEconomyGrowthModifier = 0.0f;
        this.fBuildCostModifier = 0.0f;
        this.fBaseDevelopmentLevel = 0.0f;
        this.iBaseProvinceValue = 0;
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
    }
    
    protected final String getIconName() {
        return this.sIconName;
    }
    
    protected final void setIconName(final String sIconName) {
        this.sIconName = sIconName;
    }
    
    protected final Color_GameData getColor() {
        return this.oColor;
    }
    
    protected final void setColor(final Color_GameData oColor) {
        this.oColor = oColor;
    }
    
    protected final float getDefensiveModifier() {
        return this.fDefensiveModifier;
    }
    
    protected final void setDefensiveModifier(final float fDefensiveModifier) {
        this.fDefensiveModifier = fDefensiveModifier;
    }
    
    protected final float getPopulationGrowthModifier() {
        return this.fPopulationGrowthModifier;
    }
    
    protected final void setPopulationGrowthModifier(final float fPopulationGrowthModifier) {
        this.fPopulationGrowthModifier = fPopulationGrowthModifier;
    }
    
    protected final float getEconomyGrowthModifier() {
        return this.fEconomyGrowthModifier;
    }
    
    protected final void setEconomyGrowthModifier(final float fEconomyGrowthModifier) {
        this.fEconomyGrowthModifier = fEconomyGrowthModifier;
    }
    
    protected final float getBuildCostModifier() {
        return this.fBuildCostModifier;
    }
    
    protected final void setBuildCostModifier(final float fBuildCostModifier) {
        this.fBuildCostModifier = fBuildCostModifier;
    }
    
    protected final float getMilitaryUpkeepModifier() {
        return this.fMilitaryUpkeepModifier;
    }
    
    protected final void setMilitaryUpkeepModifier(final float fMilitaryUpkeepModifier) {
        this.fMilitaryUpkeepModifier = fMilitaryUpkeepModifier;
    }
    
    protected final float getMovementCost() {
        return this.fMovementCost;
    }
    
    protected final void setMovementCost(final float fMovementCost) {
        this.fMovementCost = fMovementCost;
    }
    
    protected final float getBaseDevelopmentLevel() {
        return this.fBaseDevelopmentLevel;
    }
    
    protected final void setBaseDevelopmentLevel(final float fBaseDevelopmentLevel) {
        this.fBaseDevelopmentLevel = fBaseDevelopmentLevel;
    }
    
    protected final int getBaseProvinceValue() {
        return this.iBaseProvinceValue;
    }
    
    protected final void setBaseProvinceValue(final int iBaseProvinceValue) {
        this.iBaseProvinceValue = iBaseProvinceValue;
    }
}
