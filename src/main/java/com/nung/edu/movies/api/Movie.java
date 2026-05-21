package com.nung.edu.movies.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Movie {
    private int id;
    private String title;
    private String director;

    public Movie() {}

    public Movie(int id, String title, String director) {
        this.id = id;
        this.title = title;
        this.director = director;
    }

    @JsonProperty
    public int getId() { return id; }

    @JsonProperty
    public String getTitle() { return title; }

    @JsonProperty
    public String getDirector() { return director; }
}