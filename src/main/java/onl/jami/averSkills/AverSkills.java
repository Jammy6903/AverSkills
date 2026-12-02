package onl.jami.averSkills;

import onl.jami.averSkills.storage.Driver;
import org.bukkit.configuration.Configuration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class AverSkills extends JavaPlugin {

    private static Configuration cfg;

    @Override
    public void onEnable() {
        // Plugin startup logic
        loadConfig(this);
        Driver.initDb(cfg.getString("database.mongo-uri"));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static void loadConfig(Plugin plugin) {
        plugin.saveDefaultConfig();

        // load config and locale
        cfg = plugin.getConfig();
    }

    public static Configuration getCfg() {
        return cfg;
    }
}
