package com.aditya.bookMyShow.response.dto;

import java.time.LocalTime;

public record ShowDTO(
        String id,
        LocalTime startTime,
        LocalTime endTime,
        String theatreId,
        String screenId,
        String movieId
) {
}
