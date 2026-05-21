package hu.kisspd.paterzitemz.mixin;

import hu.kisspd.paterzitemz.EfficientFurnaceBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin {

    @Inject(method = "serverTick", at = @At("HEAD"))
    private static void paterzitemz$restoreStoredHeat(ServerLevel level, BlockPos pos, BlockState state,
                                                      AbstractFurnaceBlockEntity blockEntity,
                                                      CallbackInfo ci) {
        if (!(blockEntity instanceof EfficientFurnaceBlockEntity efficient)) {
            return;
        }

        AbstractFurnaceBlockEntityAccessor accessor =
                (AbstractFurnaceBlockEntityAccessor) blockEntity;

        ItemStack input = efficient.paterzitemz$getItem(0);

        if (!input.isEmpty()
                && accessor.paterzitemz$getLitTimeRemaining() <= 0
                && efficient.paterzitemz$getStoredHeat() > 0) {

            int storedHeat = efficient.paterzitemz$getStoredHeat();

            accessor.paterzitemz$setLitTimeRemaining(storedHeat);
            accessor.paterzitemz$setLitTotalTime(storedHeat);

            efficient.paterzitemz$setStoredHeat(0);
            blockEntity.setChanged();
        }
    }

    @Inject(method = "serverTick", at = @At("TAIL"))
    private static void paterzitemz$storeUnusedHeat(ServerLevel level, BlockPos pos, BlockState state,
                                                    AbstractFurnaceBlockEntity blockEntity,
                                                    CallbackInfo ci) {
        if (!(blockEntity instanceof EfficientFurnaceBlockEntity efficient)) {
            return;
        }

        AbstractFurnaceBlockEntityAccessor accessor =
                (AbstractFurnaceBlockEntityAccessor) blockEntity;

        ItemStack input = efficient.paterzitemz$getItem(0);

        if (input.isEmpty() && accessor.paterzitemz$getLitTimeRemaining() > 0) {
            int remainingHeat = accessor.paterzitemz$getLitTimeRemaining();

            efficient.paterzitemz$setStoredHeat(remainingHeat);

            accessor.paterzitemz$setLitTimeRemaining(0);
            accessor.paterzitemz$setLitTotalTime(0);

            blockEntity.setChanged();
        }
    }
}