package core;

public class HardwareRenderer implements Renderer {
    @Override
    public void render(String mediaName) {
        System.out.println("Rendering " + mediaName + " using hardware renderer.");
    }
}
