package fuzs.permanentsponges.neoforge.core;

import fuzs.permanentsponges.common.services.CommonAbstractions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.datamaps.builtin.FluidTemperature;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

public class ForgeAbstractions implements CommonAbstractions {

    @Override
    public int getFluidTemperature(Fluid fluid) {
        FluidTemperature fluidTemperature = BuiltInRegistries.FLUID.wrapAsHolder(fluid)
                .getData(NeoForgeDataMaps.FLUID_TEMPERATURES);
        return fluidTemperature != null ? fluidTemperature.kelvin() : FluidTemperature.WATER_TEMPERATURE;
    }
}
