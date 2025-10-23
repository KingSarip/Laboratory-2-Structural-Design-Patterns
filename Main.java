import core.*;
import core.adapters.*;
import core.decorators.*;
import core.proxy.*;

public class Main {
    public static void main(String[] args) {
        Renderer hardware = new HardwareRenderer();
        MediaPlayer player = new MediaPlayer(hardware);

        System.out.println("===== MODULAR MEDIA STREAMING SUITE =====");

        MediaSource local = new LocalFileAdapter("song.mp3");
        MediaSource hls = new HLSStreamAdapter("https://wow.com/video.m3u8");
        MediaSource remote = new RemoteAPIAdapter("https://api.music.com/track?id=123");

        MediaSource decoratedLocal = new SubtitleDecorator(local, "subs.srt");
        decoratedLocal = new WatermarkDecorator(decoratedLocal, "Demo Mode");
        decoratedLocal = new EqualizerDecorator(decoratedLocal, "Pop");

        Playlist playlist = new Playlist("MyPlaylist");
        playlist.add(decoratedLocal);
        playlist.add(hls);
        playlist.add(remote);

        MediaSource cachedRemote = new StreamProxy(remote);

        System.out.println("\n--- Playing decorated local file ---");
        player.play(decoratedLocal);

        System.out.println("\n--- Playing full playlist ---");
        player.play(playlist);

        System.out.println("\n--- Playing cached remote stream ---");
        player.play(cachedRemote); 
        player.play(cachedRemote);

        System.out.println("\n--- Switching to Software Renderer ---");
        player.setRenderer(new SoftwareRenderer());

        System.out.println("\n--- Playing again with software renderer ---");
        player.play(local);
    }
}
