package com.java_movie_api;

import java.util.ArrayList;
import java.util.List;

public class Favorite {
    private List<Movie> favoriteMovies = new ArrayList<>();

    public List<Movie> getFavoriteMovies() {
        return favoriteMovies;
    }

    public void addFavoriteMovie(Movie movie) {
        favoriteMovies.add(movie);
    }
}
