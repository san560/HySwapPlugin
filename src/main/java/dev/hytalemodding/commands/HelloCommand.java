package dev.hytalemodding.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
//import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.math.vector.Rotation3f;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.Argument;
import com.hypixel.hytale.server.core.command.system.arguments.system.DefaultArg;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractTargetPlayersCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.components.hyswapgame;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.joml.Vector3d;

import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

import static com.hypixel.hytale.logger.HytaleLogger.getLogger;


public class HelloCommand extends AbstractTargetPlayersCommand {

    //RequiredArg<PlayerRef> playerArg;
    public HelloCommand() {
        super("hello","atest");

        //this.playerArg = this.withRequiredArg("target player","player to target", ArgTypes.PLAYER_REF);
    }




    @Override
    protected void execute(@NonNullDecl CommandContext commandContext, @NonNullDecl World world, @NonNullDecl Store<EntityStore> store, @NonNullDecl List<Ref<EntityStore>> list) {




        commandContext.sendMessage(Message.raw("test"));
        Ref<EntityStore> refy = commandContext.senderAsPlayerRef();
        hyswapgame hy = new hyswapgame();
        assert refy != null;
        store.addComponent(refy,hyswapgame.getComponentType(),hy);
        for (Ref<EntityStore> ref : list) {
            if(ref != refy){
                hyswapgame hy1 = new hyswapgame();
                assert hyswapgame.getComponentType() != null;
                System.out.println(ref);
                store.addComponent(ref, hyswapgame.getComponentType(), hy1);
            }

        }


    }
}
