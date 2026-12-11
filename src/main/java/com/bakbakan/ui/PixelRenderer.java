package com.bakbakan.ui;

import com.bakbakan.util.GameConfig;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.WritableImage;

/**
 * Renders every screen into a low-resolution buffer and then upscales it with
 * nearest-neighbour sampling, keeping the classic pixel-art look while the
 * rest of the game keeps drawing in the normal 1280x720 coordinate space.
 */
public final class PixelRenderer {

    private final Canvas buffer;
    private final GraphicsContext lowRes;
    private final WritableImage snapshot;

    public PixelRenderer() {
        int width = (int) Math.ceil(GameConfig.WIDTH / GameConfig.PIXEL_SCALE);
        int height = (int) Math.ceil(GameConfig.HEIGHT / GameConfig.PIXEL_SCALE);
        this.buffer = new Canvas(width, height);
        this.lowRes = buffer.getGraphicsContext2D();
        this.snapshot = new WritableImage(width, height);
    }

    public GraphicsContext begin() {
        lowRes.setTransform(1, 0, 0, 1, 0, 0);
        lowRes.clearRect(0, 0, buffer.getWidth(), buffer.getHeight());
        lowRes.setImageSmoothing(false);
        lowRes.scale(1.0 / GameConfig.PIXEL_SCALE, 1.0 / GameConfig.PIXEL_SCALE);
        return lowRes;
    }

    public void end(GraphicsContext target) {
        buffer.snapshot(null, snapshot);
        target.save();
        target.setImageSmoothing(false);
        target.drawImage(snapshot, 0, 0, GameConfig.WIDTH, GameConfig.HEIGHT);
        target.restore();
    }
}
