package dev.hytalemodding;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.commands.HelloCommand;
import dev.hytalemodding.components.hyswapgame;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class Main extends JavaPlugin {


    public Main(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    @Override
    public void setup(){
        var registry = getEntityStoreRegistry();
        var hytype = registry.registerComponent(hyswapgame.class,null);
        hyswapgame.setComponentType(hytype);
        this.getCommandRegistry().registerCommand(new HelloCommand());
        this.getEntityStoreRegistry().registerSystem(new GameTest(20.0f));
        getLogger().atInfo().log("testing");

    }

    @Override
    protected void start() {
        // 2. This code runs right after all plugins complete their setup phase

        getLogger().atInfo().log("Setup is complete!");
    }

}
