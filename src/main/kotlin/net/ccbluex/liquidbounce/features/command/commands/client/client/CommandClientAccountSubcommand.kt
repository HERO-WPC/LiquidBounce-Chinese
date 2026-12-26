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

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import net.ccbluex.liquidbounce.api.core.HttpException
import net.ccbluex.liquidbounce.api.models.auth.ClientAccount.Companion.EMPTY_ACCOUNT
import net.ccbluex.liquidbounce.api.services.auth.OAuthClient.startAuth
import net.ccbluex.liquidbounce.config.ConfigSystem
import net.ccbluex.liquidbounce.event.EventManager
import net.ccbluex.liquidbounce.event.events.UserLoggedInEvent
import net.ccbluex.liquidbounce.event.events.UserLoggedOutEvent
import net.ccbluex.liquidbounce.features.command.brigadier.CmdLiteralScope
import net.ccbluex.liquidbounce.features.cosmetic.ClientAccountManager
import net.ccbluex.liquidbounce.utils.client.browseUrl
import net.ccbluex.liquidbounce.utils.client.chat
import net.ccbluex.liquidbounce.utils.client.markAsError
import net.ccbluex.liquidbounce.utils.client.regular
import net.ccbluex.liquidbounce.utils.client.variable
import net.ccbluex.liquidbounce.utils.text.joinToText
import net.minecraft.network.chat.ComponentUtils

object CommandClientAccountSubcommand {
    fun CmdLiteralScope.account() {
        literal("account") {
            literal("login") {
                execSuspend {
                    login()
                }
            }
            literal("logout") {
                execSuspend {
                    logout()
                }
            }
            literal("info") {
                execSuspend {
                    info()
                }
            }
        }
    }

    private suspend fun info() {
        if (ClientAccountManager.clientAccount == EMPTY_ACCOUNT) {
            chat(regular("你尚未登录。"))
            return
        }

        chat(regular("正在获取用户信息..."))
        try {
            val account = ClientAccountManager.clientAccount
            account.updateInfo()
            account.userInformation?.let { info ->
                chat(regular("昵称："), variable(info.nickname))
                chat(regular("邮箱："), variable(info.email))
                chat(regular("用户 ID："), variable(info.uid))
                chat(
                    regular("角色："),
                    info.roles.joinToText(ComponentUtils.DEFAULT_SEPARATOR) { variable(it.displayName) }
                )
                chat(regular("高级会员："), variable(if (info.premium) "是" else "否"))
            }
        } catch (e: HttpException) {
            chat(markAsError("获取用户信息失败：${e.content}"))
        }
    }

    private suspend fun logout() {
        if (ClientAccountManager.clientAccount == EMPTY_ACCOUNT) {
            chat(regular("你尚未登录。"))
            return
        }

        chat(regular("正在退出登录..."))
        withContext(Dispatchers.IO) {
            ClientAccountManager.clientAccount = EMPTY_ACCOUNT
            ConfigSystem.store(ClientAccountManager)
            EventManager.callEvent(UserLoggedOutEvent)
            chat(regular("已成功退出登录。"))
        }
    }

    private suspend fun login() {
        if (ClientAccountManager.clientAccount != EMPTY_ACCOUNT) {
            chat(regular("你已经登录。"))
            return
        }

        chat(regular("正在开始 OAuth 授权流程..."))
        val account = startAuth(::browseUrl)
        ClientAccountManager.clientAccount = account
        ConfigSystem.store(ClientAccountManager)
        EventManager.callEvent(UserLoggedInEvent)
        chat(regular("已成功授权客户端。"))
    }
}
