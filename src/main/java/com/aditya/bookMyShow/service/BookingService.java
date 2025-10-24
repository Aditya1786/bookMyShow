package com.aditya.bookMyShow.service;

import com.aditya.bookMyShow.model.booking.Booking;
import com.aditya.bookMyShow.model.booking.BookingStatus;
import com.aditya.bookMyShow.model.screen.Screen;
import com.aditya.bookMyShow.model.seat.ReclinerSeat;
import com.aditya.bookMyShow.model.seat.RegularSeat;
import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.model.seat.SeatStatus;
import com.aditya.bookMyShow.model.show.Show;
import com.aditya.bookMyShow.model.theatre.Theatre;
import com.aditya.bookMyShow.payment.PaymentFactory;
import com.aditya.bookMyShow.payment.acknowledgement.PaymentAcknowledgement;
import com.aditya.bookMyShow.payment.strategy.PaymentStrategy;
import com.aditya.bookMyShow.repository.*;
import com.aditya.bookMyShow.requests.ConfirmBookingRequest;
import com.aditya.bookMyShow.response.dto.BookingDTO;
import com.aditya.bookMyShow.response.dto.ConfirmBookingDTO;
import com.aditya.bookMyShow.response.dtoMapper.BookingDTOMapper;
import jakarta.transaction.Transactional;
import org.hibernate.ResourceClosedException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final TheatreRepository theatreRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final ShowRepository showRepository;

    public BookingService(BookingRepository bookingRepository, TheatreRepository theatreRepository, ScreenRepository screenRepository, SeatRepository seatRepository, ShowRepository showRepository) {
        this.bookingRepository = bookingRepository;
        this.theatreRepository = theatreRepository;
        this.screenRepository = screenRepository;
        this.seatRepository = seatRepository;
        this.showRepository = showRepository;
    }

    @Transactional
    public Booking createBooking(List<String> seatIds, String showId){
        // validate
        List<Seat> seats = new ArrayList<>();
        int amount = 0;
        for(String seatId: seatIds){
            Seat seat = seatRepository.findById(seatId)
                    .orElseThrow(() -> new NoSuchElementException("Seat not found with id: " + seatId));
            if(!seat.getStatus().equals(SeatStatus.AVAILABLE)){
                throw new ResourceClosedException("Seat is already booked");
            }
            seat.setStatus(SeatStatus.LOCKED);
            seatRepository.save(seat);
            amount += seat.getPrice();
            seats.add(seat);
        }
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new NoSuchElementException("Show not Found"));

        // create

        Booking booking = new Booking(
                null,
                seats,
                show,
                BookingStatus.CREATED,
                amount
        );
        bookingRepository.save(booking);
        return booking;
    }

    public ConfirmBookingDTO confirmBooking(ConfirmBookingRequest confirmBookingRequest){
        Booking booking = bookingRepository.findById(confirmBookingRequest.getBookingId())
                .orElseThrow(() -> new NoSuchElementException("Booking Not Found"));

        PaymentStrategy paymentStrategy = PaymentFactory.getPaymentStrategy(confirmBookingRequest.getPaymentType());
        PaymentAcknowledgement paymentAcknowledgement = paymentStrategy.pay(booking);
        List<Seat> bookedSeats = booking.getBookedSeats();
        for(Seat seat: bookedSeats){
            seat.setStatus(SeatStatus.BOOKED);
            seatRepository.save(seat);
        }
        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);
        return BookingDTOMapper.toConfirmBookingDTO(booking, paymentAcknowledgement);
    }




}
