package core.decorators;

import core.MediaSource;
import core.Renderer;

public abstract class MediaSourceDecorator implements MediaSource {
    protected MediaSource wrappedSource;

    public MediaSourceDecorator(MediaSource source) {
        this.wrappedSource = source;
    }

    @Override
    public void open() {
        wrappedSource.open();
    }

    @Override
    public void decode() {
        wrappedSource.decode();
    }

    @Override
    public void play(Renderer renderer) {
        wrappedSource.play(renderer);
    }

    @Override
    public String getName() {
        return wrappedSource.getName();
    }
}
