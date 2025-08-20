package com.java_movie_api;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        MovieService movieService = new MovieService();

        System.out.println("Plase type the movie/serie you're looking for");
        String movie = scanner.nextLine();

        String result = movieService.getMovieAPI(movie);

        System.out.println(result);
        
    }
}