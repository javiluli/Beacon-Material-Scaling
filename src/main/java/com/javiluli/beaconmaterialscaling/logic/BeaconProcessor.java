package com.javiluli.beaconmaterialscaling.logic;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

public class BeaconProcessor {

    public static double getRadius(int levels, int bonus) {
        if (levels <= 0) return 0;
        return (levels * 10) + 10 + bonus;
    }

    public static int scanPyramidBonus(Level level, BlockPos pos, int levels) {
        int totalBonus = 0;
        // Escaneamos cada capa de la pirámide
        for (int yOffset = 1; yOffset <= levels; yOffset++) {
            totalBonus += getLevelBonus(level, pos, yOffset);
        }
        return totalBonus;
    }

    private static int getLevelBonus(Level level, BlockPos pos, int yOffset) {
        int y = pos.getY() - yOffset;
        Block material = level.getBlockState(pos.below(yOffset)).getBlock();
        
        // Verificamos si toda la plataforma es del mismo material
        for (int x = pos.getX() - yOffset; x <= pos.getX() + yOffset; x++) {
            for (int z = pos.getZ() - yOffset; z <= pos.getZ() + yOffset; z++) {
                if (level.getBlockState(new BlockPos(x, y, z)).getBlock() != material) return 0;
            }
        }

        if (material == Blocks.GOLD_BLOCK) return 5;
        if (material == Blocks.EMERALD_BLOCK) return 10;
        if (material == Blocks.DIAMOND_BLOCK) return 15;
        if (material == Blocks.NETHERITE_BLOCK) return 20;
        return 0;
    }

    public static void applyEffects(Level level, BlockPos pos, double radius, int levels, Holder<MobEffect> primary, Holder<MobEffect> secondary) {
        if (primary == null || radius <= 0) return;
  
        AABB area = new AABB(pos).inflate(radius).expandTowards(0, level.getMaxBuildHeight(), 0);
        List<Player> players = level.getEntitiesOfClass(Player.class, area);

        for (Player player : players) {
            player.addEffect(new MobEffectInstance(primary, 330, 0, true, true));
            if (levels >= 4 && secondary != null && primary != secondary) {
                player.addEffect(new MobEffectInstance(secondary, 330, 0, true, true));
            }
        }
    }
}