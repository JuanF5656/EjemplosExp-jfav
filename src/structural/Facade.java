package structural;

public class Facade {
    static class Amplifier {
        public void on() { System.out.println("Amplifier on"); }
        public void setVolume(int level)
        { System.out.println("Amplifier volume set to " + level); }
    }

    static class Projector {
        public void on() { System.out.println("Projector on"); }
        public void wideScreenMode()
        { System.out.println("Projector in widescreen mode"); }
    }

    static class DvdPlayer {
        public void on() { System.out.println("DVD Player on"); }
        public void play(String movie)
        { System.out.println("Playing movie: " + movie); }
    }

    static class Lights {
        public void dim(int level)
        { System.out.println("Lights dimmed to " + level + "%"); }
    }

    // Facade
    static class HomeTheaterFacade {
        private final Amplifier amp;
        private final Projector projector;
        private final DvdPlayer dvd;
        private final Lights lights;

        public HomeTheaterFacade(Amplifier amp, Projector projector, DvdPlayer dvd, Lights lights) {
            this.amp = amp;
            this.projector = projector;
            this.dvd = dvd;
            this.lights = lights;
        }

        public void watchMovie(String movie) {
            System.out.println("--- Getting ready to watch a movie ---");
            lights.dim(10);
            projector.on();
            projector.wideScreenMode();
            amp.on();
            amp.setVolume(15);
            dvd.on();
            dvd.play(movie);
        }
    }

    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
                new Amplifier(), new Projector(), new DvdPlayer(), new Lights());

        // one simple call instead of 6 manual calls
        homeTheater.watchMovie("Inception");
    }
}
