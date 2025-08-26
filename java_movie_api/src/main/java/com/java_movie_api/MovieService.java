package com.java_movie_api;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;

import io.github.cdimascio.dotenv.Dotenv;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MovieService {
    private static final Dotenv dotenv = Dotenv.load();
    private static final String API_KEY = dotenv.get("API_KEY");

    private final OkHttpClient client = new OkHttpClient();
    private final Gson gson = new Gson();

    private Favorite favorite = new Favorite();

    public Movie getMovieAPI(String movieName) throws IOException {

        Request request = new Request.Builder()
                .url("http://www.omdbapi.com/?t=" + movieName + "&apikey=" + API_KEY)
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("API error" + response.code());
            }

            String json = response.body().string();
            Movie movie = gson.fromJson(json, Movie.class);

            return movie;

        }
    }

    public void addToFav(Movie movie) {

        favorite.addFavoriteMovie(movie);
        System.out.println("Movie " + movie.getTitle() + " added to favorites");

    }

    public Favorite getFavoriteMovies() {
        return favorite;
    }
}
