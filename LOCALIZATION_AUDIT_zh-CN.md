# LiquidBounce 0.43.1 界面英文扫描结果

扫描对象：`/home/herowpc/liquidbounce_latest`，上游基线 `d7f6f06`，本地汉化提交 `29cd1c8`（`v0.43.1`）。

> **实施状态（2026-12-26 后续）：** 本文件保留为改动前的扫描记录。低风险显示层项目——前端静态/脚本文案、HUD 模块名与组件目录/设置映射、ClickGUI 残留文案、Kotlin 硬编码的聊天/命令反馈/通知/账户错误等——已完成汉化；`ClientLanguage` 默认值已改为简体中文。最新进度与仍保留的英文项见 [LOCALIZATION_zh-CN.md](./LOCALIZATION_zh-CN.md)。

结论：**LiquidBounce 自己负责渲染的英文界面，绝大部分可以汉化；但“屏幕上所有英文”做不到 100%**。剩余英文主要分两类：一是上一轮汉化没有覆盖的前端/后端文案（可修），二是标识符、品牌名、Minecraft 原版文本、服务器/网页/第三方数据（不应或无法由本仓库翻译）。

## 1. 已经确认完成的部分

- `zh_cn.json` 与 `en_us.json` 严格 1:1：**871 / 871 键**，`node scripts/verify-i18n.mjs` 输出 `OK zh_cn 0 issue(s)`。
  - 其中 868 个值已中文化；另有 3 个值保留原文：`liquidbounce.command.serverinfo.serverId`（`ID: %s`）、`liquidbounce.command.serverinfo.tps`（`TPS: %s`）、`liquidbounce.generic.guilded`（`Guilded`）。它们属于技术指标/品牌名。
- 模块名映射 `moduleNames`：**240 / 240** 覆盖；分类 9 个。
- 设置项名称 `settingNames`：**1612** 条；选项名 `choiceNames`：**741** 条。
  - 只有 `MLG`、`Shift`、`Tung`、`WTap` 4 个选项值仍与英文同名（其中 `Shift` 还是键盘键名）。
- ClickGUI 的静态文案和设置组件（布尔/数值/下拉/颜色/曲线/列表/绑定/快捷栏布局等）已统一走显示层映射。

## 2. 仍会显示英文、可以汉化的地方

### 2.1 前端静态文案（主菜单、账户、代理、多人/单人、浏览器等）

扫描 `src-theme/src/routes/**` 的 Svelte 模板：**29 个文件，91 条去重后的硬编码英文显示文案**（`title`、`placeholder`、`label`、文本节点等；另有若干纯小写 `alt` 无障碍文案未单独计数）。

典型文件：

- `menu/title/Title.svelte`：`Singleplayer`、`Multiplayer`、`Options`、`Proxy Manager`、`Click GUI`、`Exit`、`Basic Mode`、`Toggle Shader` 等
- `menu/basicmenu/BasicMenu.svelte`：`Full Mode`、`Click GUI`、`Alt Manager`、`Proxy Manager`
- `menu/altmanager/**`：`Add Account`、`Account Type`、`Premium Only`、`Favorites Only`、`Restore`、`Web View`、`Device Code`、`Credentials`、`Cookie`、`Session`、`Cracked`、`Use online UUID` 等
- `menu/proxymanager/**`：`Add Proxy`、`Proxy Type`、`Requires Authentication`、`Forward Microsoft Authentication`、`Proxy Resource Packs`、`Proxy DNS`、`Country`、`Type` 等
- `menu/multiplayer/**`：`Online only`、`Auto Config`、`Direct Connection`、`Join Server`、`Server Resource Packs`、`Add Server`、`Edit Server` 等
- `menu/singleplayer/Singleplayer.svelte`：`Game Mode`、`Difficulty`、`Open`、`Minecraft {world.version}` 等
- `menu/connecting/Connecting.svelte`：`Direct to `、`Through proxy `、` to `
- `menu/disconnected/Disconnected.svelte`：`Auto reconnect`、`Reconnect`、`Reconnecting...`、`Reconnecting in ...s`
- `browser/Browser.svelte`：`Enter URL`、`Go`、`Force Reload`
- `hud/elements/KeyBinds.svelte`：`Binds`、`No key bindings`
- `common/header/AnimatedLogo.svelte`：`Thank you for` / `Years` / `of LiquidBounce!`
- 各类 `title` 提示、`ToolTip`：如 `Join Realms server`、`Random username`、`Change account`

这些只是显示文本，**可以直接改成中文**。注意其中部分是数组值，后端会用于过滤或提交，不能直接改数组元素：

- 单人游戏筛选值：`Survival`、`Creative`、`Adventure`、`Spectator`；`Peaceful`、`Easy`、`Normal`、`Hard`
- 账户类型：`Mojang`、`Cracked`、`Microsoft`、`TheAltening`、`Session`
- 服务器资源包策略：`Prompt`、`Enabled`、`Disabled`
- 代理类型：`HTTP`、`SOCKS5`
- 国家名：`country-code-lookup` 返回的英文国名（可用 `Intl.DisplayNames('zh-CN')` 或内置映射）

### 2.2 脚本动态生成的提示

除模板文本外，以下文件还会在运行时拼接英文 UI 字符串：

- `menu/title/Title.svelte`：`LiquidBounce ... has been released!`、`Download it from liquidbounce.net!`
- `menu/connecting/Connecting.svelte`、`menu/disconnected/Disconnected.svelte` 的连接/重连提示
- `menu/common/header/Header.svelte`：`Successfully added account ...`、`Successfully logged in to account ...`
- `menu/altmanager/AltManager.svelte`：`Logging in...`
- `menu/proxymanager/ProxyManager.svelte`：`Connected to proxy`、`Proxy is working`、`Disconnected from proxy`、`Checking proxy from clipboard...`、`The proxy is not working: ...`、`Unknown`
- `menu/altmanager/addaccount/microsoft/CookieTab.svelte`：`Could not load the file`、`Signing in...`
- `menu/common/Dropzone.svelte`：默认 `Loading...`
- `menu/singleplayer/Singleplayer.svelte`：日期格式 `yyyy/mm/dd h:MM:ss TT` 会输出英文 `AM/PM`
- `menu/multiplayer/Multiplayer.svelte`：`{n}/{max} Players` 中的 `Players` 后缀

### 2.3 HUD 与 HUD 编辑器

这是上一轮汉化遗漏最多的地方：

1. **HUD 上的模块名仍是英文**：
   - `hud/elements/ArrayList.svelte` 直接渲染 `module.name`；
   - `hud/elements/KeyBinds.svelte` 直接渲染 `module.name`；
   - `hud/elements/tabgui/TabGui.svelte` / `Category.svelte` / `Module.svelte` 直接渲染分类名和模块名。
   - 现有 `moduleNames` 已经覆盖 240 个模块，**可复用 `tModule()` / `tCategory()`**。
2. **ArrayList 的模块 tag 仍是英文**：`tag` 来自 `tagBy(...)` 的值（如模式名、数值），未经过 `tChoice()`。
3. **HUD 编辑器组件目录** `clickgui/tabs/hud_editor/drawer/DrawerHudComponent.svelte` 直接显示：
   - 20 个主题组件的 `name` 和 `description`；
   - 原生 `Minimap` 组件的名称和描述。
   - 合计 **21 个组件名称、21 条描述** 仍为英文。
4. **HUD 组件设置里还有未映射的名称/选项**：
   - 设置名/分组名：`Decorations`、`Font`、`IconPosition`、`ItemAlignment`、`ReplaceRegex`、`ReplaceWith`、`Severities`、`ShowEmpty`、`ShowTags`、`URL`；Minimap 的 `Compass`、`Clock`（共 12 项）；
   - 选项值：`DISABLED`、`ENABLED`、`ERROR`、`INFO`、`SUCCESS`、`Score`、`URL`（共 7 项）。
5. **HUD 组件目录的搜索只按英文 `component.name` 匹配**。改为中文显示后必须同时支持中文搜索，否则中文搜不到组件。
6. **ArrayList 的宽度/排序基于英文 `module.name`**。改成中文显示后，宽度计算和排序也要改用显示名，否则长度和顺序会错。
7. **模块别名**（如 `AutoCrystal`、`WTap`、`AntiKnockBack`）在搜索框、模块描述提示里仍按英文显示；它们是搜索用别名，可保留，也可增加中文显示名，但不应改搜索标识。

### 2.4 ClickGUI 里剩余的少量英文

- `clickgui/Search.svelte` 的 CSS 伪元素仍有 `content: "Right-click to locate"`（搜索框悬停提示）。
- `ClientLanguage` 选项值只映射了 `Auto`；以下 12 个仍是英文：
  `English (US)`、`English (Pirate)`、`German`、`Japanese`、`Chinese (Simplified)`、`Chinese (Traditional)`、`Russian`、`Ukrainian`、`Portuguese (Brazil)`、`Turkish`、`Dutch (Netherlands)`、`Dutch (Belgium)`。
- 前面的 4 个同名选项（`MLG`、`Shift`、`Tung`、`WTap`）和若干键盘键名（`Shift`/`Control`/`Alt`/`Super`）属于专名/键名，建议保留。

### 2.5 Kotlin 运行期文案（聊天栏、通知、错误页等）

这些不是语言文件里的内容，而是直接写在 Kotlin 里的英文：

- **客户端聊天栏**：扫描到 **75 处** 直接以英文字符串调用 `chat(...)` 的位置（含片段、调试信息、少量误报，需逐条处理）。例如：
  - `CommandClientAccountSubcommand.kt`：`You are not logged in.`、`Getting user information...`、`Nickname: `、`Email: `、`User ID: `、`Premium: `、`Logging out...` 等
  - `CommandClientDestructSubcommand.kt`：`For full destruct: ...`、`Wiping client...` 等
  - `CommandClientLanguageSubcommand.kt`：`Available languages:`、`Language not found.`、`Setting language to ...` 等
  - `ModuleAutoChatGame.kt`、`ModuleSpammer.kt`、`ModuleDebugRecorder.kt`、`ModuleAutoShop.kt`、`ModuleNameCollector.kt` 等模块的提示
  - `CommandExecutor.kt`：`Usage: `
- **客户端通知**：扫描到 **45 处** `notification(...)` 调用带硬编码英文消息（含片段/少量误报）。例：
  - `AutoConfig.kt`、`ModuleAutoConfig.kt`、`ModuleFakeLag.kt`、`ModuleBlink.kt`、`AutoQueueGommeDuels.kt`、`IsSelfBedMode.kt`、`GlobalSettingsRichPresence.kt` 等。
- **账户/代理操作错误**：
  - `features/account/AccountManager.kt`：21 条硬编码错误（`Username is empty!`、`Account already exists!`、`Email and password are required!`、`Cookie file not found!` 等）
  - `AccountFunctions.kt`：4 条（3 条消息 + 1 条错误）
  - `ProxyFunctions.kt`：1 条
  - 这些错误会通过 AltManager / ProxyManager 的通知直接显示。
- **其他 Kotlin 直接 UI 文本**（举例）：
  - `deeplearn/listener/OverlayTrainingListener.kt`：`Training Epoch `、`Batch `
  - `utils/client/error/QuickFixes.kt`：错误页的 QuickFix 标题和步骤（`Some class not found`、`Disable System-wide proxy` 等）
  - `utils/client/error/StackTraceText.kt`：`Caused by:`、`Suppressed:`、`Native Method`、`Unknown Source`
  - `features/module/modules/combat/aimbot/DroneControlScreen.kt`：窗口标题 `BowAimbot Control Panel`
  - `ModuleInventoryTracker.kt`：`Last Seen: `
  - `ClientChat.kt`：`Open`（文件路径的悬停提示）
  - `CommandExecutor.kt`：`Usage: `、`Class name missing`、`No message`
  - `ModuleDebugRecorder.kt`：`Browse...`
  - `GlobalSettingsRichPresence.kt`：Discord RPC 按钮 `Website`

这些内容也都可以汉化。推荐做法有两种：

1. 纯显示文案：直接改成中文（最简单）；
2. 需要保留双语能力：在 `en_us.json` / `zh_cn.json` 成对增加键，Kotlin 中改用 `translation(...)`。**不要只往 `zh_cn.json` 加键**，否则破坏当前 1:1 约定和校验脚本。

## 3. 只能做显示层映射、不能直接改原值的

以下字符串同时是逻辑值或持久化数据，**直接替换会破坏配置、命令、过滤或网络协议**：

- 模块 ID、设置项名、枚举 tag、选择值、命令名、命令参数、按键 key code、配置键；
- HUD 组件 `name`（`Hud.svelte` 用 `c.name === "Scoreboard"` 等来选组件，且 JSON 里的 `name` 是身份标识）；
- HUD 组件设置名/选项值（`ShowTags`、`ItemAlignment`、`Score`、`INFO` 等）；
- 单人游戏的 `gameModes` / `difficulties` 数组；
- 账户类型值、资源包策略值、代理类型值、国家名过滤值；
- `ClientLanguage` 枚举 tag；
- 模块别名与搜索匹配数据。

这些都必须像现有 `tSetting()` / `tChoice()` / `tModule()` 一样：**值保持英文，只在渲染时映射**。

## 4. 不能或不应汉化（这部分导致“全部英文”无法 100%）

1. **标识符和数据值**：见上一节。界面可以显示中文，但配置文件/命令/协议里必须保留英文。
2. **Minecraft 原版文本**：F3、物品/方块名、药水效果、原版 GUI 等由 Minecraft 语言文件控制；简体中文由 Minecraft 官方提供，不归本仓库翻译。
3. **服务器和玩家数据**：服务器 MOTD、服务器名、玩家名、聊天内容、计分板、资源包名、服务器版本号等。
4. **外部内容**：浏览器里打开的网页、Marketplace 的商品描述、第三方 addon 的名称/描述/设置、非内置主题自定义的文字。
5. **系统/第三方界面**：文件选择对话框、剪贴板、浏览器弹窗、Discord 客户端等内容；语言由 OS/第三方软件决定。
6. **异常信息和日志**：Java/第三方库抛出的异常消息、堆栈路径、日志、调试输出；无法保证翻译质量，也不应在运行逻辑中翻译。
7. **品牌/专名/技术缩写**：`LiquidBounce`、`Minecraft`、`Microsoft`、`Mojang`、`TheAltening`、`Discord`、`GitHub`、`YouTube`、`Realms`、`ViaFabricPlus`、`Hypixel`、`Grim`、`Verus`；以及 `UUID`、`URL`、`HTTP`、`SOCKS5`、`DNS`、`MS`、`TPS`、`ID`、`X/Y/Z`、`1.8`/`1_12_2` 等。可酌情加中文说明，但不应替换标识符。
8. **用户自定义内容**：HUD Text 组件里用户自己输入的文字、配置名、服务器名、聊天消息等；可以改默认值，但不能改用户内容。

## 5. 语言文件/默认语言的一个关键问题

`ClientLanguage.kt` 中默认值是 `ClientLanguage.AUTO`，而 `AUTO` 会跟随 **Minecraft 的语言**：

- 如果 Minecraft 是简体中文，语言文件里的 871 个键显示中文；
- 如果 Minecraft 是英文，客户端语言仍会回退到英文，**即使 `zh_cn.json` 已经 100% 完成**；
- 目前只有 `localization.ts` / `setting_localization.ts` 的 ClickGUI 映射是无条件中文的，因此会出现“ClickGUI 中文、主菜单/聊天提示英文”的割裂。

如果这个分支要默认全中文，需要把 `ClientLanguage` 的默认值改为 `ZH_CN`（或在 fork 内固定为简体中文），并保留手动切换能力。这属于行为改动，但技术上可做。

另外，语言选项本身在 ClickGUI 里显示的是枚举 tag（英文），需要补进 `choiceNames` 映射。

## 6. 建议实施顺序

1. **前端静态文案**：主菜单、单人/多人、AltManager、ProxyManager、BasicMenu、Browser、账户头部/通知、HUD `Binds` 等，共 91 条模板文案 + 脚本动态提示。
2. **HUD**：
   - ArrayList / KeyBinds / TabGui 的模块名与分类名复用 `tModule()` / `tCategory()`；
   - ArrayList tag 复用 `tChoice()`；
   - HUD 组件目录名称/描述、组件设置名/选项补映射；
   - 同步处理中文搜索、显示宽度和排序。
3. **ClickGUI 收尾**：`Right-click to locate`、12 个语言名称、4 个同名选项、HUD 组件设置遗漏项。
4. **Kotlin 文案**：聊天/通知/账户与代理错误/错误页 QuickFix/训练进度等；新增键时同步 `en_us.json` 和 `zh_cn.json`。
5. **语言默认值**：决定是否默认 `ZH_CN`。
6. **验证**：
   - `node scripts/verify-i18n.mjs` → `zh_cn` 必须 `OK`
   - `cd src-theme && npm run build`、`npx svelte-check --tsconfig ./tsconfig.json`
   - 重打 jar，进游戏逐屏核对 ClickGUI、HUD 编辑器、主菜单、AltManager、ProxyManager、多人/单人、浏览器、聊天栏和通知。

## 7. 结论一句话

**能做：LiquidBounce 自己渲染的所有英文显示文案（静态文本、HUD 名称/设置、聊天/通知/错误提示）都可以汉化；不能做的是 Minecraft 原版文本、服务器/网页/第三方内容、用户数据，以及必须保留的标识符/品牌名。**
