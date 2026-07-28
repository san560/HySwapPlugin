package dev.hytalemodding.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
//import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.math.vector.Rotation3f;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.joml.Vector3d;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class HelloCommand extends AbstractPlayerCommand {
    public HelloCommand() {
        super("hello","atest");
    }

    @Override
    protected void execute(@NonNullDecl CommandContext context,
                           @NonNullDecl Store<EntityStore> store,
                           @NonNullDecl Ref<EntityStore> ref,
                           @NonNullDecl PlayerRef playerRef,
                           @NonNullDecl World world) {

        context.sendMessage(Message.raw("test"));
        Teleport teleport = new Teleport(world, new Vector3d(100,100,100),new Rotation3f(playerRef.getHeadRotation()));
        store.addComponent(ref, Teleport.getComponentType(), teleport);
        context.sendMessage(Message.raw("yep!"));

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        scheduler.scheduleAtFixedRate(() -> {
            try {
                System.out.println("Hello, this statement repeats every few minutes!");
                context.sendMessage(Message.raw("hey this message has been sent!"));
                store.addComponent(ref, Teleport.getComponentType(), teleport);
            } catch (Throwable t) {
                // This catches everything, including RuntimeExceptions and Errors
                t.printStackTrace();
            }
        }, 0, 1, TimeUnit.MINUTES);


    }
}
