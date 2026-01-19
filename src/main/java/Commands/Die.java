package Commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.plugin.java.JavaPlugin;

public class Die implements CommandExecutor, Listener {

    JavaPlugin mplugin;
    public Die(JavaPlugin plugin){
        mplugin = plugin;
    }


    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(sender instanceof Player){
            Player player = (Player) sender;
            player.setMetadata("suicidal", new FixedMetadataValue(mplugin, true));
            player.setHealth(0.0);


        }
        return true;
    }
    @EventHandler
    public void deathMessage(PlayerDeathEvent e){
        Player player = (Player) e.getEntity();
        if(player.hasMetadata("suicidal")){
            e.setDeathMessage("§c" + player.getName() + " suicided");
            player.removeMetadata("suicidal", mplugin);
        }
    }
}