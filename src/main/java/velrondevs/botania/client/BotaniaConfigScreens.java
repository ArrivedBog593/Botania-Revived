package velrondevs.botania.client;

import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Enables the "Config" button of the mod list: NeoForge builds the screen from the registered config specs.
 * Client only, kept in its own class so a dedicated server never loads the GUI classes.
 */
public final class BotaniaConfigScreens {
	private BotaniaConfigScreens() {}

	public static void register(ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
	}
}
