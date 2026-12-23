package bl4ckscor3.mod.nolancheating;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;
import net.fabricmc.api.ClientModInitializer;

public class FabricEntrypoint implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ConfigRegistry.INSTANCE.register(NoLANCheating.MODID, ModConfig.Type.CLIENT, Config.CONFIG_SPEC);
		ConfigScreenFactoryRegistry.INSTANCE.register(NoLANCheating.MODID, ConfigurationScreen::new);
	}
}
