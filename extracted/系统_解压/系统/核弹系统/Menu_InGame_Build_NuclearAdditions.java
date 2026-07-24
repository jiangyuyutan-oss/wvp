/**
 * ============================================================
 * [核弹系统新增] Menu_InGame_Build — 建造菜单核反应堆按钮集成
 * ============================================================
 * 
 * 在建造菜单中新增核反应堆的建造/升级/摧毁按钮:
 *   - 显示核反应堆当前等级和下一级信息
 *   - 建造按钮(hover工具提示: 成本/移动力/建造回合/科技需求)
 *   - 完成建造后的文本(CreatingNuclearWeapon, CreatingNuclearWeaponPerTurn)
 *   - 摧毁按钮(MinimizeNuclearDamage提示)
 *   - 已满级/正在建造中的禁用状态
 * 
 * 此文件仅展示核弹系统新增的代码段。
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;


// ===== [核弹系统新增] 核反应堆建造按钮及工具提示 (原文件 L881-1045) =====
            canDestroy = CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() > 0;
            menuElements.add(new Button_Build(BuildingsManager.getNuclearReactor_Name(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1), Images.top_nuclear_weapons, BuildingsManager.getNuclearReactor_BuildCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1, BuildingsManager.iBuildInProvinceID), BuildingsManager.getNuclearReactor_BuildMovementCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1), 0, tPosY += menuElements.get(menuElements.size() - 1).getHeight(), canDestroy ? tempW - Button_Build_Destroy.getButtonWidth() : tempW, true, CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() == BuildingsManager.getNuclearReactor_MaxLevel(), CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.NUCLEAR_REACTOR), BuildingsManager.getNuclearReactor_TechLevel(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1)){

                @Override
                protected void actionElement(int iID) {
                    if (CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() == BuildingsManager.getNuclearReactor_MaxLevel()) {
                        CFG.toast.setInView(CFG.langManager.get("Built"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                    } else if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.NUCLEAR_REACTOR) > 0) {
                        CFG.toast.setInView(CFG.langManager.get("InConstruction"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                    } else {
                        CFG.menuManager.rebuildInGame_BuildNuclearReactor(BuildingsManager.iBuildInProvinceID);
                    }
                }

                @Override
                protected void buildElementHover() {
                    ArrayList<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    ArrayList<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    if (CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() == BuildingsManager.getNuclearReactor_MaxLevel()) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get(BuildingsManager.getNuclearReactor_Name(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor())) + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName().length() > 0 ? CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName() : CFG.langManager.get("Province")));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getCivID(), CFG.PADDING, 0));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.icon_check_true, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" - "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("CreatingNuclearWeapon"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("CreatingNuclearWeaponPerTurn"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    } else if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.NUCLEAR_REACTOR) > 0) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("InConstruction"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.NUCLEAR_REACTOR))));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" [" + CFG.langManager.get("TurnsX", CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.NUCLEAR_REACTOR)) + "]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.time, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get(BuildingsManager.getNuclearReactor_Name(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1)) + ": ", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName().length() > 0 ? CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName() : CFG.langManager.get("Province")));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getCivID(), CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    } else {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("BuildNuclearReactorIn") + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName().length() > 0 ? CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName() : CFG.langManager.get("Province")));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getCivID(), CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" - "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("CreatingNuclearWeapon"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("CreatingNuclearWeaponPerTurn"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Cost") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + BuildingsManager.getNuclearReactor_BuildCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1, BuildingsManager.iBuildInProvinceID), CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() >= (long)BuildingsManager.getNuclearReactor_BuildCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1, BuildingsManager.iBuildInProvinceID) ? CFG.COLOR_INGAME_GOLD : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MovementPoints") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (float)BuildingsManager.getNuclearReactor_BuildMovementCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1) / 10.0f, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= BuildingsManager.getNuclearReactor_BuildMovementCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1) ? CFG.COLOR_INGAME_MOVEMENT : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_movement_points, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ConstructionWillTakeXurns", BuildingsManager.getNuclearReactor_Construction(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1))));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.time, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("RequiredTechnologyLevel") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (float)((int)(BuildingsManager.getNuclearReactor_TechLevel(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1) * 100.0f)) / 100.0f, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getTechnologyLevel() >= BuildingsManager.getNuclearReactor_TechLevel(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1) ? CFG.COLOR_TEXT_TECHNOLOGY : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.technology, CFG.PADDING, 0));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getTechnologyLevel() >= BuildingsManager.getNuclearReactor_TechLevel(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() + 1) ? Images.icon_check_true : Images.icon_check_false, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    }
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
            });
            menuElements.get(menuElements.size() - 1).setHeight(CFG.BUTTON_HEIGHT * 3 / 5);
            menuElements.get(menuElements.size() - 1).setCurrent(tRow);
            if (canDestroy) {
                menuElements.add(new Button_Build_Destroy(tempW - Button_Build_Destroy.getButtonWidth(), tPosY, Button_Build_Destroy.getButtonWidth(), CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfNuclearReactor() > 0){

                    @Override
                    protected void actionElement(int iID) {
                        CFG.menuManager.rebuildInGame_DestroyNuclearReactor(BuildingsManager.iBuildInProvinceID);
                    }
                });
                menuElements.get(menuElements.size() - 1).setHeight(CFG.BUTTON_HEIGHT * 3 / 5);
                menuElements.get(menuElements.size() - 1).setCurrent(tRow);
            }
            tRow = (tRow + 1) % 2;
            canDestroy = CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() > 0;
            menuElements.add(new Button_Build(BuildingsManager.getBunker_Name(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() + 1), Images.bBunker, BuildingsManager.getBunker_BuildCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() + 1, BuildingsManager.iBuildInProvinceID), BuildingsManager.getBunker_BuildMovementCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() + 1), 0, tPosY += menuElements.get(menuElements.size() - 1).getHeight(), canDestroy ? tempW - Button_Build_Destroy.getButtonWidth() : tempW, true, CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() == BuildingsManager.getBunker_MaxLevel(), CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.BUNKER), BuildingsManager.getBunker_TechLevel(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() + 1)){

                @Override
                protected void actionElement(int iID) {
                    if (CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() == BuildingsManager.getBunker_MaxLevel()) {
                        CFG.toast.setInView(CFG.langManager.get("Built"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                    } else if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.BUNKER) > 0) {
                        CFG.toast.setInView(CFG.langManager.get("InConstruction"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                    } else {
                        CFG.menuManager.rebuildInGame_BuildBunker(BuildingsManager.iBuildInProvinceID);
                    }
                }

                @Override
                protected void buildElementHover() {
                    ArrayList<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    ArrayList<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    if (CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() == BuildingsManager.getBunker_MaxLevel()) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get(BuildingsManager.getBunker_Name(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker())) + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName().length() > 0 ? CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName() : CFG.langManager.get("Province")));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getCivID(), CFG.PADDING, 0));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.icon_check_true, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" - "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MinimizeNuclearDamage"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.clear();
                    } else if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.BUNKER) > 0) {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("InConstruction"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.BUNKER))));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" [" + CFG.langManager.get("TurnsX", CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).isInConstruction(BuildingsManager.iBuildInProvinceID, ConstructionType.BUNKER)) + "]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.time, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get(BuildingsManager.getBunker_Name(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() + 1)) + ": ", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName().length() > 0 ? CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName() : CFG.langManager.get("Province")));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getCivID(), CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    } else {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("BuildBunkerIn") + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName().length() > 0 ? CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getName() : CFG.langManager.get("Province")));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getCivID(), CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(" - "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MinimizeNuclearDamage"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Cost") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + BuildingsManager.getBunker_BuildCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() + 1, BuildingsManager.iBuildInProvinceID), CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() >= (long)BuildingsManager.getBunker_BuildCost(CFG.game.getProvince(BuildingsManager.iBuildInProvinceID).getLevelOfBunker() + 1, BuildingsManager.iBuildInProvinceID) ? CFG.COLOR_INGAME_GOLD : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));

