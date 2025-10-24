package com.aditya.bookMyShow.model.seat;

import com.aditya.bookMyShow.model.screen.Screen;
import jakarta.persistence.Entity;

@Entity
public class ReclinerSeat extends Seat {

  public ReclinerSeat() {
    super();
  }

  public ReclinerSeat(int price, Screen screen) {
    super(null, SeatType.RECLINER, price, screen, SeatStatus.AVAILABLE);
  }
}
