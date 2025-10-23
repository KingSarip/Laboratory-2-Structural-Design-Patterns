package core.adapters;

import core.MediaSource;
import core.Renderer;

public class RemoteAPIAdapter implements MediaSource {
    private final String apiUrl;

    public RemoteAPIAdapter(String apiUrl) {
        this.apiUrl = apiUrl;
    }

    @Override
    public void open() {
        System.out.println("Fetching remote API data from: " + apiUrl);
    }

    @Override
    public void decode() {
        System.out.println("Parsing and decoding remote media...");
    }

    @Override
    public void play(Renderer renderer) {
        renderer.render(apiUrl);
        System.out.println("Playing remote media now...");
    }

    @Override
    public String getName() {
        return apiUrl;
    }
}
