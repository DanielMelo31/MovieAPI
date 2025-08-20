package com.java_movie_api;

import java.util.List;

public class Movie {
    private String imdbID;
    private String Title;
    private String Year;
    private String Type;
    private String Director;
    private String Genre;
    private List<Rating> Ratings;

    // Getters & setters

    public String getImbID() {
        return imdbID;
    }

    public void setImbID(String imdbID) {
        this.imdbID = imdbID;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        this.Title = title;
    }

    public String getYear() {
        return Year;
    }

    public void setYear(String year) {
        this.Year = year;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public String getDirector() {
        return Director;
    }

    public void setDirector(String director) {
        this.Director = director;
    }

    public String getGenre() {
        return Genre;
    }

    public void setGenre(String genre) {
        this.Genre = genre;
    }

    public List<Rating> geRatings() {
        return Ratings;
    }

    public void setRatings(List<Rating> ratings) {
        Ratings = ratings;
    }

    @Override
    public String toString() {
        return Type + "{" +

                "title='" + Title + '\'' +
                ", year=" + Year +
                ", director='" + Director + '\'' +
                ", genre='" + Genre + '\'' +
                ", ratings" + Ratings +
                '}';
    }

}
