package velrondevs.botania.integration.iris;

import net.irisshaders.iris.api.v0.IrisApi;
import net.neoforged.fml.ModList;

public final class IrisCompat {
	private static final boolean LOADED = ModList.get().isLoaded("iris");

	private IrisCompat() {}

	public static boolean shaderPackInUse() {
		return LOADED && IrisApi.getInstance().isShaderPackInUse();
	}
}
