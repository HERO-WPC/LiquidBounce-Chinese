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
package net.ccbluex.liquidbounce.utils.client.error

import net.ccbluex.liquidbounce.features.addon.AddonApi
import java.util.concurrent.CopyOnWriteArrayList

/**
 * [ErrorHandler.fatal] shows the first registered quick fix whose [QuickFix.testError] matches, unless the
 * caller passes one.
 */
@AddonApi
object QuickFixes {

    // Errors reach the handler from any thread
    private val registry = CopyOnWriteArrayList<QuickFix>()

    val CLASS_NOT_FOUND = register(QuickFix(
        description = "缺少某个类",
        testError = { it is ClassNotFoundException },
        whatYouNeed = Instructions(false) { _ ->
            arrayOf(
                "请确保已安装 Minecraft 所需的所有库"
            )
        },
        whatToDo = Instructions(false) {
            val message = it.message
            if (message == null) {
                null
            } else {
                when {
                    message.contains("viaversion") -> arrayOf("请尝试安装 ViaFabric")
                    message.contains("modmenu") -> arrayOf("请尝试安装 ModMenu")
                    else -> null
                }
            }
        }
    ))

    val BROWSER_IS_NOT_RESPONDING = QuickFix(
        description = "浏览器无响应",
        whatToDo = Instructions(true) {
            arrayOf(
                "禁用系统级代理",
                "禁用 Web 安全/杀毒软件",
                "禁用智能应用控制",
                "重启 LiquidBounce 后重试。"
            )
        }
    )

    val BROWSER_FAILED_TO_LOAD_UI = QuickFix(
        description = "浏览器加载界面失败。",
        whatToDo = Instructions(true) {
            arrayOf(
                "禁用系统级代理",
                "禁用 Web 安全/杀毒软件",
                "重启 LiquidBounce 后重试。"
            )
        }
    )

    val entries: List<QuickFix> get() = registry

    fun register(quickFix: QuickFix): QuickFix {
        registry += quickFix
        return quickFix
    }

    fun unregister(quickFix: QuickFix): Boolean = registry.remove(quickFix)

}
