package fuzs.permanentsponges.common.mixin;

import fuzs.permanentsponges.common.util.LiquidAbsorptionHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FlowingFluid.class)
abstract class FlowingFluidMixin extends Fluid {

    protected FlowingFluidMixin(Fluid.Properties properties) {
        super(properties);
    }

    @Inject(method = "canHoldSpecificFluid", at = @At("HEAD"), cancellable = true)
    private static void canHoldFluid(BlockGetter blockGetter, BlockPos blockPos, BlockState blockState, FluidState fluidState, CallbackInfoReturnable<Boolean> callback) {
        if (blockGetter instanceof ServerLevel serverLevel &&
                LiquidAbsorptionHelper.tryPreventLiquidFromEntering(serverLevel, blockPos, fluidState.getType())) {
            callback.setReturnValue(false);
        }
    }
}
