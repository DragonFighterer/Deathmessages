package listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinLeaveMsg implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        event.setJoinMessage("§eEin wildes " + event.getPlayer().getName() + " erscheint!");
    }
    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event){
        event.setQuitMessage("§eDas wilde " + event.getPlayer().getName() + " ist geflohen!");
    }


}
