package com.aditya.bookMyShow.model.seat;

import com.aditya.bookMyShow.model.screen.Screen;
import jakarta.persistence.Entity;

@Entity
public class RegularSeat extends Seat {

  public RegularSeat() {
    super();
  }

  public RegularSeat(int price, Screen screen) {
    super(null, SeatType.REGULAR, price, screen, SeatStatus.AVAILABLE);
  }
}
