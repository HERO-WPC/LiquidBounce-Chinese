# LiquidBounce 最新版中文汉化说明

上游基线：`CCBlueX/LiquidBounce` 最新 `main` 分支快照

- 提交：`d7f6f06f3c0729a31233835b42ffbe1c9b1c82c1`（2026-12-26，`mod_version=0.43.1`）
- 平台：Fabric · Minecraft `>26.2 <26.4` · JDK `25`

## 汉化范围

1. **语言文件** `src/main/resources/resources/liquidbounce/lang/zh_cn.json`
   - 与 `en_us.json` 严格 1:1：`871 / 871` 个键，顺序与英文文件一致。
   - `node scripts/verify-i18n.mjs` 输出 `OK zh_cn 0 issue(s)`。
   - 默认客户端语言已改为简体中文（`ClientLanguage.ZH_CN`）；`AUTO` / 英文等选项仍保留。
   - 已有配置文件中若已经保存了 `ClientLanguage: "Auto"`，会继续按 `Auto` 处理；要确保全中文，请在设置中切换为简体中文或删除旧的客户端配置后重新启动。
2. **模块与分类名称** `src-theme/src/routes/clickgui/localization.ts`
   - 当前上游的 `240` 个模块名全部覆盖，另含 8 个分类名和 ClickGUI 的 `Settings` 面板（`设置`）。
3. **设置项名称与配置选项** `src-theme/src/routes/clickgui/setting_localization.ts`
   - `settingNames`：`1624` 个设置项名称（含分组/开关组名称）。
   - `choiceNames`：`766` 个选项、模式、枚举值、列表分组名称。
   - 所有设置组件（布尔、数值、slider、下拉框、列表、绑定、颜色、曲线、文件、快捷栏布局等）统一通过 `tSetting()` / `tChoice()` 渲染。
   - `Dropdown`、`MultiChooseSetting` 的选项值、`SwitchBindAction` 的绑定动作、`RegistryListSetting` / `InventoryLayoutSetting` 的列表分组均做显示层映射。
   - 补齐 HUD 组件设置：`Decorations`、`Font`、`IconPosition`、`ItemAlignment`、`ReplaceRegex`、`ReplaceWith`、`Severities`、`ShowEmpty`、`ShowTags`、`URL`、`Compass`、`Clock`，以及对应选项值。
4. **界面静态文案**
   - 搜索框占位符、空状态、HUD 编辑器按钮、设置组件按钮提示、快捷栏布局（`Hotbar` / `Offhand` / `Slot` / `Ignore` / `Limits`）等已汉化。
   - ClickGUI 标签页（`点击界面` / `HUD 编辑器`）与面板分类（含 `Settings` → `设置`）已汉化。
   - 主菜单、单人游戏、多人游戏、账户管理、代理管理、基础模式、浏览器工具栏、账户头部/通知等 Svelte 硬编码文案已汉化。
   - 连接信息、重连倒计时、账户/代理/更新通知、搜索占位符、ToolTip 等脚本拼接文案已汉化；日期显示改为 `yyyy年mm月dd日 HH:MM:ss`。
   - 单人游戏模式/难度、账户类型、服务器资源包策略等仍以英文数据值参与过滤和提交，只在显示层通过 `tChoice()` 映射为中文。
5. **HUD 显示层**
   - ArrayList、KeyBinds、TabGUI 的模块名和分类名改用 `tModule()` / `tCategory()` 显示。
   - ArrayList 的模块 tag 改用 `tChoice()` 显示；宽度计算与排序改用中文显示名，避免中文字符宽度计算错误。
   - HUD 编辑器组件目录的 `21` 个组件名称和 `21` 条描述已汉化；中文搜索和按中文名称排序已支持。
   - HUD 通知标题/消息中的模块名、`AutoPlay`/`ChatCopy`/`Marketplace` 等内置标题已做显示层映射。
   - 默认 HUD Text 组件的初始文本由 `Text` 改为 `文本`。
6. **ClickGUI 收尾**
   - 搜索框悬停提示已改为 `右键定位`。
   - 13 个客户端语言选项全部有中文映射（`Auto` → `自动` 等）。
7. **Kotlin 硬编码界面文本**
   - 命令反馈、模块聊天/通知、账户与代理错误、AutoConfig 元数据、错误页 QuickFix/堆栈标签、训练进度、BowAimbot 控制面板标题、`Last Seen`、命令用法提示等已直接汉化。
   - 部分默认显示文本也已改为中文：`NameProtect` 的 `You`、`Notifier` 的加入/离开/游戏模式/物品等消息模板、`BookBot` 的默认书名；只影响新建或重置后的配置。
   - 仍保留英文：REST/API 的技术错误、第三方异常细节、品牌/协议/坐标等标识符、模块别名、用户可配置的默认内容（如 AutoChatGame 的 AI 提示词、部分发给服务器的消息模板等）、Minecraft 原版/系统/网页/服务器内容。

## 约定（避免破坏配置）

- **不修改后端 `Value.name`、配置键、命令参数、REST 字段或持久化枚举值。** 前端只在渲染阶段查表替换显示文本，未收录的名称回退英文原名。
- Kotlin 中仅直接替换了界面文案；语言枚举的 `tag`、模块/设置 ID、命令字面量等逻辑值保持不变。
- 配置与命令仍使用英文标识符；例如界面显示「范围」，配置文件中仍是 `"Range": ...`。
- 品牌/反作弊/协议类名称（如 `Hypixel`、`Grim`、`Verus`、`Vulcan`）保留英文，不强行翻译。
- 直接写死为中文的 Kotlin 文案不会随客户端语言切换而变回英文；这是为了让「默认中文」在菜单、命令反馈和通知里一致生效。
- 如果后续要把这部分也做成完整双语，应把 Kotlin 中的中文字符串迁回 `en_us.json` / `zh_cn.json` 成对键，而不是只改一个语言文件。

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

- `./gradlew jar --rerun-tasks`（Gradle 9.8.0，Gradle 堆 4GB + Kotlin daemon 堆 3GB）→ `BUILD SUCCESSFUL in 3m 17s`
- `./gradlew test` → `BUILD SUCCESSFUL in 3m 22s`；`755` 个测试 / `0` 失败 / `0` 错误 / `4` 跳过（109 个测试类）
- 产物：`build/libs/liquidbounce-0.43.1.jar`（约 30MB）
- 已确认 jar 内包含更新后的 `resources/liquidbounce/themes/liquidbounce/assets/index-0-ZLfPNk.js`、`index-0fM0exhm.css`、`components/text.json` 与 `resources/liquidbounce/lang/zh_cn.json`
- 前端 `npm run build` 已验证通过；`svelte-check` 仅有上游 `Connecting.svelte` 中既有的 3 个类型错误（本次未改动该文件）。
