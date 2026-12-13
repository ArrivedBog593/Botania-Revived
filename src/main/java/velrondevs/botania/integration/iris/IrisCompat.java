package velrondevs.botania.integration.iris;

import com.mojang.blaze3d.pipeline.RenderPipeline;

import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.api.v0.IrisProgram;
import net.neoforged.fml.ModList;

public final class IrisCompat {
	private static final boolean LOADED = ModList.get().isLoaded("iris");

	private IrisCompat() {}

	public static boolean shaderPackInUse() {
		return LOADED && IrisApi.getInstance().isShaderPackInUse();
	}

	public static void assignPipelines(RenderPipeline lightmapped, RenderPipeline... textured) {
		if (LOADED) {
			IrisApi api = IrisApi.getInstance();
			api.assignPipeline(lightmapped, IrisProgram.BLOCK_TRANSLUCENT);
			for (RenderPipeline pipeline : textured) {
				api.assignPipeline(pipeline, IrisProgram.TEXTURED);
			}
		}
	}
}
