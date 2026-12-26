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

package net.ccbluex.liquidbounce.config.autoconfig

import net.ccbluex.liquidbounce.api.types.enums.AutoSettingsStatusType
import net.ccbluex.liquidbounce.api.types.enums.AutoSettingsType
import net.ccbluex.liquidbounce.utils.text.PlainText.NEW_LINE
import net.ccbluex.liquidbounce.utils.text.PlainText.SPACE
import net.ccbluex.liquidbounce.utils.text.asPlainText
import net.ccbluex.liquidbounce.utils.text.joinToText
import net.ccbluex.liquidbounce.utils.text.textOf
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@JvmRecord
data class AutoConfigMetadata(
    val name: String,
    val author: String?,
    val date: String?,
    val time: String?,
    val clientVersion: String?,
    val clientCommit: String?,
    val protocolName: String?,
    val protocolVersion: Int?,
    val serverAddress: String?,
    val type: AutoSettingsType?,
    val status: AutoSettingsStatusType?,
    val chat: List<String>?,
) {

    private fun asTexts(): List<Component> = buildList {
        fun addEntry(key: String, value: String?) {
            if (value.isNullOrBlank()) return

            this += textOf(
                key.asPlainText(ChatFormatting.GRAY),
                colon,
                SPACE,
                value.asPlainText(ChatFormatting.WHITE),
            )
        }

        addEntry("名称", name)
        addEntry("作者", author)
        addEntry("日期", date)
        addEntry("时间", time)
        addEntry("客户端版本", clientVersion)
        addEntry("客户端提交", clientCommit)
        addEntry("协议名称", protocolName)
        addEntry("协议版本", protocolVersion?.toString())
        addEntry("类型", type?.displayName)
        addEntry("状态", status?.displayName)
        addEntry("聊天", chat?.joinToString("\n    "))
    }

    fun asText(): Component = asTexts().joinToText(NEW_LINE)

    companion object {
        private val colon = "：".asPlainText(ChatFormatting.DARK_GRAY)

        @JvmField
        val FORMATTER: DateTimeFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
    }

}
