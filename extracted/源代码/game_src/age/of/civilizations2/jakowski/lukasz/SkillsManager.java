// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class SkillsManager
{
    protected static final int MAX_POINTS_POP_GROWTH = 25;
    protected static final float PER_POINT_POP_GROWTH = 0.75f;
    protected static final int MAX_POINTS_ECONOMY_GROWTH = 25;
    protected static final float PER_POINT_ECONOMY_GROWTH = 0.75f;
    protected static final int MAX_POINTS_INCOME_TAXATION = 25;
    protected static final float PER_POINT_INCOME_TAXATION = 0.2f;
    protected static final int MAX_POINTS_INCOME_PRODUCTION = 25;
    protected static final float PER_POINT_INCOME_PRODUCTION = 0.25f;
    protected static final int MAX_POINTS_ADMINISTRATION = 20;
    protected static final float PER_POINT_ADMINISTRATION = 0.3f;
    protected static final int MAX_POINTS_MILITARY_UPKEEP = 30;
    protected static final float PER_POINT_MILITARY_UPKEEP = 0.35f;
    protected static final int MAX_POINTS_RESEARCH = 30;
    protected static final float PER_POINT_RESEARCH = 0.75f;
    protected static final int MAX_POINTS_COLONIZATION = 15;
    protected static final float PER_POINT_COLONIZATION = 1.0f;
    
    protected static final boolean canAdd_PopGrowth(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH < 25;
    }
    
    protected static final void add_PopGrowth(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_PopGrowth -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH * 0.75f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH + 1, 25);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_PopGrowth += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH * 0.75f / 100.0f;
    }
    
    protected static final boolean canAdd_EcoGrowth(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ECONOMY_GROWTH < 25;
    }
    
    protected static final void add_EcoGrowth(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_EconomyGrowth -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ECONOMY_GROWTH * 0.75f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ECONOMY_GROWTH = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ECONOMY_GROWTH + 1, 25);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_EconomyGrowth += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ECONOMY_GROWTH * 0.75f / 100.0f;
    }
    
    protected static final boolean canAdd_IncomeTaxation(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION < 25;
    }
    
    protected static final void add_IncomeTaxation(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_IncomeTaxation -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION * 0.2f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION + 1, 25);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_IncomeTaxation += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION * 0.2f / 100.0f;
    }
    
    protected static final boolean canAdd_IncomeProduction(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_PRODUCTION < 25;
    }
    
    protected static final void add_IncomeProduction(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_IncomeProduction -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_PRODUCTION * 0.25f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_PRODUCTION = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_PRODUCTION + 1, 25);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_IncomeProduction += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_PRODUCTION * 0.25f / 100.0f;
    }
    
    protected static final boolean canAdd_Administration(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION < 20;
    }
    
    protected static final void add_Administration(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_Administration += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION * 0.3f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION + 1, 20);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_Administration -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION * 0.3f / 100.0f;
    }
    
    protected static final boolean canAdd_MilitaryUpkeep(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_MILITARY_UPKEEP < 30;
    }
    
    protected static final void add_MilitaryUpkeep(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_MilitaryUpkeep += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_MILITARY_UPKEEP * 0.35f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_MILITARY_UPKEEP = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_MILITARY_UPKEEP + 1, 30);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_MilitaryUpkeep -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_MILITARY_UPKEEP * 0.35f / 100.0f;
    }
    
    protected static final boolean canAdd_Research(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_RESEARCH < 30;
    }
    
    protected static final void add_Research(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_Research -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_RESEARCH * 0.75f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_RESEARCH = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_RESEARCH + 1, 30);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_Research += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_RESEARCH * 0.75f / 100.0f;
    }
    
    protected static final boolean canAdd_Colonization(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.skills.POINTS_COLONIZATION < 15;
    }
    
    protected static final void add_Colonization(final int nCivID) {
        if (CFG.game.getCiv(nCivID).civGameData.skills.getPointsLeft(nCivID) <= 0) {
            return;
        }
        final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
        civGameData.fModifier_ColonizationCost -= CFG.game.getCiv(nCivID).civGameData.skills.POINTS_COLONIZATION * 1.0f / 100.0f;
        CFG.game.getCiv(nCivID).civGameData.skills.POINTS_COLONIZATION = Math.min(CFG.game.getCiv(nCivID).civGameData.skills.POINTS_COLONIZATION + 1, 15);
        final Save_Civ_GameData civGameData2 = CFG.game.getCiv(nCivID).civGameData;
        civGameData2.fModifier_ColonizationCost += CFG.game.getCiv(nCivID).civGameData.skills.POINTS_COLONIZATION * 1.0f / 100.0f;
    }
}
