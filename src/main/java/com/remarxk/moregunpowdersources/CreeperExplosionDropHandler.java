package com.remarxk.moregunpowdersources;

import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;

import java.util.Random;

@EventBusSubscriber(modid = Moregunpowdersources.MODID)
public class CreeperExplosionDropHandler {
    private static final Random RANDOM = new Random();

    @SubscribeEvent
    public static void onExplosion(ExplosionEvent.Detonate event){
        var source = event.getExplosion().getDirectSourceEntity();

        if (source == null){
            return;
        }

        if (source.getType() != EntityType.CREEPER){
            return;
        }

        boolean isDrop = RANDOM.nextInt(101) <= Config.CREEP_EXPLOSION_DROP_PROBABILITY.get();
        if (!isDrop){
            return;
        }

        int dropCount = 1 + RANDOM.nextInt(Config.CREEP_EXPLOSION_MAX_NUM.get());

        var level = event.getLevel();

        ItemEntity drop = new ItemEntity(
                level,
            source.getX(),
            source.getY(),
            source.getZ(),
            Items.GUNPOWDER.getDefaultInstance().copyWithCount(dropCount)
        );

        level.addFreshEntity(drop);
    }
}
