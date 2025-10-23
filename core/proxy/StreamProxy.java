package core.proxy;

import core.MediaSource;
import core.Renderer;
import java.util.HashMap;
import java.util.Map;

public class StreamProxy implements MediaSource {
    private final MediaSource remoteSource;
    private static final Map<String, String> cache = new HashMap<>();

    public StreamProxy(MediaSource remoteSource) {
        this.remoteSource = remoteSource;
    }

    @Override
    public void open() {
        String key = remoteSource.getName();

        if (cache.containsKey(key)) {
            System.out.println("[Proxy] Serving from cache: " + key);
        } else {
            System.out.println("[Proxy] Cache miss, fetching stream...");
            remoteSource.open();
            cache.put(key, "cached");
        }
    }

    @Override
    public void decode() {
        remoteSource.decode();
    }

    @Override
    public void play(Renderer renderer) {
        remoteSource.play(renderer);
    }

    @Override
    public String getName() {
        return remoteSource.getName();
    }
}
