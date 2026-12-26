// HUD 组件目录的显示层汉化：组件 name / description 同时是主题数据的一部分，
// 这里只按渲染需要查表，不修改后端和主题 JSON 中的原始值。
import {convertToSpacedString} from "../../../../theme/theme_config";

const SPACED_NAME_REGEX = /[A-Z]?[a-z]+|[A-Z]+[0-9]+|[0-9]+|[A-Z]+(?![a-z])/g;

export const componentNames: Record<string, string> = {
    "ArmorItems": "盔甲物品",
    "ArrayList": "模块列表",
    "BlockCounter": "方块计数",
    "ClosedCaptions": "字幕",
    "CraftingInventory": "合成栏",
    "Effects": "状态效果",
    "EnderChestInventory": "末影箱",
    "Hotbar": "快捷栏",
    "Image": "图片",
    "Inventory": "背包",
    "InventoryStatistics": "背包统计",
    "KeyBinds": "按键绑定",
    "Keystrokes": "按键显示",
    "Minimap": "小地图",
    "Notifications": "通知",
    "Scoreboard": "计分板",
    "TabGui": "Tab 菜单",
    "Taco": "塔可",
    "TargetHud": "目标信息",
    "Text": "文本",
    "Watermark": "水印",
};

export const componentDescriptions: Record<string, string> = {
    "Displays your equipped armor.": "显示你装备的盔甲。",
    "Shows currently enabled modules.": "显示当前启用的模块。",
    "Shows the number of blocks available for bridging.": "显示可用于搭桥的方块数量。",
    "Displays Minecraft's closed captions (Settings -> Accessibility Settings -> Closed Captions).":
        "显示 Minecraft 的关闭字幕（设置 -> 无障碍设置 -> 关闭字幕）。",
    "Displays the contents of your crafting grid.": "显示合成格中的物品。",
    "Shows your active status effects.": "显示当前生效的状态效果。",
    "Displays your Ender Chest contents.": "显示末影箱内的物品。",
    "Replaces the vanilla hotbar and status display.": "替换原版快捷栏与状态显示。",
    "Displays a custom image from a URL or local file.": "显示来自网址或本地文件的自定义图片。",
    "Displays your main inventory contents.": "显示主背包中的物品。",
    "Tracks configured items in your inventory.": "统计背包中指定的物品。",
    "Shows active module key bindings.": "显示已启用模块的按键绑定。",
    "Visualizes your movement key inputs.": "显示你的移动按键输入。",
    "Shows nearby terrain and entities.": "显示附近的地形和实体。",
    "Displays client notifications.": "显示客户端通知。",
    "Displays the current server scoreboard.": "显示当前服务器的计分板。",
    "Provides keyboard navigation for modules.": "提供模块的键盘导航。",
    "Displays a friendly taco.": "显示一只友好的塔可。",
    "Shows combat information about your current target.": "显示当前目标的战斗信息。",
    "Displays customizable text.": "显示可自定义的文本。",
    "Displays LiquidBounce branding and client information.": "显示 LiquidBounce 品牌标识与客户端信息。",
};

export function tHudComponentName(name: string, spaceSeparated = false): string {
    const translated = componentNames[name];
    if (translated !== undefined) {
        return translated;
    }

    if (spaceSeparated) {
        return convertToSpacedString(name) ?? name.match(SPACED_NAME_REGEX)?.join(" ") ?? name;
    }

    return name;
}

export function tHudComponentDescription(description: string): string {
    return componentDescriptions[description] ?? description;
}
