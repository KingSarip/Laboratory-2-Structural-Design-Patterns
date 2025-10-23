package core;

public interface MediaSource {
    void open();
    void decode();
    void play(Renderer renderer);
    String getName();
}
