package dev.hytalemodding;

import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class GameManager extends JavaPlugin{


    public GameManager(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    public void swap(PlayerRef ref, PlayerRef ref2, Store<EntityStore> store){

    }
}