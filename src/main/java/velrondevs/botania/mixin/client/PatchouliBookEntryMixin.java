package velrondevs.botania.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.util.ARGB;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import velrondevs.botania.api.BotaniaAPI;
import vazkii.patchouli.client.book.BookEntry;

/**
 * Patchouli 26.1 reads "entry_color" without an alpha channel (unlike the book-wide colors), and since 1.21.6 text with
 * zero alpha is not drawn at all, so the titles of those entries were invisible in the Lexica Botania.
 */
@Mixin(BookEntry.class)
public class PatchouliBookEntryMixin {
	@ModifyReturnValue(method = "getEntryColor", at = @At("RETURN"), remap = false)
	private int botania$opaqueEntryColor(int color) {
		BookEntry self = (BookEntry) (Object) this;
		boolean lexica = self.getBook().id.getNamespace().equals(BotaniaAPI.MODID);
		return lexica && ARGB.alpha(color) == 0 ? ARGB.opaque(color) : color;
	}
}
