package dev.hytalemodding;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.tick.DelayedEntitySystem;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.math.vector.Rotation3f;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.components.hyswapgame;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.joml.Vector3d;

import java.util.*;

import static java.util.Objects.*;


public class GameTest extends DelayedEntitySystem<EntityStore> {
    public GameTest(float intervalSec) {
        super(30);
    }

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();



    @Override
    public void tick(float v, int i, @NonNullDecl ArchetypeChunk archetypeChunk, @NonNullDecl Store store, @NonNullDecl CommandBuffer commandBuffer) {



        System.out.println(archetypeChunk.size());

        PlayerRef playerRef = (PlayerRef) archetypeChunk.getComponent(i, PlayerRef.getComponentType());

        assert playerRef != null;
        playerRef.sendMessage(Message.raw(String.valueOf(getIntervalSec())));

        int targetIndex;

        if (i == archetypeChunk.size() - 1) {
            targetIndex = 0;
        } else {
            targetIndex = i + 1;
        }

        PlayerRef targetplayerref = (PlayerRef) archetypeChunk.getComponent(targetIndex, PlayerRef.getComponentType());

        if (archetypeChunk.size() == 1) {
            playerRef.sendMessage(Message.raw("hey theres no other players in the list"));
            return;
        }

        assert targetplayerref != null;

        UUID worlduuid = playerRef.getWorldUuid();
        assert worlduuid != null;
        World world = Universe.get().getWorld(worlduuid);

        Ref ref;
        ref = requireNonNull(archetypeChunk).getReferenceTo(i);
        playerRef.sendMessage(Message.raw("so the component works!"));
        Teleport teleport = new Teleport(world, new Vector3d(targetplayerref.getTransform().getPosition()), new Rotation3f(targetplayerref.getTransform().getRotation()));
        commandBuffer.addComponent(ref, Teleport.getComponentType(), teleport);




    }

    @NullableDecl
    @Override
    public Query<EntityStore> getQuery() {
        return Query.and(hyswapgame.getComponentType(),PlayerRef.getComponentType());

    }


}
