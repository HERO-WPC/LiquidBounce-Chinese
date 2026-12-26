// 通知的显示层汉化：后端通知的 title/message 同时可能承载模块标识符，
// 因此只在渲染时映射，不修改事件与模块本身的名称。
import {tModule} from "../../../clickgui/localization";
import {tChoice} from "../../../clickgui/setting_localization";

const notificationTitles: Record<string, string> = {
    "Auto Config": "自动配置",
    "AutoPlay": "自动排队",
    "ChatCopy": "聊天复制",
    "Compatibility error": "兼容性错误",
    "Discord RPC": "Discord 状态",
    "FakePlayer": "假玩家",
    "FriendClicker": "好友点击",
    "Marketplace": "市场",
    "Protocol Error": "协议错误",
    "Staff Detected": "检测到管理员",
};

export function tNotificationTitle(title: string): string {
    if (notificationTitles[title] !== undefined) {
        return notificationTitles[title];
    }

    if (title.startsWith("SelfBed-")) {
        return "自己的床-" + tChoice(title.slice("SelfBed-".length));
    }

    return tModule(title);
}

export function tNotificationMessage(message: string, severity: string): string {
    if (severity === "ENABLED" || severity === "DISABLED") {
        return tModule(message);
    }

    return message;
}
