# Modular Media Streaming Suite  
### Laboratory 2: Structural Design Patterns

## Overview 
This project refactors a legacy media player into a **Modular Media Streaming Suite** using **structural design patterns**.  
It demonstrates flexible architecture with dynamic plugins, multiple media sources, composite playlists, and runtime renderer switching.

## Features
- Play media from:
  - Local files  
  - HLS streams  
  - Remote API sources
- Add runtime plugins:
  - Subtitles  
  - Watermark  
  - Audio Equalizer
- Composite playlists (nested media lists)
- Renderer switching between Hardware and Software
- Proxy caching for remote streams

## Technologies
- **Language:** Java  
- **IDE:** Visual Studio Code  
- **JDK:** 17+

## Folder Structure
media-suite/
media-suite/
├── docs/
│   └── lab_2.docx
├── Main.java
├── core/
│   ├── MediaPlayer.java
│   ├── MediaSource.java
│   ├── Renderer.java
│   ├── HardwareRenderer.java
│   ├── SoftwareRenderer.java
│   ├── Playlist.java
│   ├── adapters/
│   │   ├── LocalFileAdapter.java
│   │   ├── HLSStreamAdapter.java
│   │   └── RemoteAPIAdapter.java
│   ├── decorators/
│   │   ├── SubtitleDecorator.java
│   │   ├── WatermarkDecorator.java
│   │   └── EqualizerDecorator.java
│   └── proxy/
│       └── ProxyMediaSource.java
├── legacy/
│   └── LegacyMediaPlayer.java
└── README.md
## How to Run
**Using Visual Studio Code**
1. Open the folder `media-suite` in VS Code.  
2. Make sure Java is installed (JDK 17 or higher).  
3. Open `Main.java`.  
4. Right-click → **Run Java**.

---

## Sample Output
<details>
<summary>Click to view sample console output</summary>

===== MODULAR MEDIA STREAMING SUITE =====

--- Playing decorated local file ---
Opening source: song.mp3
Opening local file: song.mp3
Decoding local audio data...
Rendering song.mp3 using hardware renderer.
Playing local media: song.mp3
Applying subtitle file: subs.srt
Applying watermark: Demo Mode
Applying equalizer preset: Pop

--- Playing full playlist ---
Opening source: MyPlaylist
Opening playlist: MyPlaylist
Preparing playlist items...
Rendering song.mp3 using hardware renderer.
Playing local media: song.mp3
Applying subtitle file: subs.srt
Applying watermark: Demo Mode
Applying equalizer preset: Pop
Rendering https://example.com/video.m3u8 using hardware renderer.
Playing HLS stream now...
Rendering https://api.music.com/track?id=123 using hardware renderer.
Playing remote media now...

--- Playing cached remote stream ---
Opening source: https://api.music.com/track?id=123
[Proxy] Cache miss, fetching stream...
Fetching remote API data from: https://api.music.com/track?id=123
Parsing and decoding remote media...
Rendering https://api.music.com/track?id=123 using hardware renderer.
Playing remote media now...
Opening source: https://api.music.com/track?id=123
[Proxy] Serving from cache: https://api.music.com/track?id=123
Parsing and decoding remote media...
Rendering https://api.music.com/track?id=123 using hardware renderer.
Playing remote media now...

--- Switching to Software Renderer ---
Renderer switched at runtime!

--- Playing again with software renderer ---
Opening source: song.mp3
Opening local file: song.mp3
Decoding local audio data...
Rendering song.mp3 using software renderer.
Playing local media: song.mp3

yaml
Copy code
</details>

## Documentation
Full design documentation can be found in the [`/docs/lab_2.docx`](./docs/lab_2.docx) file.



## Submitted by
- **Name:** King Abdul Rahman B. Sarip  
- **Section:** BSIT - 3C