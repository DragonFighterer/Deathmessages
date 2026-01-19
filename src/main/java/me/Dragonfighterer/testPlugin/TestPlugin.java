package me.Dragonfighterer.testPlugin;

import Commands.Die;
import listeners.DeathMessages;
import listeners.JoinLeaveMsg;
import org.bukkit.plugin.java.JavaPlugin;

public final class TestPlugin extends JavaPlugin{

    @Override
    public void onEnable() {
        System.out.println("started");
        getServer().getPluginManager().registerEvents(new JoinLeaveMsg(), this );
        getServer().getPluginManager().registerEvents(new DeathMessages(), this);


        Die diecommand = new Die(this);
        this.getCommand("die").setExecutor(diecommand);
        getServer().getPluginManager().registerEvents(diecommand, this);

    }


}
