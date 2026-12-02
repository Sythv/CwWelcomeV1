package xsythv;

import xsythv.Events.playerEvents;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
       this.saveDefaultConfig();
       this.getServer().getPluginManager().registerEvents(new playerEvents(this), this);
       this.getLogger().info("Plugin has been enabled!");
    }
}
