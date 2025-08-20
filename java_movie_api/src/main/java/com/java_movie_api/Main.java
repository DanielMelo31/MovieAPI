package com.java_movie_api;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Movie movie = new Movie();
        Scanner scanner = new Scanner(System.in);

        MovieService movieService = new MovieService();

        System.out.println("Plase type the movie/serie you're looking for");
        String movieName = scanner.nextLine();

        Movie result = movieService.getMovieAPI(movieName);

        System.out.println(result);
    }
}