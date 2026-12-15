package fuzs.permanentsponges.common.init;

import fuzs.permanentsponges.common.PermanentSponges;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> PERMANENT_SPONGES_BLOCK_TAG = register("permanent_sponges");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, PermanentSponges.id(name));
        }
    }
}
