package net.napsternpt.perboatsettings;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.text.Text;
import net.napsternpt.perboatsettings.config.ConfigManager;
import net.napsternpt.perboatsettings.handler.BoatSettingsHandler;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class PerBoatSettingsClient implements ClientModInitializer {
    public static KeyBinding SAVE_BOAT_SETTINGS_KEY;

    @Override
    public void onInitializeClient() {
        ConfigManager.load();

        SAVE_BOAT_SETTINGS_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.perboatsettings.save", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "category.perboatsettings"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            while (SAVE_BOAT_SETTINGS_KEY.wasPressed()) {
                BoatSettingsHandler.saveCurrentAsBoatProfile(client);
                client.player.sendMessage(Text.literal("[PerBoatSettings] Saved current settings as boat profile."), false);
            }

            boolean inBoat = client.player.getVehicle() instanceof BoatEntity;
            BoatSettingsHandler.tick(client, inBoat);
        });
    }
}
