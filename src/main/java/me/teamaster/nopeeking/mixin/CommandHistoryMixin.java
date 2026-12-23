package me.teamaster.nopeeking.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.CommandHistory;

import me.teamaster.nopeeking.NoPeeking;

@Mixin(CommandHistory.class)
public class CommandHistoryMixin {
    @Inject(method = "addCommand", at = @At("HEAD"), cancellable = true)
    private void addCommand(final String command, CallbackInfo ci) {
        if (NoPeeking.config.commandsToObfuscate.contains(command) || NoPeeking.config.commandsToObfuscate.contains(command.substring(1))) {
            ci.cancel();
        }
    }
}
