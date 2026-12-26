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

import net.ccbluex.fastutil.mapToArray
import net.ccbluex.liquidbounce.config.ConfigSystem
import net.ccbluex.liquidbounce.features.command.arguments.ClientStringArgumentType
import net.ccbluex.liquidbounce.features.command.brigadier.CmdLiteralScope
import net.ccbluex.liquidbounce.features.command.brigadier.get
import net.ccbluex.liquidbounce.features.command.brigadier.suggestions
import net.ccbluex.liquidbounce.features.global.GlobalManager
import net.ccbluex.liquidbounce.lang.LanguageManager
import net.ccbluex.liquidbounce.utils.client.chat
import net.ccbluex.liquidbounce.utils.client.regular

object CommandClientLanguageSubcommand {
    fun CmdLiteralScope.language() {
        literal("language") {
            literal("list") {
                exec {
                    chat(regular("可用语言："))
                    chat(texts = LanguageManager.languageCodes.mapToArray { regular("→ $it") })
                    1
                }
            }
            literal("set") {
                argument(
                    "language",
                    ClientStringArgumentType.word(),
                    suggestions(LanguageManager.languageCodes),
                ) { language ->
                    exec { ctx ->
                        val code = ctx.get(language)
                        val choice = LanguageManager.languageChoiceFromCode(code)
                        if (choice == null) {
                            chat(regular("未找到该语言。"))
                            return@exec 1
                        }

                        chat(regular("正在将语言切换为 ${choice.displayName}..."))
                        LanguageManager.clientLanguage = choice

                        ConfigSystem.store(GlobalManager)
                        1
                    }
                }
            }
            literal("unset") {
                exec {
                    chat(regular("正在取消语言覆盖..."))
                    LanguageManager.clientLanguage = LanguageManager.ClientLanguage.AUTO
                    ConfigSystem.store(GlobalManager)
                    1
                }
            }
        }
    }
}
