package dev.worldw1.totemcount;

import java.nio.file.Files;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

final class Config {
  private final Properties values = new Properties();

  Config(String... defaults) {
    for (int i = 0; i < defaults.length; i += 2) values.setProperty(defaults[i], defaults[i + 1]);
    var path = FabricLoader.getInstance().getConfigDir().resolve("totemcount.properties");
    try {
      if (Files.exists(path)) {
        try (var in = Files.newInputStream(path)) {
          values.load(in);
        }
      } else {
        try (var out = Files.newOutputStream(path)) {
          values.store(out, "TotemCount by worldw1");
        }
      }
    } catch (java.io.IOException | IllegalArgumentException e) {
      System.err.println("TotemCount config: " + e.getMessage());
    }
  }

  private final java.util.Map<String,Integer> cache=new java.util.concurrent.ConcurrentHashMap<>();

  int number(String key, int fallback, int min, int max) {
    Integer known=cache.get(key);
    if(known!=null)return Math.clamp(known,min,max);
    if(!values.containsKey(key))return fallback;
    int value=Setting.parse(values.getProperty(key),fallback,Integer.MIN_VALUE,Integer.MAX_VALUE);
    cache.put(key,value);
    return Math.clamp(value,min,max);
  }
}
