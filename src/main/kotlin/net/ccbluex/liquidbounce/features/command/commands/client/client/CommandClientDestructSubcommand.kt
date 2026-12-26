/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
package net.ccbluex.liquidbounce.features.command.commands.client.client

import net.ccbluex.liquidbounce.features.command.arguments.BooleanArgumentType
import net.ccbluex.liquidbounce.features.command.brigadier.CmdLiteralScope
import net.ccbluex.liquidbounce.features.command.brigadier.get
import net.ccbluex.liquidbounce.features.misc.SelfDestruct.destructClient
import net.ccbluex.liquidbounce.features.misc.SelfDestruct.wipeClient
import net.ccbluex.liquidbounce.utils.client.chat
import net.ccbluex.liquidbounce.utils.client.markAsError
import net.ccbluex.liquidbounce.utils.client.regular

object CommandClientDestructSubcommand {
    fun CmdLiteralScope.destruct() {
        literal("destruct") {
            optional("confirm", BooleanArgumentType("confirm"), default = false) { confirm ->
                optional("wipe", BooleanArgumentType("wipe"), default = null) { wipe ->
                    exec { ctx ->
                        destruct(ctx.get(confirm), ctx.get(wipe) == true)
                    }
                }
            }
        }
    }

    private fun destruct(confirm: Boolean, wipe: Boolean): Int {
        if (!confirm) {
            chat(
                regular("确定要销毁客户端吗？" +
                    "如果是，请再次执行命令并在末尾加上 'yes'。")
            )
            chat(markAsError("如果你还想清空客户端，请在末尾再加一个 'yes'。"))
            chat(regular("完整销毁：.client destruct yes yes"))
            chat(regular("临时销毁：.client destruct yes"))
            return 1
        }

        chat(regular("正在从你的客户端中销毁 LiquidBounce..."))
        if (!wipe) {
            chat(
                regular("警告：你尚未清空客户端（缺少 wipe 参数），因此 " +
                    "部分文件可能仍然存在！")
            )
        }

        destructClient()
        chat(
            regular("LiquidBounce 已从你的客户端中销毁。" +
                "你可以使用 F3+D 清空聊天栏。若启用了 wipe，聊天栏会自动清空。")
        )

        if (wipe) {
            chat(regular("正在清空客户端..."))
            // Runs on a separate thread to prevent blocking the main thread and
            // repeating the process when required
            wipeClient()
        }
        return 1
    }
}
