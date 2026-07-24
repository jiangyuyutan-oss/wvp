// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class CivBonus_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected CivBonus_Type BONUS_TYPE;
    protected float fModifier_PopGrowth;
    protected float fModifier_EconomyGrowth;
    protected float fModifier_IncomeTaxation;
    protected float fModifier_IncomeProduction;
    protected float fModifier_Research;
    protected float fModifier_MilitaryUpkeep;
    protected float fModifier_AttackBonus;
    protected float fModifier_DefenseBonus;
    protected float fModifier_MovementPoints;
    protected int iTurnsLeft;
    
    CivBonus_GameData() {
        this.BONUS_TYPE = CivBonus_Type.GOLDEN_AGE_PROSPERITY;
        this.fModifier_PopGrowth = 0.0f;
        this.fModifier_EconomyGrowth = 0.0f;
        this.fModifier_IncomeTaxation = 0.0f;
        this.fModifier_IncomeProduction = 0.0f;
        this.fModifier_Research = 0.0f;
        this.fModifier_MilitaryUpkeep = 0.0f;
        this.fModifier_AttackBonus = 0.0f;
        this.fModifier_DefenseBonus = 0.0f;
        this.fModifier_MovementPoints = 0.0f;
        this.iTurnsLeft = 0;
    }
}
