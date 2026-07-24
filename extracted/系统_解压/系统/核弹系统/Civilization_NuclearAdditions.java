/**
 * ============================================================
 * [核弹系统新增] Civilization — 核弹系统字段与方法
 * ============================================================
 * 
 * 【新增字段】
 *   iNumOf_NuclearReactors — 已建造核反应堆总数
 *   iNumOfTurnsForNuclearWeapon — 核武器生产周期(回合)
 *   isAtNuclearWar — 是否处于核战争状态
 * 
 * 【新增方法】
 *   getNuclearWeapons() / setNuclearWeapons() — 核武器库存
 *   getNuclearWeaponsTurn() / setNuclearWeaponsTurn() — 生产进度
 *   getNuclearWeaponsPerTurn() / setNuclearWeaponsPerTurn() — 生产周期
 *   updateNuclearWeapon() — 每回合核武器生产逻辑
 *   isAtNuclearWar() / setAtNuclearWar() — 核战争状态
 * 
 * 此文件仅展示核弹系统新增的代码段。
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;


// ===== [核弹系统新增] 字段声明 (原文件 L116, L134, L200) =====
public int iNumOf_NuclearReactors = 0;
protected static int iNumOfTurnsForNuclearWeapon = 0;
private boolean isAtNuclearWar;


// ===== [核弹系统新增] 核武器getter/setter (原文件 L2060-2092) =====
    protected final int getNuclearWeapons() {
        return this.civGameData.iNuclearWeapons;
    }

    protected final void setNuclearWeapons(int nDiplomacyPoints) {
        if (nDiplomacyPoints <= 0) {
            nDiplomacyPoints = 0;
        }
        this.civGameData.iNuclearWeapons = nDiplomacyPoints;
    }

    protected final int getNuclearWeaponsTurn() {
        return this.civGameData.iNuclearWeaponsTurn;
    }

    protected final void setNuclearWeaponsTurn(int nDiplomacyPoints) {
        this.civGameData.iNuclearWeaponsTurn = nDiplomacyPoints;
    }

    protected final int getNuclearWeaponsPerTurn() {
        return this.civGameData.iNuclearWeaponsPerTurn;
    }

    protected final void setFirstReactor(boolean iFirstReactor) {
        this.civGameData.iFirstReactor = iFirstReactor;
    }

    protected final boolean isFirstReactor() {
        return this.civGameData.iFirstReactor;
    }

    protected final void setNuclearWeaponsPerTurn(int nDiplomacyPoints) {
        this.civGameData.iNuclearWeaponsPerTurn = nDiplomacyPoints;
    }


// ===== [核弹系统新增] updateNuclearWeapon — 每回合核武生产 (原文件 L2801-2818) =====
    public void updateNuclearWeapon() {
        int provincesWithReactor = 0;
        boolean nuclearDeveloping = false;
        for (int provinceId : this.lProvinces) {
            if (CFG.game.getProvince(provinceId).getLevelOfNuclearReactor() <= 0) continue;
            ++provincesWithReactor;
            nuclearDeveloping = true;
        }
        if (provincesWithReactor >= 40) {
            provincesWithReactor = 39;
        }
        this.setNuclearWeaponsPerTurn(40 - provincesWithReactor);
        if (this.getNuclearWeaponsTurn() >= this.getNuclearWeaponsPerTurn()) {
            this.setNuclearWeaponsTurn(0);
            this.setNuclearWeapons(this.getNuclearWeapons() + 1);
            this.getCivilization_Diplomacy_GameData().messageBox.addMessage((Message)new Message_Producted_NuclearWeapon(this.iCivID, 0));
        } else if (nuclearDeveloping) {
            this.setNuclearWeaponsTurn(this.getNuclearWeaponsTurn() + 1);
        }


// ===== [核弹系统新增] 核战争状态 (原文件 L2822-2827) =====
    public boolean isAtNuclearWar() {
        return this.isAtNuclearWar;
    }

    public void setAtNuclearWar() {
        this.isAtNuclearWar = true;
    }

