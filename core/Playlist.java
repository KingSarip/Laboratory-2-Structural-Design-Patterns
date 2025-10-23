package core;

import java.util.ArrayList;
import java.util.List;

public class Playlist implements MediaSource {
    private final String name;
    private final List<MediaSource> items = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void add(MediaSource source) {
        items.add(source);
    }

    @Override
    public void open() {
        System.out.println("Opening playlist: " + name);
    }

    @Override
    public void decode() {
        System.out.println("Preparing playlist items...");
    }

    @Override
    public void play(Renderer renderer) {
        for (MediaSource source : items) {
            source.play(renderer);
        }
    }

    @Override
    public String getName() {
        return name;
    }
}
