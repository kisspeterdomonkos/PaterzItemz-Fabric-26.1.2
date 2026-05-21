package hu.kisspd.paterzitemz.mixin;

import hu.kisspd.paterzitemz.ModItems;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerMixin {

    @Inject(method = "getFieldOfViewModifier", at = @At("RETURN"), cancellable = true)
    private void paterzitemz$modifyRecurvedBowFov(boolean firstPerson, float effectScale, CallbackInfoReturnable<Float> cir) {
        AbstractClientPlayer player = (AbstractClientPlayer) (Object) this;

        if (!player.isUsingItem()) {
            return;
        }

        ItemStack activeStack = player.getUseItem();
        if (!activeStack.is(ModItems.RECURVED_BOW)) {
            return;
        }

        int useTicks = player.getTicksUsingItem();
        float pull = BowItem.getPowerForTime(useTicks);

        float fovModifier = 1.0F - pull * 0.15F;
        float scaledModifier = net.minecraft.util.Mth.lerp(effectScale, 1.0F, fovModifier);

        cir.setReturnValue(cir.getReturnValue() * scaledModifier);
    }
}