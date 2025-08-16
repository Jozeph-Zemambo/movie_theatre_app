import java.util.List;

public class Movie {
    private String name;
    private Durations duration;
    private List<Showtime> showtimes = null;

    // Constructor
    public Movie(String name, Durations duration, List<Showtime> showtimes) {
        this.name = name;
        this.duration = duration;
        this.showtimes = showtimes;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Durations getDuration() {
        return duration;
    }

    public void setDuration(Durations duration) {
        this.duration = duration;
    }

    public List<Showtime> getShowtimes() {
        return showtimes;
    }

    public void setShowtimes(List<Showtime> showtimes) {
        this.showtimes = showtimes;
    }
}
