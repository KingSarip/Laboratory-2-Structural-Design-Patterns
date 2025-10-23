package core.decorators;

import core.MediaSource;
import core.Renderer;

public class SubtitleDecorator extends MediaSourceDecorator {
    private final String subtitleFile;

    public SubtitleDecorator(MediaSource source, String subtitleFile) {
        super(source);
        this.subtitleFile = subtitleFile;
    }

    @Override
    public void play(Renderer renderer) {
        super.play(renderer);
        System.out.println("Applying subtitle file: " + subtitleFile);
    }
}
