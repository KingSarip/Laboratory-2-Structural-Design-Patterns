package legacy;
public class LegacyMediaPlayer {

    private boolean useHardwareRenderer = false;

    public void playLocalFile(String filePath) {
        System.out.println("Opening local file: " + filePath);
        System.out.println("Decoding audio data...");
        System.out.println("Rendering media using " + (useHardwareRenderer ? "hardware" : "software") + " renderer.");
        System.out.println("Playing local media now...");
    }

    public void playHLSStream(String url) {
        System.out.println("Connecting to HLS stream: " + url);
        System.out.println("Buffering stream...");
        System.out.println("Decoding stream...");
        System.out.println("Rendering media using " + (useHardwareRenderer ? "hardware" : "software") + " renderer.");
        System.out.println("Playing HLS stream now...");
    }

    public void playRemoteAPI(String apiUrl) {
        System.out.println("Fetching remote API data from: " + apiUrl);
        System.out.println("Parsing response...");
        System.out.println("Downloading temporary file...");
        System.out.println("Decoding...");
        System.out.println("Rendering using " + (useHardwareRenderer ? "hardware" : "software") + " renderer.");
        System.out.println("Playing remote media now...");
    }

    public void enableHardwareRenderer(boolean enable) {
        this.useHardwareRenderer = enable;
        System.out.println("Hardware renderer set to: " + enable);
    }

    public void applySubtitle(String subtitleFile) {
        System.out.println("Applying subtitle file: " + subtitleFile);
    }

    public void applyWatermark(String text) {
        System.out.println("Applying watermark: " + text);
    }

    public void applyEqualizer(String preset) {
        System.out.println("Applying equalizer preset: " + preset);
    }

    public void createPlaylist(String[] items) {
        System.out.println("Creating playlist:");
        for (String item : items) {
            System.out.println(" - " + item);
        }
    }
    
    public static void main(String[] args) {
        LegacyMediaPlayer player = new LegacyMediaPlayer();
        player.enableHardwareRenderer(true);

        player.playLocalFile("song.mp3");
        player.playHLSStream("https://example.com/video.m3u8");
        player.playRemoteAPI("https://api.music.com/track?id=123");

        player.applySubtitle("subs.srt");
        player.applyWatermark("Demo Mode");
        player.applyEqualizer("Pop");

        player.createPlaylist(new String[] {"song1.mp3", "song2.mp3", "https://stream.com/live.m3u8"});
    }
}
