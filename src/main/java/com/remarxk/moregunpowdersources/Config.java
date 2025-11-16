package com.remarxk.moregunpowdersources;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue CREEP_EXPLOSION_DROP_PROBABILITY = BUILDER
            .translation("config.moregunpowdersources.explosion_drop_probability")
            .defineInRange("creepExplosionGunpowderProbability", 20, 0, 100);

    public static final ModConfigSpec.IntValue CREEP_EXPLOSION_MAX_NUM = BUILDER
            .translation("config.moregunpowdersources.explosion_drop_max_num")
            .defineInRange("magicNumberIntroduction", 2, 0, Integer.MAX_VALUE);

    static final ModConfigSpec SPEC = BUILDER.build();
}
