package com.aditya.bookMyShow.requests;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieShowAddRequest {
    private String movieTitle;
    private String screenId;
    private String theatreId;
    private int duration;
    private int numberOfShows;
    private int startHour;

}
