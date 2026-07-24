/**
 * ============================================================
 * [核弹系统新增] CFG — 游戏配置新增核弹系统常量
 * ============================================================
 * 新增:
 *   NUCLEARAGE = 1600 — 核时代起始年份
 *   "Nuclear Age" 标题栏渲染 (坐标+金色字体)
 *   语言字符串: "Nuclear Age", "NuclearWeapon", "NuclearReactor" 等
 * 此文件仅展示核弹系统新增的代码段。
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

// ===== [核弹系统新增] NUCLEARAGE常量 (原文件 L121) =====
    public static int NUCLEARAGE = 1600;


// ===== [核弹系统新增] Nuclear Age标题栏渲染 (原文件 L1089-1090) =====
        ImageManager.getImage(Images.top_nuclear_weapons).draw(oSB, PADDING + iTranslateX, -9, (int)((float)TEXT_HEIGHT * 0.7f), (int)((float)TEXT_HEIGHT * 0.7f));
        CFG.drawText(oSB, "Nuclear Age", PADDING + iTranslateX + (int)((float)TEXT_HEIGHT * 0.7f) + PADDING - 1, -35 + PADDING + ((int)((float)TEXT_HEIGHT * 0.7f) * 3 + PADDING * 2), Color.GOLD);
        CFG.drawText(oSB, langManager.get("Version") + ": 1.0", PADDING + iTranslateX, -35 + PADDING + ((int)((float)TEXT_HEIGHT * 0.7f) * 4 + PADDING * 3), new Color(1.0f, 1.0f, 1.0f, 0.25f));

