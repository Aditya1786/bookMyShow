package com.aditya.bookMyShow.model.booking;

import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.model.show.Show;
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
@Table(name = "booking")
public class Booking {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @OneToMany(cascade = CascadeType.ALL)
  @JoinColumn(name = "booking_id")
  List<Seat> bookedSeats;

  @ManyToOne
  @JoinColumn(name = "show_id")
  private Show show;

  @Enumerated(EnumType.STRING)
  private BookingStatus status;

  private int amount;
}
