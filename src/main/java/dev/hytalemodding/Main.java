package dev.hytalemodding;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import dev.hytalemodding.commands.HelloCommand;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class Main extends JavaPlugin {


    public Main(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    @Override
    public void setup(){
        this.getCommandRegistry().registerCommand(new HelloCommand());
    }
}
