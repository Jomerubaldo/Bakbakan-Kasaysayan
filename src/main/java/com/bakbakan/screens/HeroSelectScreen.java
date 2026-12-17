package com.bakbakan.screens;

import com.bakbakan.assets.AssetManager;
import com.bakbakan.assets.SpriteProvider;
import com.bakbakan.entities.GameSession;
import com.bakbakan.entities.HeroData;
import com.bakbakan.events.GameEventBus;
import com.bakbakan.events.ScreenChangeEvent;
import com.bakbakan.events.SoundRequestEvent;
import com.bakbakan.ui.BackdropArt;
import com.bakbakan.ui.PixelRenderer;
import com.bakbakan.util.GameConfig;
import com.bakbakan.util.TextFit;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.util.ArrayList;
import java.util.List;

public class HeroSelectScreen implements Screen {

    private static final int COLS = 6;
    private static final int ROWS = 2;
    private static final double CARD_WIDTH = 190;
    private static final double CARD_HEIGHT = 232;
    private static final double CARD_GAP_X = 12;
    private static final double CARD_GAP_Y = 14;
    private static final double CARD_Y = 124;
    private static final double START_X =
            (GameConfig.WIDTH - (CARD_WIDTH * COLS + CARD_GAP_X * (COLS - 1))) / 2.0;

    private static final double BUTTON_W = 150;
    private static final double BUTTON_H = 46;
    private static final double BACK_X = 40;
    private static final double BACK_Y = 646;
    private static final double CONFIRM_X = GameConfig.WIDTH - BACK_X - BUTTON_W;

    private static final double ARROW_R = 16;
    private static final double ARROW_LEFT_CX = 17;
    private static final double ARROW_RIGHT_CX = GameConfig.WIDTH - 17;
    private static final double ARROW_CY =
            CARD_Y + (ROWS * CARD_HEIGHT + (ROWS - 1) * CARD_GAP_Y) / 2.0;

    private static final Font NAME_FONT = Font.font("Segoe UI", FontWeight.BOLD, 15);
    private static final Font WEAPON_FONT = Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11);
    private static final Font DESC_FONT = Font.font("Segoe UI", FontWeight.NORMAL, 12);
    private static final Font STAT_FONT = Font.font("Segoe UI", FontWeight.NORMAL, 10);

    private final GameEventBus bus;
    private final GameSession session;
    private final SpriteProvider sprites;
    private final StackPane root;
    private final Canvas canvas;
    private final PixelRenderer pixels = new PixelRenderer();
    private final List<List<String>> descriptionLines = new ArrayList<>();

    private int selected;
    private boolean backHovered;
    private boolean confirmHovered;
    private boolean leftArrowHovered;
    private boolean rightArrowHovered;
    private double elapsed;

    public HeroSelectScreen(GameEventBus bus, GameSession session, AssetManager assets) {
        this.bus = bus;
        this.session = session;
        this.sprites = new SpriteProvider(assets);
        this.canvas = new Canvas(GameConfig.WIDTH, GameConfig.HEIGHT);
        this.root = new StackPane(canvas);
        this.root.setStyle("-fx-background-color: #0b1020;");
        for (HeroData hero : HeroData.ALL) {
            descriptionLines.add(wrap(hero.description(), DESC_FONT, CARD_WIDTH - 28));
        }
    }

    @Override
    public StackPane getRoot() {
        return root;
    }

    @Override
    public String getName() {
        return "HeroSelect";
    }

    @Override
    public void onShow() {
        selected = 0;
        if (session.hasSelectedHero()) {
            int index = HeroData.ALL.indexOf(session.getSelectedHero());
            if (index >= 0) {
                selected = index;
            }
        }
        backHovered = false;
        confirmHovered = false;
        leftArrowHovered = false;
        rightArrowHovered = false;
        bus.fire(new SoundRequestEvent("menu", true));
        render();
    }

    @Override
    public void update(double dt) {
        elapsed += dt;
    }

    @Override
    public void render() {
        GraphicsContext out = canvas.getGraphicsContext2D();
        GraphicsContext gc = pixels.begin();

        drawBackdrop(gc);

        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(Color.web("#f4c542"));
        gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, 40));
        gc.fillText("Choose Your Hero", GameConfig.WIDTH / 2.0, 76);

        gc.setFill(Color.web("#9aa4c0"));
        gc.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 15));
        gc.fillText("Click the side arrows or use Left / Right to browse. Enter or click a card to fight.",
                GameConfig.WIDTH / 2.0, 106);

        for (int i = 0; i < HeroData.ALL.size(); i++) {
            int col = i % COLS;
            int row = i / COLS;
            double x = START_X + col * (CARD_WIDTH + CARD_GAP_X);
            double y = CARD_Y + row * (CARD_HEIGHT + CARD_GAP_Y);
            drawCard(gc, i, x, y);
        }

        drawArrowButtons(gc);

        drawBottomButton(gc, BACK_X, BACK_Y, "Back", backHovered);
        drawBottomButton(gc, CONFIRM_X, BACK_Y, "Select", confirmHovered);

        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(Color.web("#6d7796"));
        gc.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 12));
        gc.fillText("Esc = Back   |   Every hero is portrayed with respect.",
                GameConfig.WIDTH / 2.0, 712);

        pixels.end(out);
    }

    private void drawBackdrop(GraphicsContext gc) {
        gc.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#061726")),
                new Stop(0.45, Color.web("#0b2b35")),
                new Stop(1, Color.web("#2a1810"))));
        gc.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);

        gc.setStroke(Color.web("#f4c542", 0.045));
        gc.setLineWidth(2);
        for (double x = -220; x < GameConfig.WIDTH + 220; x += 46) {
            gc.strokeLine(x, 0, x + 250, GameConfig.HEIGHT);
            gc.strokeLine(x, 0, x - 250, GameConfig.HEIGHT);
        }

        double cx = GameConfig.WIDTH / 2.0;
        gc.save();
        gc.translate(cx, 165);
        gc.rotate(elapsed * 3);
        gc.translate(-cx, -165);
        BackdropArt.sunRays(gc, cx, 165, 360, Color.web("#f4c542", 0.07));
        gc.restore();

        gc.setFill(Color.web("#f4c542", 0.08));
        gc.fillOval(cx - 150, 15, 300, 300);
        gc.setFill(Color.web("#ffd97a", 0.12));
        gc.fillOval(cx - 90, 75, 180, 180);

        BackdropArt.star(gc, 260, 118, 15, Color.web("#f4c542", 0.55));
        BackdropArt.star(gc, 1020, 118, 15, Color.web("#f4c542", 0.55));
        BackdropArt.star(gc, 640, 60, 10, Color.web("#f4c542", 0.50));

        gc.setFill(Color.web("#082029"));
        gc.fillPolygon(new double[]{0, 190, 380, 600, 820, 1040, 1280},
                new double[]{600, 470, 590, 440, 590, 460, 600}, 7);
        gc.setFill(Color.web("#0a2630"));
        gc.fillPolygon(new double[]{0, 250, 470, 720, 980, 1280},
                new double[]{640, 540, 630, 510, 620, 640}, 6);
        gc.setFill(Color.web("#101a20"));
        gc.fillRect(0, 620, GameConfig.WIDTH, GameConfig.HEIGHT - 620);

        for (int i = 0; i < 16; i++) {
            double fx = (i * 191 + elapsed * 16 * (i % 3 + 1)) % GameConfig.WIDTH;
            double fy = 360 + Math.sin(elapsed * 1.4 + i) * 80 + (i % 6) * 22;
            double alpha = 0.18 + 0.12 * Math.sin(elapsed * 2 + i);
            gc.setFill(Color.web("#f4c542", Math.max(0.04, alpha)));
            gc.fillOval(fx, fy, 3, 3);
        }
    }

    private void drawPortraitFrame(GraphicsContext gc, double x, double y, double w, double h,
                                   HeroData hero, Color accent, boolean selected,
                                   double scale) {
        Color primary = Color.web(hero.primaryColor());

        gc.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, primary.interpolate(Color.web("#0a1018"), 0.45)),
                new Stop(1, Color.web("#070c14"))));
        gc.fillRoundRect(x, y, w, h, 12, 12);

        gc.save();
        gc.beginPath();
        gc.rect(x, y, w, h);
        gc.clip();

        gc.setFill(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 0.20));
        gc.fillOval(x + w / 2.0 - 48, y + 18, 96, 96);

        gc.setFill(Color.web("#000000", 0.30));
        gc.fillOval(x + w / 2.0 - 46, y + h - 24, 92, 16);

        sprites.renderPortrait(gc, hero, x + w / 2.0, y + h - 12, scale, true);
        gc.restore();

        gc.setStroke(selected ? accent : Color.web("#2a3350"));
        gc.setLineWidth(selected ? 2.5 : 1.5);
        gc.strokeRoundRect(x, y, w, h, 12, 12);

        gc.setStroke(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 0.65));
        gc.setLineWidth(2);
        gc.strokeLine(x + 8, y + 8, x + 26, y + 8);
        gc.strokeLine(x + 8, y + 8, x + 8, y + 26);
        gc.strokeLine(x + w - 8, y + 8, x + w - 26, y + 8);
        gc.strokeLine(x + w - 8, y + 8, x + w - 8, y + 26);
    }

    private void drawCard(GraphicsContext gc, int index, double x, double y) {
        HeroData hero = HeroData.ALL.get(index);
        Color primary = Color.web(hero.primaryColor());
        Color accent = Color.web(hero.accentColor());
        boolean isSelected = index == selected;

        if (isSelected) {
            gc.setFill(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 0.20));
            gc.fillRoundRect(x - 5, y - 5, CARD_WIDTH + 10, CARD_HEIGHT + 10, 20, 20);
        }

        gc.setFill(Color.web("#0f1b2a"));
        gc.fillRoundRect(x, y, CARD_WIDTH, CARD_HEIGHT, 14, 14);
        gc.setStroke(isSelected ? accent : Color.web("#2a3350"));
        gc.setLineWidth(isSelected ? 3 : 1.5);
        gc.strokeRoundRect(x, y, CARD_WIDTH, CARD_HEIGHT, 14, 14);

        gc.setFill(primary);
        gc.fillRect(x + 2, y + 2, CARD_WIDTH - 4, 6);

        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(Color.web("#f4f6ff"));
        gc.setFont(TextFit.fit(NAME_FONT, hero.name(), CARD_WIDTH - 16, 11));
        gc.fillText(hero.name(), x + CARD_WIDTH / 2.0, y + 26, CARD_WIDTH - 16);

        gc.setFill(accent);
        gc.setFont(TextFit.fit(WEAPON_FONT, hero.weapon(), CARD_WIDTH - 16, 9));
        gc.fillText(hero.weapon(), x + CARD_WIDTH / 2.0, y + 42, CARD_WIDTH - 16);

        drawPortraitFrame(gc, x + 10, y + 50, CARD_WIDTH - 20, 86,
                hero, accent, isSelected, 0.40);

        drawStat(gc, x + 12, y + 146, "SPD", hero.speed(), accent);
        drawStat(gc, x + 12, y + 166, "DMG", hero.damage(), accent);
        drawStat(gc, x + 12, y + 186, "DEF", hero.defense(), accent);

        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(Color.web("#7f8aa8"));
        gc.setFont(STAT_FONT);
        gc.fillText("Mana regen " + (int) hero.manaRegen(),
                x + CARD_WIDTH / 2.0, y + 214);
    }

    private void drawStat(GraphicsContext gc, double x, double y,
                          String label, double value, Color accent) {
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setFill(Color.web("#8f9ab8"));
        gc.setFont(STAT_FONT);
        gc.fillText(label, x, y + 9);

        double barX = x + 54;
        double barWidth = CARD_WIDTH - 28 - 54;
        gc.setFill(Color.web("#242d49"));
        gc.fillRoundRect(barX, y, barWidth, 8, 6, 6);
        gc.setFill(accent);
        gc.fillRoundRect(barX, y, Math.max(4, barWidth * (value / 100.0)), 8, 6, 6);
    }

    private void drawBottomButton(GraphicsContext gc, double x, double y,
                                  String label, boolean hovered) {
        gc.setFill(hovered ? Color.web("#f4c542") : Color.web("#1c2745"));
        gc.fillRoundRect(x, y, BUTTON_W, BUTTON_H, 14, 14);
        gc.setStroke(hovered ? Color.web("#ffe89a") : Color.web("#34405f"));
        gc.setLineWidth(2);
        gc.strokeRoundRect(x, y, BUTTON_W, BUTTON_H, 14, 14);

        gc.setFill(hovered ? Color.web("#0b1020") : Color.web("#e8e8f0"));
        gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(label, x + BUTTON_W / 2.0, y + 30);
    }

    private void drawArrowButtons(GraphicsContext gc) {
        drawArrowButton(gc, ARROW_LEFT_CX, ARROW_CY, true, leftArrowHovered);
        drawArrowButton(gc, ARROW_RIGHT_CX, ARROW_CY, false, rightArrowHovered);
    }

    private void drawArrowButton(GraphicsContext gc, double cx, double cy,
                                 boolean left, boolean hovered) {
        gc.setFill(hovered ? Color.web("#f4c542") : Color.web("#141d33", 0.88));
        gc.fillOval(cx - ARROW_R, cy - ARROW_R, ARROW_R * 2, ARROW_R * 2);
        gc.setStroke(hovered ? Color.web("#ffe89a") : Color.web("#34405f"));
        gc.setLineWidth(2);
        gc.strokeOval(cx - ARROW_R, cy - ARROW_R, ARROW_R * 2, ARROW_R * 2);

        gc.setFill(hovered ? Color.web("#0b1020") : Color.web("#f4c542"));
        double half = 8;
        double depth = 6;
        if (left) {
            gc.fillPolygon(new double[]{cx + depth, cx - depth, cx + depth},
                    new double[]{cy - half, cy, cy + half}, 3);
        } else {
            gc.fillPolygon(new double[]{cx - depth, cx + depth, cx - depth},
                    new double[]{cy - half, cy, cy + half}, 3);
        }
    }

    @Override
    public void onKeyPressed(KeyEvent event) {
        KeyCode code = event.getCode();
        if (code == KeyCode.LEFT || code == KeyCode.A) {
            selected = Math.floorMod(selected - 1, HeroData.ALL.size());
        } else if (code == KeyCode.RIGHT || code == KeyCode.D) {
            selected = Math.floorMod(selected + 1, HeroData.ALL.size());
        } else if (code == KeyCode.UP || code == KeyCode.W) {
            selected = Math.floorMod(selected - COLS, HeroData.ALL.size());
        } else if (code == KeyCode.DOWN || code == KeyCode.S) {
            selected = Math.floorMod(selected + COLS, HeroData.ALL.size());
        } else if (code == KeyCode.ENTER || code == KeyCode.SPACE) {
            confirm();
        } else if (code == KeyCode.ESCAPE || code == KeyCode.BACK_SPACE) {
            back();
        }
    }

    @Override
    public void onMouseMoved(MouseEvent event) {
        int card = cardAt(event.getX(), event.getY());
        if (card >= 0) {
            selected = card;
        }
        backHovered = inside(event.getX(), event.getY(), BACK_X, BACK_Y, BUTTON_W, BUTTON_H);
        confirmHovered = inside(event.getX(), event.getY(), CONFIRM_X, BACK_Y, BUTTON_W, BUTTON_H);
        leftArrowHovered = inCircle(event.getX(), event.getY(), ARROW_LEFT_CX, ARROW_CY, ARROW_R + 4);
        rightArrowHovered = inCircle(event.getX(), event.getY(), ARROW_RIGHT_CX, ARROW_CY, ARROW_R + 4);
    }

    @Override
    public void onMouseClicked(MouseEvent event) {
        if (inCircle(event.getX(), event.getY(), ARROW_LEFT_CX, ARROW_CY, ARROW_R + 4)) {
            selected = Math.floorMod(selected - 1, HeroData.ALL.size());
            bus.fire(new SoundRequestEvent("ui_click", false));
            return;
        }
        if (inCircle(event.getX(), event.getY(), ARROW_RIGHT_CX, ARROW_CY, ARROW_R + 4)) {
            selected = Math.floorMod(selected + 1, HeroData.ALL.size());
            bus.fire(new SoundRequestEvent("ui_click", false));
            return;
        }
        int card = cardAt(event.getX(), event.getY());
        if (card >= 0) {
            selected = card;
            confirm();
            return;
        }
        if (inside(event.getX(), event.getY(), BACK_X, BACK_Y, BUTTON_W, BUTTON_H)) {
            back();
            return;
        }
        if (inside(event.getX(), event.getY(), CONFIRM_X, BACK_Y, BUTTON_W, BUTTON_H)) {
            confirm();
        }
    }

    private int cardAt(double x, double y) {
        int col = (int) ((x - START_X) / (CARD_WIDTH + CARD_GAP_X));
        if (col < 0 || col >= COLS) {
            return -1;
        }
        double cellX = START_X + col * (CARD_WIDTH + CARD_GAP_X);
        if (x < cellX || x > cellX + CARD_WIDTH) {
            return -1;
        }
        for (int row = 0; row < ROWS; row++) {
            double cellY = CARD_Y + row * (CARD_HEIGHT + CARD_GAP_Y);
            if (y >= cellY && y <= cellY + CARD_HEIGHT) {
                int index = row * COLS + col;
                return index < HeroData.ALL.size() ? index : -1;
            }
        }
        return -1;
    }

    private boolean inside(double x, double y, double rx, double ry, double rw, double rh) {
        return x >= rx && x <= rx + rw && y >= ry && y <= ry + rh;
    }

    private boolean inCircle(double x, double y, double cx, double cy, double r) {
        double dx = x - cx;
        double dy = y - cy;
        return dx * dx + dy * dy <= r * r;
    }

    private void confirm() {
        HeroData hero = HeroData.ALL.get(selected);
        session.startNewGame(hero);
        bus.fire(new SoundRequestEvent("ui_click", false));
        bus.fire(new ScreenChangeEvent(getName(), "SwapSelect", true));
    }

    private void back() {
        bus.fire(new SoundRequestEvent("ui_click", false));
        bus.fire(new ScreenChangeEvent(getName(), "MainMenu", true));
    }

    private static List<String> wrap(String text, Font font, double maxWidth) {
        List<String> lines = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        for (String word : text.split(" ")) {
            String candidate = current.length() == 0 ? word : current + " " + word;
            Text measure = new Text(candidate);
            measure.setFont(font);
            if (measure.getLayoutBounds().getWidth() > maxWidth && current.length() > 0) {
                lines.add(current.toString());
                current = new StringBuilder(word);
            } else {
                current = new StringBuilder(candidate);
            }
        }
        if (current.length() > 0) {
            lines.add(current.toString());
        }
        return lines;
    }
}
