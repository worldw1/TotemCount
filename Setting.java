package dev.worldw1.totemcount;

final class Setting {
  static int parse(String raw, int fallback, int min, int max) {
    if (raw == null) return fallback;
    String text = raw.strip();
    if (text.equalsIgnoreCase("true")) text = "1";
    if (text.equalsIgnoreCase("false")) text = "0";
    try {
      int value = text.matches("[+-]?[0-9]+") ? Integer.parseInt(text) : Integer.decode(text);
      return Math.clamp(value, min, max);
    } catch (NumberFormatException invalid) {
      return fallback;
    }
  }
}
