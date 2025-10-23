package core.decorators;

import core.MediaSource;
import core.Renderer;

public class WatermarkDecorator extends MediaSourceDecorator {
    private final String watermarkText;

    public WatermarkDecorator(MediaSource source, String watermarkText) {
        super(source);
        this.watermarkText = watermarkText;
    }

    @Override
    public void play(Renderer renderer) {
        super.play(renderer);
        System.out.println("Applying watermark: " + watermarkText);
    }
}

