package model;

import java.util.ArrayList;
import java.util.List;

public class Theatre {
    private String theatreId;
    private String name;
    private String location;
    private List<Show> shows;

    public Theatre(String theatreId, String name, String location) {
        this.theatreId = theatreId;
        this.name = name;
        this.location = location;
        this.shows = new ArrayList<>();
    }

    public String getTheatreId() { return theatreId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public List<Show> getShows() { return shows; }

    public void addShow(Show show) { shows.add(show); }

    @Override
    public String toString() {
        return "Theatre ID: " + theatreId + ", Name: " + name + ", Location: " + location;
    }
}
