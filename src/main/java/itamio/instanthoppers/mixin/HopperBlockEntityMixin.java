package itamio.instanthoppers.mixin;

import net.minecraft.world.level.block.entity.HopperBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(HopperBlockEntity.class)
public class HopperBlockEntityMixin {
    @ModifyConstant(method = "pushItemsTick", constant = @Constant(intValue = 8))
    private static int instanthoppers$fastCooldown(int original) {
        return 1;
    }

    @ModifyConstant(method = "tryMoveItems", constant = @Constant(intValue = 8))
    private static int instanthoppers$fastMoveCooldown(int original) {
        return 1;
    }
}
