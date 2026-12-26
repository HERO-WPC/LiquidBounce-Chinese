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

import net.ccbluex.liquidbounce.features.command.brigadier.CmdLiteralScope
import net.ccbluex.liquidbounce.integration.screen.CustomScreenType
import net.ccbluex.liquidbounce.integration.screen.ScreenManager
import net.ccbluex.liquidbounce.integration.theme.ThemeManager
import net.ccbluex.liquidbounce.utils.client.MessageMetadata
import net.ccbluex.liquidbounce.utils.client.chat
import net.ccbluex.liquidbounce.utils.client.copyable
import net.ccbluex.liquidbounce.utils.client.italic
import net.ccbluex.liquidbounce.utils.client.onClick
import net.ccbluex.liquidbounce.utils.client.onHover
import net.ccbluex.liquidbounce.utils.client.regular
import net.ccbluex.liquidbounce.utils.client.underline
import net.ccbluex.liquidbounce.utils.client.variable
import net.minecraft.network.chat.ClickEvent
import net.minecraft.network.chat.ComponentUtils.DEFAULT_SEPARATOR
import net.minecraft.network.chat.HoverEvent
import java.net.URI

object CommandClientIntegrationSubcommand {
    fun CmdLiteralScope.integration() {
        literal("integration") {
            literal("reset") {
                exec {
                    chat(regular("正在重置客户端浏览器..."))
                    ScreenManager.update()
                    1
                }
            }
            literal("menu") {
                exec {
                    menu()
                }
            }
            // "url" behaves as an alias of "menu"
            literal("url") {
                exec {
                    menu()
                }
            }
        }
    }

    private fun menu(): Int {
        chat(variable("客户端集成"))
        val baseUrl = ThemeManager.getScreenLocation().url

        chat(
            regular("基础 URL：")
                .append(
                    variable(baseUrl)
                        .underline(true)
                        .onClick(ClickEvent.OpenUrl(URI(baseUrl)))
                        .onHover(
                            HoverEvent.ShowText(
                                regular("点击在浏览器中打开集成 URL。")
                            )
                        )
                ),
            metadata = MessageMetadata(
                prefix = false
            )
        )

        chat(metadata = MessageMetadata(prefix = false))
        chat(regular("集成菜单："))
        for (screenType in CustomScreenType.entries) {
            val url = runCatching {
                ThemeManager.getScreenLocation(screenType, true)
            }.getOrNull()?.url ?: continue
            val upperFirstName = screenType.routeName.replaceFirstChar { it.uppercase() }

            chat(
                regular("→ $upperFirstName（")
                    .append(
                        variable("浏览器")
                            .underline(true)
                            .onClick(ClickEvent.OpenUrl(URI(url)))
                            .onHover(
                                HoverEvent.ShowText(
                                    regular("点击在浏览器中打开该 URL。")
                                )
                            )
                    )
                    .append(DEFAULT_SEPARATOR)
                    .append(
                        variable("剪贴板")
                            .copyable(
                                copyContent = url, hover = HoverEvent.ShowText(
                                    regular("点击将 URL 复制到剪贴板。")
                                )
                            )
                            .underline(true)
                    )
                    .append(regular("）")),
                metadata = MessageMetadata(
                    prefix = false
                )
            )
        }

        chat(variable("提示：你也可以从其他设备访问集成界面。").italic(true))
        return 1
    }
}
