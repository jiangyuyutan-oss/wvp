/**
 * ============================================================
 * [核弹系统新增] MenuManager — 核弹系统菜单管理
 * ============================================================
 * 
 * 【新增菜单状态常量】
 *   INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK
 * 
 * 【新增方法】
 *   updateInGame_TOP_NuclearWeapons(nCivID) — 更新顶部核武数量显示
 *   rebuildInGame_DestroyNuclearReactor(provinceID) — 重建摧毁菜单
 *   rebuildInGame_BuildNuclearReactor(provinceID) — 重建造建菜单
 *   setVisible_InGame_ProvinceAction_NuclearAttack(visible) — 控制核攻击菜单可见性
 *   rebuildInGame_ProvinceAction_NuclearAttack() — 重建核攻击菜单
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;


// ===== [核弹系统新增] 菜单状态常量 (原文件 L1166) =====
    private static int INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK = -1;


// ===== [核弹系统新增] 核攻击菜单初始化 (原文件 L1753) =====
                        INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK = this.addNextMenuToView(this.INGAME, (SliderMenu)new Menu_InGame_ProvinceAction_NuclearAttack());


// ===== [核弹系统新增] updateInGame_TOP_NuclearWeapons (原文件 L5691-5693) =====
    protected final void updateInGame_TOP_NuclearWeapons(int nCivID) {
        this.menus.get(this.INGAME).get(0).getMenuElement(13).setWidth(1);
        this.menus.get(this.INGAME).get(0).getMenuElement(13).setText("" + CFG.game.getCiv(nCivID).getNuclearWeapons());
        this.menus.get(this.INGAME).get(0).getMenuElement(13).setVisible(true);


// ===== [核弹系统新增] rebuildInGame_DestroyNuclearReactor (原文件 L9101-9107) =====
    protected final void rebuildInGame_DestroyNuclearReactor(int nProvinceID) {
        this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).setVisible(false);
        int tPosX = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getPosX();
        int tPosY = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getPosY();
        int tWidth = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getWidth();
        int tHeight = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getHeight();
        this.menus.get(this.INGAME).set(this.INGAME_SEND_MESSAGE, (SliderMenu)new Menu_InGame_Destroy_NuclearReactor(nProvinceID));
        if (tHeight > this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElement(this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElementsSize() - 1).getPosY() + this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElement(this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElementsSize() - 1).getHeight() + CFG.PADDING) {


// ===== [核弹系统新增] rebuildInGame_BuildNuclearReactor (原文件 L9331-9337) =====
    protected final void rebuildInGame_BuildNuclearReactor(int nProvinceID) {
        this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).setVisible(false);
        int tPosX = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getPosX();
        int tPosY = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getPosY();
        int tWidth = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getWidth();
        int tHeight = this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getHeight();
        this.menus.get(this.INGAME).set(this.INGAME_SEND_MESSAGE, (SliderMenu)new Menu_InGame_Build_NuclearReactor(nProvinceID));
        if (tHeight > this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElement(this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElementsSize() - 1).getPosY() + this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElement(this.menus.get(this.INGAME).get(this.INGAME_SEND_MESSAGE).getMenuElementsSize() - 1).getHeight() + CFG.PADDING) {


// ===== [核弹系统新增] setVisible_InGame_ProvinceAction_NuclearAttack (原文件 L9813-9817) =====
    protected final void setVisible_InGame_ProvinceAction_NuclearAttack(boolean visible) {
        if (visible) {
            this.menus.get(this.INGAME).set(INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK, (SliderMenu)new Menu_InGame_ProvinceAction_NuclearAttack());
        }
        this.menus.get(this.INGAME).get(INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK).setVisible(visible);
    }


// ===== [核弹系统新增] rebuildInGame_ProvinceAction_NuclearAttack (原文件 L10580-10584) =====
    public void rebuildInGame_ProvinceAction_NuclearAttack() {
        this.menus.get(this.INGAME).remove(INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK);
        boolean visible = this.menus.get(this.INGAME).get(INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK).getVisible();
        INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK = this.addNextMenuToView(this.INGAME, (SliderMenu)new Menu_InGame_ProvinceAction_NuclearAttack());
        this.menus.get(this.INGAME).get(INGAME_PROVINCE_ACTION_NUCLEAR_ATTACK).setVisible(visible);
    }

