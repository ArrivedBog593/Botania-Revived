package velrondevs.botania.client.render;

import com.google.common.base.Suppliers;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BuiltInBlockModels;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterBlockModelsEvent;

import org.joml.Vector3f;
import org.joml.Vector3fc;

import velrondevs.botania.api.BotaniaAPI;
import velrondevs.botania.api.internal.ManaBurst;
import velrondevs.botania.client.render.block_entity.PylonBlockEntityRenderer;
import velrondevs.botania.common.block.PylonBlock;
import velrondevs.botania.common.block.block_entity.PylonBlockEntity;
import velrondevs.botania.registry.BotaniaBlocks;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Pylons are only drawn by their block entity renderer, so anything that renders a bare block state (such as the
 * multiblock pages of the Lexica Botania) showed nothing. This gives those block states a model to draw. It does not
 * affect pylons placed in the world, which never use these block models.
 */
@EventBusSubscriber(modid = BotaniaAPI.MODID, value = Dist.CLIENT)
public class PylonBlockSpecialRenderer implements NoDataSpecialModelRenderer {
	private final PylonBlock.Variant variant;
	private final Supplier<PylonBlockEntity> dummy;

	private PylonBlockSpecialRenderer(PylonBlock block) {
		this.variant = block.variant;
		this.dummy = Suppliers.memoize(() -> new PylonBlockEntity(ManaBurst.NO_SOURCE, block.defaultBlockState()));
	}

	@SubscribeEvent
	public static void registerBlockModels(RegisterBlockModelsEvent evt) {
		for (Block block : List.of(BotaniaBlocks.manaPylon, BotaniaBlocks.naturaPylon, BotaniaBlocks.gaiaPylon)) {
			evt.register(BuiltInBlockModels.special(new Unbaked((PylonBlock) block)), block);
		}
	}

	@Override
	public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
		Object renderer = Minecraft.getInstance().getBlockEntityRenderDispatcher().getRenderer(dummy.get());
		if (renderer instanceof PylonBlockEntityRenderer pylonRenderer) {
			pylonRenderer.renderAsBlock(variant, poseStack, submitNodeCollector, lightCoords, overlayCoords);
		}
	}

	@Override
	public void getExtents(Consumer<Vector3fc> output) {
		output.accept(new Vector3f(0, 0, 0));
		output.accept(new Vector3f(1, 1.5F, 1));
	}

	private record Unbaked(PylonBlock block) implements NoDataSpecialModelRenderer.Unbaked {
		@Override
		public MapCodec<Unbaked> type() {
			return MapCodec.unit(this);
		}

		@Override
		public PylonBlockSpecialRenderer bake(SpecialModelRenderer.BakingContext context) {
			return new PylonBlockSpecialRenderer(block);
		}
	}
}
