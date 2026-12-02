package Events;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Listeners implements Listener {
    private final JavaPlugin plugin;

    public Listeners(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoinEvent(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        boolean firstJoinEnabled = plugin.getConfig().getBoolean("firstJoinEnabled");
        boolean joinEnabled = plugin.getConfig().getBoolean("joinEnabled");

        String joinMessage = plugin.getConfig().getString("JoinMessage");
        String firstJoinMessage = plugin.getConfig().getString("FirstJoinMessage");

        if (joinEnabled && joinMessage != null && player.hasPlayedBefore()) {
            player.sendMessage(joinMessage.replace("%player%", player.getName()));
        }
        if (firstJoinEnabled && firstJoinMessage != null && !player.hasPlayedBefore()) {
            player.sendMessage(firstJoinMessage.replace("%player%", player.getName()));
        }
    }

    public void onPlayerQuitEvent(PlayerQuitEvent event) {
        Player player = event.getPlayer();

        boolean quitEnabled = plugin.getConfig().getBoolean("quitEnabled");
        String quitMessage = plugin.getConfig().getString("QuitMessage");

        if (quitEnabled && quitMessage != null) {
            player.sendMessage(Component.text(quitMessage.replace("%player%", player.getName())));
        } else {
            
        }
    }

}

