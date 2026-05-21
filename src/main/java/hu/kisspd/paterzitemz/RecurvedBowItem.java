package hu.kisspd.paterzitemz;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.BowItem;
import org.jspecify.annotations.Nullable;

public class RecurvedBowItem extends BowItem {

    private static final double VANILLA_ARROW_BASE_DAMAGE = 2.0D;
    private static final double RECURVED_ARROW_BASE_DAMAGE = VANILLA_ARROW_BASE_DAMAGE * 1.2D;

    public RecurvedBowItem(Properties properties) {
        super(properties);
    }

    @Override
    protected void shootProjectile(LivingEntity shooter,
                                   Projectile projectileEntity,
                                   int index,
                                   float power,
                                   float uncertainty,
                                   float angle,
                                   @Nullable LivingEntity targetOverride) {
        super.shootProjectile(shooter, projectileEntity, index, power, uncertainty, angle, targetOverride);

        if (projectileEntity instanceof AbstractArrow arrow) {
            arrow.setBaseDamage(RECURVED_ARROW_BASE_DAMAGE);
        }
    }
}