package service;

import model.*;
import util.*;

public class MovieService {

    public void addMovie(String title, String genre, int duration) throws Exception {
        if (title == null || title.trim().isEmpty()) throw new Exception("Movie title cannot be empty.");
        if (genre == null || genre.trim().isEmpty()) throw new Exception("Genre cannot be empty.");
        if (duration <= 0) throw new Exception("Duration must be a positive number.");

        Movie movie = new Movie(IdGenerator.generateMovieId(), title, genre, duration);
        DataStore.movies.add(movie);
    }
}
