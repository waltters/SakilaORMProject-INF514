package com.sakila.controllers;

import com.sakila.data.FilmData;
import com.sakila.models.Film;
import java.sql.Connection;
import java.util.List;

public final class FilmController {

    private final FilmData filmData;

    public FilmController(Connection connection) {
        this.filmData = new FilmData(connection);
    }

    public boolean createFilm(String title, String description, int releaseYear, int languageId,
                              int rentalDuration, double rentalRate, int length, double replacementCost, String rating) {
        if (title == null || title.isBlank()) {
            return false;
        }
        Film film = new Film();
        film.setTitle(title.toUpperCase());
        film.setDescription(description);
        film.setReleaseYear(releaseYear);
        film.setLanguageId(languageId);
        film.setRentalDuration(rentalDuration);
        film.setRentalRate(rentalRate);
        film.setLength(length);
        film.setReplacementCost(replacementCost);
        film.setRating(rating);
        return filmData.post(film);
    }

    public boolean updateFilmRate(int filmId, double newRate) {
        Film film = filmData.get(filmId);
        if (film == null || newRate <= 0) {
            return false;
        }
        film.setRentalRate(newRate);
        return filmData.put(film);
    }

    public boolean deleteFilm(int filmId) {
        return filmData.delete(filmId);
    }

    public Film findById(int id) {
        return filmData.get(id);
    }

    public List<Film> getAllFilms() {
        return filmData.get();
    }

    public List<Film> searchByTitle(String title) {
        return filmData.get("title", title);
    }
}
