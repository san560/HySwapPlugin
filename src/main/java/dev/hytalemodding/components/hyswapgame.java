package dev.hytalemodding.components;

import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.modules.entity.EntityModule;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

import javax.annotation.Nonnull;

public class hyswapgame implements Component<EntityStore> {
    @NullableDecl
    @Override
    public Component<EntityStore> clone() {
        return null;
    }

    @NonNullDecl
    @Nonnull
    public static ComponentType<EntityStore, hyswapgame> getComponentType() {
        return EntityModule.get().gethyswapgameComponentType();
    }
}
