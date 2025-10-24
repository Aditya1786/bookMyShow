package com.aditya.bookMyShow.model.show;

import com.aditya.bookMyShow.model.movie.Movie;
import com.aditya.bookMyShow.model.screen.Screen;
import com.aditya.bookMyShow.model.theatre.Theatre;
import jakarta.persistence.*;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "shows")
public class Show {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  private LocalTime startTime;
  private LocalTime endTime;

  @ManyToOne
  @JoinColumn(name = "movie_id")
  private Movie movie;

  @ManyToOne
  @JoinColumn(name = "theatre_id")
  private Theatre theatre;

  @ManyToOne
  @JoinColumn(name = "screen_id")
  private Screen screen;
}
