package com.aditya.bookMyShow.service;

import com.aditya.bookMyShow.model.movie.Movie;
import com.aditya.bookMyShow.model.screen.Screen;
import com.aditya.bookMyShow.model.seat.ReclinerSeat;
import com.aditya.bookMyShow.model.seat.RegularSeat;
import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.model.show.Show;
import com.aditya.bookMyShow.model.theatre.Theatre;
import com.aditya.bookMyShow.repository.*;
import com.aditya.bookMyShow.requests.MovieShowAddRequest;
import com.aditya.bookMyShow.response.dto.ShowDTO;
import com.aditya.bookMyShow.response.dtoMapper.ShowDTOMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TheatreService {
    private final TheatreRepository theatreRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;


    public TheatreService(TheatreRepository theatreRepository,
                          ScreenRepository screenRepository,
                          SeatRepository seatRepository,
                          ShowRepository showRepository,
                          MovieRepository movieRepository) {
        this.theatreRepository = theatreRepository;
        this.screenRepository = screenRepository;
        this.seatRepository = seatRepository;
        this.movieRepository = movieRepository;
        this.showRepository = showRepository;
    }



    @Transactional
    public Theatre addTheatre(String name) {
        Theatre theatre = new Theatre(null, name,null);
        theatre.setScreen(initialiseScreens(theatre));
        theatreRepository.save(theatre);
        return theatre;
    }

    public List<Theatre> getAll() {
        return theatreRepository.findAll();
    }

    @Transactional
    public List<ShowDTO> addShowsForMovie(MovieShowAddRequest movieShowAddRequest) {
        Movie movie = new Movie(null, movieShowAddRequest.getMovieTitle(), movieShowAddRequest.getDuration());
        movieRepository.save(movie);

        Theatre theatre = theatreRepository.findById(movieShowAddRequest.getTheatreId())
                .orElseThrow(() -> new NoSuchElementException("Theatre not found"));

        Screen screen = screenRepository.findById(movieShowAddRequest.getScreenId())
                .orElseThrow(() -> new NoSuchElementException("Screen not found"));

        List<Show> shows = new ArrayList<>();
        LocalTime startTime = LocalTime.of(movieShowAddRequest.getStartHour(), 0);

        for (int i = 0; i < movieShowAddRequest.getNumberOfShows(); i++) {
            LocalTime endTime = startTime.plusMinutes(movie.getDuration());
            Show show = new Show(null, startTime, endTime, movie, theatre, screen);
            shows.add(show);
            showRepository.save(show);
            startTime = endTime;
        }
        screen.getShows().clear();
        screen.getShows().addAll(shows);
        screenRepository.save(screen);
        return shows.stream().map(ShowDTOMapper::toShowDTO).toList();
    }

    public Theatre getTheatreById(String theatreId) {
        return theatreRepository.findById(theatreId)
                .orElseThrow(() -> new NoSuchElementException("Theatre not found"));
    }


    private List<Screen> initialiseScreens(Theatre theatre){
        List<Screen> screens = new ArrayList<>();
        for(int i=0;i<=10;i++) {
            Screen screen = new Screen(null,null,theatre, null);
            screen.setSeat(initialiseSeats(screen));
            screens.add(screen);
            screenRepository.save(screen);
        }
        return screens;
    }

    private List<Seat> initialiseSeats(Screen screen) {
        List<Seat> seats = new ArrayList<>();
        // 50 Regular
        for (int i = 0; i < 50; i++) {
            Seat seat = new RegularSeat(150,screen);
            seats.add(seat);
            seatRepository.save(seat);
        }
        // 10 Recliner
        for (int i = 0; i < 10; i++) {
            Seat seat = new ReclinerSeat(250,screen);
            seats.add(seat);
            seatRepository.save(seat);
        }
        return seats;
    }
}
