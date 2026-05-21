package hu.kisspd.paterzitemz;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.FurnaceMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class EfficientFurnaceBlockEntity extends AbstractFurnaceBlockEntity {

    private int storedHeat;

    public EfficientFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(
                ModBlockEntities.EFFICIENT_FURNACE_BLOCK_ENTITY,
                pos,
                blockState,
                RecipeType.SMELTING
        );
    }

    public int paterzitemz$getStoredHeat() {
        return storedHeat;
    }

    public void paterzitemz$setStoredHeat(int storedHeat) {
        this.storedHeat = Math.max(0, storedHeat);
        this.setChanged();
    }

    public ItemStack paterzitemz$getItem(int slot) {
        return this.getItem(slot);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("StoredHeat", this.storedHeat);
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container.paterzitemz.efficient_furnace");
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
        return new FurnaceMenu(containerId, inventory, this, this.dataAccess);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.storedHeat = input.getIntOr("StoredHeat", 0);
    }
}