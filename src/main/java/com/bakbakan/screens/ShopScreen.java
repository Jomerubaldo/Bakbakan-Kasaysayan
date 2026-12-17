package com.bakbakan.screens;

import com.bakbakan.assets.AssetManager;
import com.bakbakan.assets.SpriteProvider;
import com.bakbakan.entities.GameSession;
import com.bakbakan.entities.HeroData;
import com.bakbakan.entities.PlayerProfile;
import com.bakbakan.entities.Skin;
import com.bakbakan.entities.SkinCatalog;
import com.bakbakan.entities.SkinSlot;
import com.bakbakan.events.GameEventBus;
import com.bakbakan.events.ScreenChangeEvent;
import com.bakbakan.events.SoundRequestEvent;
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
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import java.util.List;

public class ShopScreen implements Screen {

    private static final int HERO_COLS = 6;
    private static final double HERO_X = 44;
    private static final double HERO_Y = 74;
    private static final double HERO_W = 190;
    private static final double HERO_H = 28;
    private static final double HERO_GAP_X = 12;
    private static final double HERO_GAP_Y = 6;
    private static final double SLOT_X = 448;
    private static final double SLOT_Y = 152;
    private static final double SLOT_W = 250;
    private static final double SLOT_H = 48;
    private static final double SLOT_GAP = 12;
    private static final double CARD_X = 448;
    private static final double CARD_Y = 214;
    private static final double CARD_W = 250;
    private static final double CARD_H = 250;
    private static final double CARD_GAP = 12;
    private static final double PREVIEW_X = 40;
    private static final double PREVIEW_Y = 152;
    private static final double PREVIEW_W = 384;
    private static final double PREVIEW_H = 468;
    private static final double ACTION_X = 980;
    private static final double ACTION_Y = 500;
    private static final double ACTION_W = 244;
    private static final double ACTION_H = 56;

    private static final Color NAVY = Color.web("#0c1424");
    private static final Color PANEL = Color.web("#172138");
    private static final Color PANEL_HI = Color.web("#22304e");
    private static final Color GOLD = Color.web("#f4c542");
    private static final Color GOLD_SOFT = Color.web("#8a6a22");
    private static final Color CREAM = Color.web("#f4ecd8");
    private static final Color DIM = Color.web("#8f9ab8");
    private static final Color GREEN = Color.web("#4cd97b");
    private static final Color RED = Color.web("#ff6b6b");

    private final GameEventBus bus;
    private final GameSession session;
    private final SpriteProvider sprites;
    private final StackPane root;
    private final Canvas canvas;
    private final PixelRenderer pixels = new PixelRenderer();
    private final PlayerProfile profile = PlayerProfile.get();

    private int heroIndex;
    private int slotIndex;
    private int skinIndex;
    private double toastTimer;
    private String toast = "";
    private Color toastColor = GOLD;
    private double elapsed;

    public ShopScreen(GameEventBus bus, GameSession session, AssetManager assets) {
        this.bus = bus;
        this.session = session;
        this.sprites = new SpriteProvider(assets);
        this.canvas = new Canvas(GameConfig.WIDTH, GameConfig.HEIGHT);
        this.root = new StackPane(canvas);
        this.root.setStyle("-fx-background-color: #0c1424;");
    }

    @Override
    public StackPane getRoot() {
        return root;
    }

    @Override
    public String getName() {
        return "Shop";
    }

    @Override
    public void onShow() {
        HeroData selectedHero = session.getSelectedHero();
        heroIndex = Math.max(0, HeroData.ALL.indexOf(selectedHero));
        slotIndex = 0;
        skinIndex = 0;
        toastTimer = 0;
        toast = "";
        elapsed = 0;
        syncPreview();
        bus.fire(new SoundRequestEvent("menu", true));
        render();
    }

    @Override
    public void onHide() {
        profile.clearPreview();
    }

    @Override
    public void update(double dt) {
        elapsed += dt;
        if (toastTimer > 0) {
            toastTimer = Math.max(0, toastTimer - dt);
        }
    }

    @Override
    public void render() {
        GraphicsContext out = canvas.getGraphicsContext2D();
        GraphicsContext gc = pixels.begin();

        drawBackground(gc);
        drawHeader(gc);
        drawHeroTabs(gc);
        drawSlotTabs(gc);
        drawPreview(gc);
        drawCards(gc);
        drawInfo(gc);
        drawHints(gc);

        pixels.end(out);
    }

    private void drawBackground(GraphicsContext gc) {
        gc.setFill(NAVY);
        gc.fillRect(0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
        gc.setFill(Color.web("#101a2e"));
        for (int i = 0; i < 10; i++) {
            double y = 120 + i * 60;
            gc.fillRect(0, y, GameConfig.WIDTH, 30);
        }
        gc.setFill(Color.web("#f4c542", 0.05));
        gc.fillOval(120, 60, 420, 420);
        gc.setFill(Color.web("#4a7fd0", 0.05));
        gc.fillOval(780, 220, 520, 520);

        gc.setStroke(GOLD_SOFT);
        gc.setLineWidth(2);
        gc.strokeRect(20, 14, GameConfig.WIDTH - 40, GameConfig.HEIGHT - 28);
        gc.setStroke(Color.web("#f4c542", 0.18));
        gc.setLineWidth(1);
        gc.strokeRect(26, 20, GameConfig.WIDTH - 52, GameConfig.HEIGHT - 40);
    }

    private void drawHeader(GraphicsContext gc) {
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setFill(GOLD);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 34));
        gc.fillText("SKIN SHOP", 44, 56);

        gc.setFill(DIM);
        gc.setFont(Font.font("Consolas", FontWeight.NORMAL, 14));
        gc.fillText("Skins belong to one hero. Coins are shared by all.", 250, 55);

        double coinX = 1218;
        gc.setFill(Color.web("#3a2a08"));
        gc.fillRect(coinX - 168, 30, 168, 38);
        gc.setStroke(GOLD);
        gc.setLineWidth(2);
        gc.strokeRect(coinX - 168, 30, 168, 38);
        gc.setFill(Color.web("#f4c542"));
        gc.fillOval(coinX - 152, 36, 26, 26);
        gc.setFill(Color.web("#8a5a12"));
        gc.fillOval(coinX - 146, 42, 14, 14);
        gc.setFill(CREAM);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 20));
        gc.fillText("x " + profile.getCoins(), coinX - 116, 58);

        if (toastTimer > 0 && !toast.isBlank()) {
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFill(toastColor);
            gc.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
            gc.fillText(toast, GameConfig.WIDTH / 2.0, 150);
        }
    }

    private void drawHeroTabs(GraphicsContext gc) {
        Font base = Font.font("Consolas", FontWeight.BOLD, 13);
        for (int i = 0; i < HeroData.ALL.size(); i++) {
            int col = i % HERO_COLS;
            int row = i / HERO_COLS;
            double x = HERO_X + col * (HERO_W + HERO_GAP_X);
            double y = HERO_Y + row * (HERO_H + HERO_GAP_Y);
            boolean active = i == heroIndex;
            panel(gc, x, y, HERO_W, HERO_H,
                    active ? PANEL_HI : PANEL,
                    active ? GOLD : Color.web("#2c3a58"));
            String name = HeroData.ALL.get(i).name();
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFill(active ? GOLD : DIM);
            gc.setFont(TextFit.fit(base, name, HERO_W - 16, 9));
            gc.fillText(name, x + HERO_W / 2.0, y + 19, HERO_W - 16);
        }
    }

    private void drawSlotTabs(GraphicsContext gc) {
        SkinSlot[] slots = SkinSlot.values();
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 17));
        for (int i = 0; i < slots.length; i++) {
            double x = SLOT_X + i * (SLOT_W + SLOT_GAP);
            boolean active = i == slotIndex;
            panel(gc, x, SLOT_Y, SLOT_W, SLOT_H,
                    active ? Color.web("#3a2c10") : PANEL,
                    active ? GOLD : Color.web("#2c3a58"));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFill(active ? GOLD : DIM);
            gc.fillText(slots[i].label().toUpperCase(), x + SLOT_W / 2.0, SLOT_Y + 31);
        }
    }

    private void drawPreview(GraphicsContext gc) {
        panel(gc, PREVIEW_X, PREVIEW_Y, PREVIEW_W, PREVIEW_H, PANEL,
                Color.web("#2c3a58"));
        gc.setFill(Color.web("#0e1728"));
        gc.fillRect(PREVIEW_X + 10, PREVIEW_Y + 10, PREVIEW_W - 20, PREVIEW_H - 20);

        gc.setTextAlign(TextAlignment.LEFT);
        gc.setFill(GOLD);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 14));
        gc.fillText("PREVIEW", PREVIEW_X + 20, PREVIEW_Y + 32);

        HeroData hero = currentHero();
        double cx = PREVIEW_X + PREVIEW_W / 2.0;
        double feetY = PREVIEW_Y + 356;
        double haloCenterY = feetY - 150;

        double innerX = PREVIEW_X + 10;
        double innerY = PREVIEW_Y + 10;
        double innerW = PREVIEW_W - 20;
        double innerH = PREVIEW_H - 20;

        gc.save();
        gc.beginPath();
        gc.rect(innerX, innerY, innerW, innerH);
        gc.clip();

        gc.setFill(Color.web("#1a2740", 0.55));
        gc.fillOval(cx - 145, haloCenterY - 145, 290, 290);

        gc.setFill(Color.web("#07101f", 0.7));
        gc.fillOval(cx - 80, feetY - 9, 160, 26);
        gc.setStroke(Color.web("#f4c542", 0.28));
        gc.setLineWidth(2);
        gc.strokeOval(cx - 80, feetY - 9, 160, 26);

        sprites.renderPortrait(gc, hero, cx, feetY, 1.7, true);
        gc.restore();

        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(CREAM);
        gc.setFont(TextFit.fit(Font.font("Consolas", FontWeight.BOLD, 22),
                hero.name(), PREVIEW_W - 40, 14));
        gc.fillText(hero.name(), cx, PREVIEW_Y + 420, PREVIEW_W - 40);

        gc.setFill(DIM);
        gc.setFont(TextFit.fit(Font.font("Consolas", FontWeight.NORMAL, 13),
                "Weapon: " + hero.weapon(), PREVIEW_W - 40, 10));
        gc.fillText("Weapon: " + hero.weapon(), cx, PREVIEW_Y + 442, PREVIEW_W - 40);
    }

    private void drawCards(GraphicsContext gc) {
        List<Skin> skins = currentSkins();
        for (int i = 0; i < skins.size(); i++) {
            Skin skin = skins.get(i);
            double x = CARD_X + i * (CARD_W + CARD_GAP);
            boolean selected = i == skinIndex;
            boolean equipped = profile.isEquipped(skin);
            boolean owned = profile.isOwned(skin);

            Color border = selected ? GOLD
                    : equipped ? GREEN : Color.web("#2c3a58");
            panel(gc, x, CARD_Y, CARD_W, CARD_H,
                    selected ? PANEL_HI : PANEL, border);
            if (selected) {
                gc.setStroke(Color.web("#f4c542", 0.35));
                gc.setLineWidth(2);
                gc.strokeRect(x - 5, CARD_Y - 5, CARD_W + 10, CARD_H + 10);
            }

            gc.setTextAlign(TextAlignment.LEFT);
            gc.setFill(CREAM);
            gc.setFont(TextFit.fit(Font.font("Consolas", FontWeight.BOLD, 16),
                    skin.name(), CARD_W - 28, 11));
            gc.fillText(skin.name(), x + 14, CARD_Y + 32, CARD_W - 28);

            gc.setFill(DIM);
            gc.setFont(Font.font("Consolas", FontWeight.NORMAL, 12));
            gc.fillText(skin.slot().label() + " skin", x + 14, CARD_Y + 54);

            swatch(gc, x + 14, CARD_Y + 72, skin.colorA());
            swatch(gc, x + 54, CARD_Y + 72, skin.colorB());
            swatch(gc, x + 94, CARD_Y + 72, skin.colorC());

            gc.setFont(Font.font("Consolas", FontWeight.BOLD, 13));
            if (equipped) {
                gc.setFill(GREEN);
                gc.fillText("EQUIPPED", x + 14, CARD_Y + 150);
            } else if (owned) {
                gc.setFill(Color.web("#9fc6ff"));
                gc.fillText("OWNED", x + 14, CARD_Y + 150);
            } else {
                gc.setFill(profile.canAfford(skin) ? GOLD : RED);
                gc.fillText("PRICE", x + 14, CARD_Y + 150);
            }

            double stripY = CARD_Y + 172;
            gc.setFill(equipped ? Color.web("#1c3a28")
                    : owned ? Color.web("#1c2a44")
                    : profile.canAfford(skin) ? Color.web("#3a2c10")
                    : Color.web("#3a1620"));
            gc.fillRect(x + 12, stripY, CARD_W - 24, 58);
            gc.setStroke(border);
            gc.setLineWidth(1);
            gc.strokeRect(x + 12, stripY, CARD_W - 24, 58);

            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFont(Font.font("Consolas", FontWeight.BOLD, 17));
            if (equipped) {
                gc.setFill(GREEN);
                gc.fillText("WEARING", x + CARD_W / 2.0, stripY + 36);
            } else if (owned) {
                gc.setFill(Color.web("#9fc6ff"));
                gc.fillText("PRESS ENTER TO EQUIP",
                        x + CARD_W / 2.0, stripY + 36);
            } else {
                gc.setFill(profile.canAfford(skin) ? GOLD : RED);
                gc.fillText("BUY  " + skin.cost() + " COINS",
                        x + CARD_W / 2.0, stripY + 36);
            }
        }
    }

    private void drawInfo(GraphicsContext gc) {
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setFill(GOLD);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 14));
        gc.fillText("CURRENT LOOK", CARD_X, CARD_Y + CARD_H + 30);

        HeroData hero = currentHero();
        SkinSlot[] slots = SkinSlot.values();
        gc.setFont(Font.font("Consolas", FontWeight.NORMAL, 13));
        for (int i = 0; i < slots.length; i++) {
            Skin skin = profile.equipped(hero.id(), slots[i]);
            gc.setFill(DIM);
            gc.fillText(slots[i].label() + ":", CARD_X, CARD_Y + CARD_H + 54 + i * 20);
            gc.setFill(CREAM);
            gc.fillText(skin == null ? "-" : skin.name(),
                    CARD_X + 92, CARD_Y + CARD_H + 54 + i * 20);
        }

        Skin selected = currentSkin();
        String label;
        Color fill;
        Color text;
        if (selected == null) {
            label = "-";
            fill = PANEL;
            text = DIM;
        } else if (profile.isEquipped(selected)) {
            label = "EQUIPPED";
            fill = Color.web("#1c3a28");
            text = GREEN;
        } else if (profile.isOwned(selected)) {
            label = "EQUIP";
            fill = Color.web("#1c2a44");
            text = Color.web("#9fc6ff");
        } else if (profile.canAfford(selected)) {
            label = "BUY  " + selected.cost() + " COINS";
            fill = Color.web("#3a2c10");
            text = GOLD;
        } else {
            label = "NEED " + selected.cost() + " COINS";
            fill = Color.web("#3a1620");
            text = RED;
        }

        panel(gc, ACTION_X, ACTION_Y, ACTION_W, ACTION_H, fill,
                text == GREEN ? GREEN : text == RED ? RED : GOLD);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(text);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
        gc.fillText(label, ACTION_X + ACTION_W / 2.0, ACTION_Y + 36);
    }

    private void drawHints(GraphicsContext gc) {
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(DIM);
        gc.setFont(Font.font("Consolas", FontWeight.NORMAL, 13));
        gc.fillText("UP/DOWN hero   Q/E or 1-3 slot   LEFT/RIGHT skin   "
                        + "ENTER buy/equip   ESC back",
                GameConfig.WIDTH / 2.0, 690);

        double blink = 0.55 + 0.45 * Math.sin(elapsed * 3.5);
        gc.setFill(Color.web("#f4c542", blink));
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 11));
        gc.fillText("COINS ARE EARNED BY CLEARING ROUNDS AND DEFEATING THE BOSS",
                GameConfig.WIDTH / 2.0, 668);
    }

    private void panel(GraphicsContext gc, double x, double y, double w, double h,
                       Color fill, Color border) {
        gc.setFill(fill);
        gc.fillRect(x, y, w, h);
        gc.setStroke(border);
        gc.setLineWidth(2);
        gc.strokeRect(x, y, w, h);
    }

    private void swatch(GraphicsContext gc, double x, double y, String color) {
        gc.setFill(Color.web(color));
        gc.fillRect(x, y, 32, 32);
        gc.setStroke(Color.web("#0a0f1e"));
        gc.setLineWidth(2);
        gc.strokeRect(x, y, 32, 32);
    }

    private HeroData currentHero() {
        return HeroData.ALL.get(Math.floorMod(heroIndex, HeroData.ALL.size()));
    }

    private List<Skin> currentSkins() {
        return SkinCatalog.skinsFor(currentHero().id(),
                SkinSlot.values()[slotIndex]);
    }

    private Skin currentSkin() {
        List<Skin> skins = currentSkins();
        if (skins.isEmpty()) {
            return null;
        }
        return skins.get(Math.floorMod(skinIndex, skins.size()));
    }

    private void syncPreview() {
        profile.clearPreview();
        Skin skin = currentSkin();
        if (skin != null) {
            profile.setPreview(currentHero().id(),
                    SkinSlot.values()[slotIndex], skin.id());
        }
    }

    private void moveHero(int delta) {
        heroIndex = Math.floorMod(heroIndex + delta, HeroData.ALL.size());
        skinIndex = 0;
        syncPreview();
        bus.fire(new SoundRequestEvent("ui_click", false));
    }

    private void moveSlot(int delta) {
        slotIndex = Math.floorMod(slotIndex + delta, SkinSlot.values().length);
        skinIndex = 0;
        syncPreview();
        bus.fire(new SoundRequestEvent("ui_click", false));
    }

    private void moveSkin(int delta) {
        int count = currentSkins().size();
        if (count == 0) {
            return;
        }
        skinIndex = Math.floorMod(skinIndex + delta, count);
        syncPreview();
        bus.fire(new SoundRequestEvent("ui_click", false));
    }

    private void activateSelected() {
        Skin skin = currentSkin();
        if (skin == null) {
            return;
        }
        if (profile.isEquipped(skin)) {
            showToast("Already equipped", DIM);
            return;
        }
        if (profile.isOwned(skin)) {
            profile.equip(skin);
            showToast("Equipped " + skin.name(), GREEN);
            bus.fire(new SoundRequestEvent("ui_click", false));
            syncPreview();
            return;
        }
        if (!profile.canAfford(skin)) {
            showToast("Not enough coins - need " + skin.cost(), RED);
            bus.fire(new SoundRequestEvent("ui_click", false));
            return;
        }
        if (profile.buy(skin)) {
            profile.equip(skin);
            showToast("Bought and equipped " + skin.name(), GOLD);
            bus.fire(new SoundRequestEvent("coin", false));
            syncPreview();
        }
    }

    private void showToast(String message, Color color) {
        toast = message;
        toastColor = color;
        toastTimer = 2.2;
    }

    @Override
    public void onKeyPressed(KeyEvent event) {
        KeyCode code = event.getCode();
        if (code == KeyCode.UP || code == KeyCode.W) {
            moveHero(-1);
        } else if (code == KeyCode.DOWN || code == KeyCode.S) {
            moveHero(1);
        } else if (code == KeyCode.LEFT || code == KeyCode.A) {
            moveSkin(-1);
        } else if (code == KeyCode.RIGHT || code == KeyCode.D) {
            moveSkin(1);
        } else if (code == KeyCode.Q) {
            moveSlot(-1);
        } else if (code == KeyCode.E) {
            moveSlot(1);
        } else if (code == KeyCode.DIGIT1) {
            setSlot(0);
        } else if (code == KeyCode.DIGIT2) {
            setSlot(1);
        } else if (code == KeyCode.DIGIT3) {
            setSlot(2);
        } else if (code == KeyCode.ENTER || code == KeyCode.SPACE) {
            activateSelected();
        } else if (code == KeyCode.ESCAPE) {
            goBack();
        }
    }

    private void setSlot(int index) {
        if (index < 0 || index >= SkinSlot.values().length) {
            return;
        }
        slotIndex = index;
        skinIndex = 0;
        syncPreview();
        bus.fire(new SoundRequestEvent("ui_click", false));
    }

    @Override
    public void onMouseClicked(MouseEvent event) {
        int hero = heroAt(event.getX(), event.getY());
        if (hero >= 0) {
            if (hero != heroIndex) {
                heroIndex = hero;
                skinIndex = 0;
                syncPreview();
                bus.fire(new SoundRequestEvent("ui_click", false));
            }
            return;
        }
        int slot = slotAt(event.getX(), event.getY());
        if (slot >= 0) {
            setSlot(slot);
            return;
        }
        int card = cardAt(event.getX(), event.getY());
        if (card >= 0) {
            if (card == skinIndex) {
                activateSelected();
            } else {
                skinIndex = card;
                syncPreview();
                bus.fire(new SoundRequestEvent("ui_click", false));
            }
            return;
        }
        if (event.getX() >= ACTION_X && event.getX() <= ACTION_X + ACTION_W
                && event.getY() >= ACTION_Y && event.getY() <= ACTION_Y + ACTION_H) {
            activateSelected();
        }
    }

    private int heroAt(double x, double y) {
        int col = (int) ((x - HERO_X) / (HERO_W + HERO_GAP_X));
        if (col < 0 || col >= HERO_COLS) {
            return -1;
        }
        double bx = HERO_X + col * (HERO_W + HERO_GAP_X);
        if (x < bx || x > bx + HERO_W) {
            return -1;
        }
        int row = (int) ((y - HERO_Y) / (HERO_H + HERO_GAP_Y));
        if (row < 0) {
            return -1;
        }
        double by = HERO_Y + row * (HERO_H + HERO_GAP_Y);
        if (y < by || y > by + HERO_H) {
            return -1;
        }
        int index = row * HERO_COLS + col;
        return index < HeroData.ALL.size() ? index : -1;
    }

    private int slotAt(double x, double y) {
        if (y < SLOT_Y || y > SLOT_Y + SLOT_H) {
            return -1;
        }
        for (int i = 0; i < SkinSlot.values().length; i++) {
            double bx = SLOT_X + i * (SLOT_W + SLOT_GAP);
            if (x >= bx && x <= bx + SLOT_W) {
                return i;
            }
        }
        return -1;
    }

    private int cardAt(double x, double y) {
        if (y < CARD_Y || y > CARD_Y + CARD_H) {
            return -1;
        }
        int count = currentSkins().size();
        for (int i = 0; i < count; i++) {
            double bx = CARD_X + i * (CARD_W + CARD_GAP);
            if (x >= bx && x <= bx + CARD_W) {
                return i;
            }
        }
        return -1;
    }

    private void goBack() {
        bus.fire(new SoundRequestEvent("ui_click", false));
        bus.fire(new ScreenChangeEvent(getName(), "MainMenu", true));
    }
}
