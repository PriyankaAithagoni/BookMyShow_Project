package service;

import java.util.List;

import model.*;
import util.*;
import exception.SeatNotAvailableException;

public class TheatreService {

    public void addTheatre(String name, String location) throws Exception {
        if (name == null || name.trim().isEmpty()) throw new Exception("Theatre name cannot be empty.");
        if (location == null || location.trim().isEmpty()) throw new Exception("Theatre location cannot be empty.");

        Theatre theatre = new Theatre(IdGenerator.generateTheatreId(), name, location);
        DataStore.theatres.add(theatre);
    }

    public void createShow(Theatre theatre, Movie movie, String showTime, int seats) throws Exception {
        if (showTime == null || showTime.trim().isEmpty()) throw new Exception("Show time cannot be empty.");
        if (seats <= 0) throw new Exception("Total seats must be greater than zero.");

        Show show = new Show(IdGenerator.generateShowId(), movie, theatre, showTime, seats);
        theatre.addShow(show);
    }
}
