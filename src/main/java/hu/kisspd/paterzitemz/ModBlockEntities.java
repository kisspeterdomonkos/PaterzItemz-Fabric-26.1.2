package hu.kisspd.paterzitemz;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {

    public static final BlockEntityType<EfficientFurnaceBlockEntity> EFFICIENT_FURNACE_BLOCK_ENTITY =
            Registry.register(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    Identifier.fromNamespaceAndPath(PaterzItemz.MOD_ID, "efficient_furnace"),
                    FabricBlockEntityTypeBuilder.create(
                            EfficientFurnaceBlockEntity::new,
                            ModBlocks.EFFICIENT_FURNACE
                    ).build(null)
            );

    public static void initialize() {
    }
}