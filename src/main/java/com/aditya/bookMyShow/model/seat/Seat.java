package com.aditya.bookMyShow.model.seat;

import com.aditya.bookMyShow.model.screen.Screen;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "seat")
public abstract class Seat {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Enumerated(EnumType.STRING)
  private SeatType seatType;

  private int price;

  @ManyToOne
  @JoinColumn(name = "screen_id")
  private Screen screen;

  @Enumerated(EnumType.STRING)
  private SeatStatus status;
}
