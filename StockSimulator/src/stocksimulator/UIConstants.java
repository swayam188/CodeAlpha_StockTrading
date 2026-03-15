package stocksimulator;

import java.awt.Color;
import java.awt.Font;

public class UIConstants {
    // Dark mode color palette - Modernized
    public static final Color ACCENT_GREEN = new Color(10, 191, 83);
    public static final Color ACCENT_RED = new Color(255, 68, 68);
    public static final Color ACCENT_BLUE = new Color(0, 122, 255);
    public static final Color ACCENT_HOVER = new Color(255, 255, 255, 30);
    
    public static final Color BG_APP = new Color(15, 15, 15);
    public static final Color BG_DARK = new Color(22, 22, 24);
    public static final Color BG_PANEL = new Color(28, 28, 30);
    public static final Color BG_PANEL_LIGHT = new Color(38, 38, 40);
    
    public static final Color TEXT_PRIMARY = new Color(255, 255, 255);
    public static final Color TEXT_SECONDARY = new Color(152, 152, 157);
    public static final Color BORDER_COLOR = new Color(56, 56, 58);

    // Modern Fonts - Using standard Sans-Serif fallbacks if Segoe UI isn't available
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_SUBHEADER = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_MONO = new Font("Consolas", Font.PLAIN, 14);
}
