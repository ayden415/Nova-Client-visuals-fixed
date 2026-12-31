package dev.nova;

public enum Module {
    WATERMARK("Watermark", true),
    INFO("FPS & Coords", true),
    KEYSTROKES("Keystrokes", true),
    FULLBRIGHT("Fullbright", false),
    ZOOM("Zoom (hold C)", true),
    LOW_FIRE("Low Fire", true);

    public final String title;
    public boolean enabled;

    Module(String title, boolean enabled) {
        this.title = title;
        this.enabled = enabled;
    }
}
