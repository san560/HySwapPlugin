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

public class GameManager{

    private List<Ref<EntityStore>> PlayersList;
    private int SwapInterval;


    public GameManager(List<Ref<EntityStore>> PlayersList, int SwapInterval) {
            this.PlayersList = PlayersList;
            this.SwapInterval = SwapInterval;
    }

    public void startGame(){
        
            for(int i = 0; i < PlayersList.size(); i++){

                Ref<EntityStore> ref = PlayersList.get(i);
                Store store = ref.getStore();

                PlayerRef player = (PlayerRef) store.getComponent(ref,PlayerRef.getComponentType());
                player.sendMessage(Message.raw("startgame function triggered"));

                UUID worlduuid = player.getWorldUuid();
                World world = Universe.get().getWorld(worlduuid);
                if (i != PlayersList.size() - 1) {
                    PlayerRef targetplayer = (PlayerRef) store.getComponent(PlayersList.get(i+1),PlayerRef.getComponentType());
                    Teleport teleport = new Teleport(world,new Vector3d(targetplayer.getTransform().getPosition()),player.getTransform().getRotation());
                    store.addComponent(ref,Teleport.getComponentType(),teleport);
                }
                else {
                    Teleport teleport1 = new Teleport(world,new Vector3d(100,500,100),player.getTransform().getRotation());
                    store.addComponent(ref,Teleport.getComponentType(),teleport1);
                }


        }
    }
    
    public SequencedCollection<Ref<EntityStore>> GetPlayersList(){
        return this.PlayersList;
    }
}