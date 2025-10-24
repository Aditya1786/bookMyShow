package com.aditya.bookMyShow.model.screen;

import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.model.show.Show;
import com.aditya.bookMyShow.model.theatre.Theatre;
import jakarta.persistence.*;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "screen")
public class Screen {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @OneToMany(mappedBy = "screen", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Seat> seat;

  @ManyToOne
  @JoinColumn(name = "theatre_id")
  private Theatre theatre;

  @OneToMany(mappedBy = "screen", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Show> shows;
}
