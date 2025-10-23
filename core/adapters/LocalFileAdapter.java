package core.adapters;

import core.MediaSource;
import core.Renderer;

public class LocalFileAdapter implements MediaSource {
    private final String filename;

    public LocalFileAdapter(String filename) {
        this.filename = filename;
    }

    @Override
    public void open() {
        System.out.println("Opening local file: " + filename);
    }

    @Override
    public void decode() {
        System.out.println("Decoding local audio data...");
    }

    @Override
    public void play(Renderer renderer) {
        renderer.render(filename);
        System.out.println("Playing local media: " + filename);
    }

    @Override
    public String getName() {
        return filename;
    }
}
