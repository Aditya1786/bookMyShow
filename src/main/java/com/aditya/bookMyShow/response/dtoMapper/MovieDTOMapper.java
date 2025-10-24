package com.aditya.bookMyShow.response.dtoMapper;

import com.aditya.bookMyShow.model.movie.Movie;
import com.aditya.bookMyShow.response.dto.MovieDTO;

public class MovieDTOMapper {
    public static MovieDTO toMovieDTO(Movie movie) {
        return new MovieDTO(
                movie.getId(),
                movie.getTitle(),
                movie.getDuration()
        );
    }
}
