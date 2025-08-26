package com.java_movie_api;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        MovieService movieService = new MovieService();

        int result;

        do {
            System.out.println("===== MOVIE API MENU =====");
            System.out.println("1. Search movie/series");
            System.out.println("2. Show favorites");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            result = scanner.nextInt();
            scanner.nextLine(); // clean buffer

            switch (result) {
                case 1:
                    int favOption;
                    do {
                        System.out
                                .println("Please type the movie/series you're looking for (or type 'exit' to return):");
                        String movieName = scanner.nextLine();

                        if (movieName.equalsIgnoreCase("exit")) {
                            break;
                        }

                        Movie movieResult = movieService.getMovieAPI(movieName);

                        if (movieResult != null) {
                            System.out.println(movieResult);

                            do {
                                System.out.println("What do you want to do?");
                                System.out.println("1. Add to favorites");
                                System.out.println("2. Search another movie");
                                System.out.println("0. Back to main menu");

                                favOption = scanner.nextInt();
                                scanner.nextLine(); 

                                switch (favOption) {
                                    case 1:
                                        movieService.addToFav(movieResult);
                                        System.out.println("Movie added to favorites!");
                                        break;

                                    case 2:
                                        System.out.println("Searching another movie...");
                                        break;

                                    case 0:
                                        System.out.println("Returning to main menu...");
                                        break;

                                    default:
                                        System.out.println("Invalid option, try again.");
                                        break;
                                }

                                if (favOption == 2)
                                    break;

                            } while (favOption != 0);

                            if (favOption == 0)
                                break;

                        } else {
                            System.out.println("Movie not found.");
                        }
                    } while (true);
                    break;

                case 2:
                    Favorite favorites = movieService.getFavoriteMovies();

                    if (favorites.getFavoriteMovies().isEmpty()) {
                        System.out.println("No favorites added yet.");
                    } else {
                        favorites.getFavoriteMovies().forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option, please try again.");
                    break;
            }
        } while (result != 3);

        scanner.close();
    }
}
