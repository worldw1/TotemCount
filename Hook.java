package dev.worldw1.totemcount.mixin;

import dev.worldw1.totemcount.TotemCount;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(net.minecraft.client.renderer.GameRenderer.class)
public class Hook {
  @Inject(method = "displayItemActivation", at = @At("HEAD"))
  private void count(ItemStack stack, CallbackInfo ci) {
    var p = Minecraft.getInstance().player;
    if (p != null && stack.is(Items.TOTEM_OF_UNDYING)) {
      TotemCount.pops++;
      if (TotemCount.num("notify", 1) > 0)
        p.displayClientMessage(Component.literal("Totem popped • " + TotemCount.pops), false);
    }
  }
}
