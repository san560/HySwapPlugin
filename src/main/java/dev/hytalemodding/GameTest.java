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
        super(20);
    }

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    @Override
    public void tick(float v, int i, @NonNullDecl ArchetypeChunk archetypeChunk, @NonNullDecl Store store, @NonNullDecl CommandBuffer commandBuffer) {

        LOGGER.atInfo().log("test");


        PlayerRef playerRef =  (PlayerRef) archetypeChunk.getComponent(i, PlayerRef.getComponentType());



        List<Ref<EntityStore>> list = new ArrayList<>();

        int j;
        for(j = 0; j < archetypeChunk.size(); j++) {
            list.add(archetypeChunk.getReferenceTo(j));

            System.out.println(list.get(j));
        }

        assert playerRef != null;
        UUID worlduuid = playerRef.getWorldUuid();
        assert worlduuid != null;
        World world = Universe.get().getWorld(worlduuid);
        Ref ref;
        ref = requireNonNull(archetypeChunk).getReferenceTo(i);
        playerRef.sendMessage(Message.raw("so the component works!"));
        Teleport teleport = new Teleport(world, new Vector3d(100,500,100),new Rotation3f(playerRef.getTransform().getRotation()));
        commandBuffer.addComponent(ref, Teleport.getComponentType(), teleport);

        archetypeChunk.size();


    }

    @NullableDecl
    @Override
    public Query<EntityStore> getQuery() {
        return Query.and(hyswapgame.getComponentType(),PlayerRef.getComponentType());

    }

    public void test(Ref<EntityStore> ref, Store<EntityStore> store){

    }
}
