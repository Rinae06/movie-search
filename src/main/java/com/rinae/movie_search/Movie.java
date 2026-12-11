package com.rinae.movie_search;

public record Movie(
    String Title,
    String Year,
    String Rated,
    String Released,
    String Runtime,
    String Genre,
    String Director,
    String Actors,
    String Plot,
    String Poster,
    String imdbRating
) {}