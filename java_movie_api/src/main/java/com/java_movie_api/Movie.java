package com.java_movie_api;

public class Movie {
    private String imdbID;
    private String title;
    private int year;
    private String realeased;
    private String director;
    private String genre;

    // Getters & setters

    public String getImbID() {
        return imdbID;
    }

    public void setImbID(String imdbID){
        this.imdbID = imdbID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getRealeased() {
        return realeased;
    }

    public void setRealeased(String realeased) {
        this.realeased = realeased;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

}
