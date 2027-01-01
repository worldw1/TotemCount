package dev.worldw1.totemcount;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.*;

public final class TotemCount implements ClientModInitializer {
  private static final Config C =
      new Config("lowTotems", "2", "notify", "1", "x", "8", "y", "38", "color", "0x89EBDA");

  public static int num(String key, int fallback) {
    return switch (key) {
      case "lowTotems" -> C.number(key, fallback, 0, 64);
      case "notify" -> C.number(key, fallback, 0, 1);
      case "x" -> C.number(key, fallback, 0, 16384);
      case "y" -> C.number(key, fallback, 0, 16384);
      case "color" -> C.number(key, fallback, 0, 16777215);
      default -> fallback;
    };
  }

  public static int pops;

  public void onInitializeClient() {
    ClientTickEvents.END_CLIENT_TICK.register(
        mc -> {
          var p = mc.player;
          if (p == null) pops = 0;
        });
    HudElementRegistry.addLast(
        Identifier.fromNamespaceAndPath("totemcount", "hud"),
        (g, time) -> {
          var mc = Minecraft.getInstance();
          var p = mc.player;
          if (p == null || mc.screen != null || mc.options.hideGui || p.isSpectator()) return;
          int x = num("x", 8), y = num("y", 8), color = 0xff000000 | num("color", 0x89EBDA);
          String label = "";
          if(p.getInventory().countItem(Items.TOTEM_OF_UNDYING)<=num("lowTotems",2))color=0xffff9966;
          label = "Totems " + p.getInventory().countItem(Items.TOTEM_OF_UNDYING) + "  Pops " + pops;
          if (!label.isEmpty()) {
            g.fill(x, y, x + mc.font.width(label) + 8, y + 12, 0xb0101724);
            g.drawString(mc.font, label, x + 4, y + 2, color, true);
          }
        });
  }
}
