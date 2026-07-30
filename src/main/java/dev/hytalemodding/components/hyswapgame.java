package dev.hytalemodding.components;

import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class hyswapgame implements Component<EntityStore> {
    @NullableDecl

    public hyswapgame(){
    }

    public static ComponentType<EntityStore,hyswapgame> TYPE;


    public static void setComponentType(@NullableDecl ComponentType<EntityStore, hyswapgame> type) {
        TYPE = type;
    }

    public static ComponentType<EntityStore, hyswapgame> getComponentType(){
        return TYPE;
    }

    @NullableDecl
    @Override
    public Component<EntityStore> clone() {
        return new hyswapgame();
    }
}
