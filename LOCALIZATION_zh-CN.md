# LiquidBounce 最新版中文汉化说明

上游基线：`CCBlueX/LiquidBounce` 最新 `main` 分支快照

- 提交：`d7f6f06f3c0729a31233835b42ffbe1c9b1c82c1`（2026-12-26，`mod_version=0.43.1`）
- 平台：Fabric · Minecraft `>26.2 <26.4` · JDK `25`

## 汉化范围

1. **语言文件** `src/main/resources/resources/liquidbounce/lang/zh_cn.json`
   - 与 `en_us.json` 严格 1:1：`871 / 871` 个键，顺序与英文文件一致。
   - `node scripts/verify-i18n.mjs` 输出 `OK zh_cn 0 issue(s)`。
2. **模块与分类名称** `src-theme/src/routes/clickgui/localization.ts`
   - 当前上游的 `240` 个模块名全部覆盖，另含 8 个分类名和 ClickGUI 的 `Settings` 面板（`设置`）。
3. **设置项名称与配置选项** `src-theme/src/routes/clickgui/setting_localization.ts`
   - `settingNames`：`1612` 个设置项名称（含分组/开关组名称）。
   - `choiceNames`：`741` 个选项、模式、枚举值、列表分组名称。
   - 所有设置组件（布尔、数值、slider、下拉框、列表、绑定、颜色、曲线、文件、快捷栏布局等）统一通过 `tSetting()` / `tChoice()` 渲染。
   - `Dropdown`、`MultiChooseSetting` 的选项值、`SwitchBindAction` 的绑定动作、`RegistryListSetting` / `InventoryLayoutSetting` 的列表分组均做显示层映射。
4. **界面静态文案**
   - 搜索框占位符、空状态、HUD 编辑器按钮、设置组件按钮提示、快捷栏布局（`Hotbar` / `Offhand` / `Slot` / `Ignore` / `Limits`）等已汉化。
   - ClickGUI 标签页（`点击界面` / `HUD 编辑器`）与面板分类（含 `Settings` → `设置`）已汉化。

## 约定（避免破坏配置）

- **不修改任何 Kotlin 代码**，不修改后端 `Value.name`、配置键、命令参数、REST 字段或持久化枚举值。
- 前端只在渲染阶段查表替换显示文本，未收录的名称回退英文原名。
- 配置与命令仍使用英文标识符；例如界面显示「范围」，配置文件中仍是 `"Range": ...`。
- 品牌/反作弊/协议类名称（如 `Hypixel`、`Grim`、`Verus`、`Vulcan`）保留英文，不强行翻译。

## 上游更新后如何维护

同步上游后重新检查：

```bash
# 语言文件覆盖率（zh_cn 必须是 OK）
node scripts/verify-i18n.mjs

# 前端构建与类型检查
cd src-theme
npm ci
npm run build
npx svelte-check --tsconfig ./tsconfig.json
```

若上游新增了模块、设置项或选项名：

1. 在该模块对应的 Kotlin 声明中找到字面量名称（如 `boolean("NewOption", ...)`）。
2. 把 `英文名: "中文"` 补进 `localization.ts` 或 `setting_localization.ts`。
3. 模块名补进 `moduleNames`，设置项名补进 `settingNames`，选项/模式名补进 `choiceNames`。

## 构建

```bash
export JAVA_HOME=/path/to/jdk-25
./gradlew build          # 或 ./gradlew jar --rerun-tasks 仅重新打包
```

产物位于 `build/libs/`。本机已用 JDK 25 实测构建成功：

- `./gradlew jar`（Gradle 9.8.0，Gradle 堆 4GB + Kotlin daemon 堆 3GB）→ `BUILD SUCCESSFUL in 3m 29s`
- 产物：`build/libs/liquidbounce-0.43.1.jar`（约 30MB）
- 已确认 jar 内包含更新后的 `resources/liquidbounce/themes/liquidbounce/assets/index-CnnzW6ok.js` 与 `resources/liquidbounce/lang/zh_cn.json`
- 前端 `npm run build` 已验证通过；`svelte-check` 仅有上游 `Connecting.svelte` 中既有的 3 个类型错误（本次未改动该文件）。
