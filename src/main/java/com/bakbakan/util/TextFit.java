package com.bakbakan.util;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public final class TextFit {

    private TextFit() {
    }

    public static Font fit(Font base, String text, double maxWidth, double minSize) {
        if (text == null || text.isEmpty() || maxWidth <= 0) {
            return base;
        }
        Text measure = new Text(text);
        measure.setFont(base);
        double width = measure.getLayoutBounds().getWidth();
        if (width <= maxWidth || width <= 0) {
            return base;
        }
        double size = Math.max(minSize, base.getSize() * maxWidth / width);
        return Font.font(base.getFamily(), weightOf(base), size);
    }

    private static FontWeight weightOf(Font font) {
        String style = font.getStyle() == null ? "" : font.getStyle().toLowerCase();
        if (style.contains("semi") && style.contains("bold")) {
            return FontWeight.SEMI_BOLD;
        }
        if (style.contains("bold")) {
            return FontWeight.BOLD;
        }
        if (style.contains("medium")) {
            return FontWeight.MEDIUM;
        }
        if (style.contains("light")) {
            return FontWeight.LIGHT;
        }
        return FontWeight.NORMAL;
    }
}
