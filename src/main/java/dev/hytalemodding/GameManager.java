package dev.hytalemodding;

import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.joml.Vector3d;

import java.util.List;
import java.util.SequencedCollection;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GameManager{

    private List<Ref<EntityStore>> PlayersList;
    private int SwapInterval;
    private ScheduledExecutorService scheduler;


    public GameManager(List<Ref<EntityStore>> PlayersList, int SwapInterval) {
            this.PlayersList = PlayersList;
            this.SwapInterval = SwapInterval;
    }


    public void startGame(){

            for(int i = 0; i < PlayersList.size(); i++){
                System.out.println(PlayersList.size());
                Ref<EntityStore> ref = PlayersList.get(i);
                Store store = ref.getStore();

                PlayerRef player = (PlayerRef) store.getComponent(ref,PlayerRef.getComponentType());
                player.sendMessage(Message.raw("startgame function triggered"));

                UUID worlduuid = player.getWorldUuid();
                World world = Universe.get().getWorld(worlduuid);
                int targetIndex = (i + 1) % PlayersList.size();

                PlayerRef targetplayer = (PlayerRef) store.getComponent(PlayersList.get(targetIndex),PlayerRef.getComponentType());
                Teleport teleport = new Teleport(world,new Vector3d(targetplayer.getTransform().getPosition()),player.getTransform().getRotation());
                store.addComponent(ref,Teleport.getComponentType(),teleport);
        }
    }

    public void IntermittentSwap(){
        scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(() -> {
            try{
                World world = Universe.get().getDefaultWorld();
                if(world != null){
                    world.execute(() -> {
                        startGame();
                    });
                }
            } catch (Exception e){
                e.printStackTrace();
            }
        },10,SwapInterval, TimeUnit.SECONDS);


    }
    
    public SequencedCollection<Ref<EntityStore>> GetPlayersList(){
        return this.PlayersList;
    }
}