package core.decorators;

import core.MediaSource;
import core.Renderer;

public class EqualizerDecorator extends MediaSourceDecorator {
    private final String preset;

    public EqualizerDecorator(MediaSource source, String preset) {
        super(source);
        this.preset = preset;
    }

    @Override
    public void play(Renderer renderer) {
        super.play(renderer);
        System.out.println("Applying equalizer preset: " + preset);
    }
}
