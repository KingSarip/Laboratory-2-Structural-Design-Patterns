package core.adapters;

import core.MediaSource;
import core.Renderer;

public class HLSStreamAdapter implements MediaSource {
    private final String url;

    public HLSStreamAdapter(String url) {
        this.url = url;
    }

    @Override
    public void open() {
        System.out.println("Connecting to HLS stream: " + url);
    }

    @Override
    public void decode() {
        System.out.println("Buffering and decoding HLS stream...");
    }

    @Override
    public void play(Renderer renderer) {
        renderer.render(url);
        System.out.println("Playing HLS stream now...");
    }

    @Override
    public String getName() {
        return url;
    }
}
