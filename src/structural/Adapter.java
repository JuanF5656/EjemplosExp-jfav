package structural;

public class Adapter {
    // Target interface the client expects
    interface MediaPlayer {
        void play(String fileName);
    }

    // Incompatible existing class (the "adaptee")
    static class AdvancedMp4Player {
        public void playMp4(String fileName) {
            System.out.println("Playing MP4 file: " + fileName);
        }
    }

    // Adapter bridges the two
    static class MediaAdapter implements MediaPlayer {
        private final AdvancedMp4Player advancedPlayer;

        public MediaAdapter() {
            this.advancedPlayer = new AdvancedMp4Player();
        }

        @Override
        public void play(String fileName) {
            // Translates the call into the method the adaptee actually understands
            advancedPlayer.playMp4(fileName);
        }
    }

    static class AudioPlayer implements MediaPlayer {
        @Override
        public void play(String fileName) {
            if (fileName.endsWith(".mp3")) {
                System.out.println("Playing MP3 file: " + fileName);
            } else if (fileName.endsWith(".mp4")) {
                MediaAdapter adapter = new MediaAdapter();
                adapter.play(fileName);
            } else {
                System.out.println("Unsupported format: " + fileName);
            }
        }

        public static void main(String[] args) {
            AudioPlayer player = new AudioPlayer();
            player.play("song.mp3");
            player.play("movie.mp4");
        }
    }
}
