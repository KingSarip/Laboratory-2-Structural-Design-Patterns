package core;

public class MediaPlayer {
    private Renderer renderer;

    public MediaPlayer(Renderer renderer) {
        this.renderer = renderer;
    }

    public void setRenderer(Renderer renderer) {
        this.renderer = renderer;
        System.out.println("Renderer switched at runtime!");
    }

    public void play(MediaSource source) {
        System.out.println("Opening source: " + source.getName());
        source.open();
        source.decode();
        source.play(renderer);
    }
}
