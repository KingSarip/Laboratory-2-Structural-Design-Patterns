package core;

public class SoftwareRenderer implements Renderer {
    @Override
    public void render(String mediaName) {
        System.out.println("Rendering " + mediaName + " using software renderer.");
    }
}
