package net.searchies.searchlib.init;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.searchies.searchlib.SearchLib;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ModConfig {
    public static ModConfig INSTANCE;

    public List<String> mutedPlayers = new ArrayList<>();
    public boolean mutedMessageWarning = true;
    public boolean mutedGlobalWarning = true;

    public static void load() {
        File configFile = FabricLoader.getInstance().getConfigDir().resolve("searchlib.json").toFile();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        if (configFile.exists()) {
            try (FileReader reader = new FileReader(configFile)) {
                INSTANCE = gson.fromJson(reader, ModConfig.class);
            } catch (IOException e) {
                INSTANCE = new ModConfig();
            }
        } else {
            INSTANCE = new ModConfig();
            save();
        }
    }

    public static void save() {
        File configFile = FabricLoader.getInstance().getConfigDir().resolve("searchlib.json").toFile();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter(configFile)) {
            writer.write(gson.toJson(INSTANCE));
        } catch (IOException e) {
            SearchLib.LOGGER.error("Config not saved: ", e);
        }
    }
}
