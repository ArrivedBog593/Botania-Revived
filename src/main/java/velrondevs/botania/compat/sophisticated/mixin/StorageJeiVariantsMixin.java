package velrondevs.botania.compat.sophisticated.mixin;

import net.minecraft.world.item.BlockItem;
import net.p3pp3rf1y.sophisticatedcore.compat.recipeviewers.common.IRecipeViewerDisplayCatalog;
import net.p3pp3rf1y.sophisticatedcore.compat.recipeviewers.common.subtypes.PropertyBasedSubtypeInterpreter;
import net.p3pp3rf1y.sophisticatedstorage.compat.recipeviewers.common.subtypes.BarrelSubtypeInterpreter;
import net.p3pp3rf1y.sophisticatedstorage.compat.recipeviewers.common.subtypes.ChestSubtypeInterpreter;
import net.p3pp3rf1y.sophisticatedstorage.compat.recipeviewers.jei.StorageJeiPlugin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import velrondevs.botania.compat.sophisticated.storage.BotaniaStorageRegistry;

import java.util.Map;

@Mixin(value = StorageJeiPlugin.class, remap = false)
public abstract class StorageJeiVariantsMixin {
	@Inject(method = "createCatalog", at = @At("HEAD"))
	private static void botania$addStorageInterpreters(Map<BlockItem, PropertyBasedSubtypeInterpreter> interpreters,
			CallbackInfoReturnable<IRecipeViewerDisplayCatalog> cir) {
		PropertyBasedSubtypeInterpreter barrel = new BarrelSubtypeInterpreter();
		PropertyBasedSubtypeInterpreter chest = new ChestSubtypeInterpreter();
		for (BlockItem item : BotaniaStorageRegistry.barrelItems()) {
			interpreters.put(item, barrel);
		}
		for (BlockItem item : BotaniaStorageRegistry.chestItems()) {
			interpreters.put(item, chest);
		}
	}
}
