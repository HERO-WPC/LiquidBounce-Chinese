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
package net.ccbluex.liquidbounce;

import net.ccbluex.liquidbounce.utils.client.GitInfo;
import org.jspecify.annotations.NullMarked;

import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * This class is for manual open of the jar file.
 * It should not use any other external libraries such as Kotlin stdlib, JavaFX or Minecraft
 * because they are not included in the jar.
 */
@NullMarked
public final class LiquidInstruction {

  private LiquidInstruction() {}

  private static Stream<ImageIcon> loadIcons() {
    return Stream.of(
            "/resources/liquidbounce/icon_64x64.png",
            "/resources/liquidbounce/icon_32x32.png",
            "/resources/liquidbounce/icon_16x16.png"
        ).map(LiquidInstruction.class::getResource)
        .filter(Objects::nonNull)
        .map(ImageIcon::new);
  }

  private static boolean browse(URI uri) {
    try {
      Desktop.getDesktop().browse(uri);
      return true;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  public static void main(String[] args) {
    var buttons = new String[]{"手动安装指南", "下载 LiquidLauncher", "打开 GitHub", "打开 Discord", "关闭"};

    var result = JOptionPane.showOptionDialog(
        null,
        """
            欢迎使用 %s！

            这是一个 Fabric 模组，你需要通过启动器和 Fabric 来使用它。

            你可以点击下方按钮打开手动安装指南，或下载 LiquidLauncher。
            如需帮助，可以加入我们的 Discord 服务器获取支持。
            如果发现 Bug 或有功能建议，请在 GitHub 仓库中反馈。
            """.formatted(LiquidBounce.CLIENT_NAME),
        LiquidBounce.CLIENT_NAME + "，作者：" + LiquidBounce.CLIENT_AUTHOR + "（" + GitInfo.version() + "）",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.INFORMATION_MESSAGE,
        loadIcons().findFirst().orElse(null),
        buttons,
        buttons[0]
    );

    switch (result) {
      case 0 -> browse(URI.create("https://liquidbounce.net/docs/get-started/manual-installation"));
      case 1 -> browse(URI.create("https://liquidbounce.net/download"));
      case 2 -> browse(URI.create("https://github.com/CCBlueX/LiquidBounce"));
      case 3 -> browse(URI.create("https://liquidbounce.net/discord"));
      default -> System.exit(0);
    }
  }

}
