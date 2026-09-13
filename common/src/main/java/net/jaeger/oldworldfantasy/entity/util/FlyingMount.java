package net.jaeger.oldworldfantasy.entity.util;

import net.minecraft.world.entity.player.Player;

public interface FlyingMount {

    Player getRidingPlayer();

    boolean isFlying();

    default boolean isHovering() {
        return false;
    }
}
