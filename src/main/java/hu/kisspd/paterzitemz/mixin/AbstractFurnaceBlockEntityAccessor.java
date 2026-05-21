package hu.kisspd.paterzitemz.mixin;

import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractFurnaceBlockEntity.class)
public interface AbstractFurnaceBlockEntityAccessor {

    @Accessor("litTimeRemaining")
    int paterzitemz$getLitTimeRemaining();

    @Accessor("litTimeRemaining")
    void paterzitemz$setLitTimeRemaining(int value);

    @Accessor("litTotalTime")
    int paterzitemz$getLitTotalTime();

    @Accessor("litTotalTime")
    void paterzitemz$setLitTotalTime(int value);
}