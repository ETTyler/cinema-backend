package com.cognizant.bookingService.service;

import com.cognizant.bookingService.dto.BookingRequestDTO;
import com.cognizant.bookingService.dto.ConcessionOrderDTO;
import com.cognizant.bookingService.dto.PaymentRequestDTO;
import com.cognizant.bookingService.dto.SeatRequestDTO;
import com.cognizant.bookingService.entity.*;
import com.cognizant.bookingService.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class BookingService {
    private final BookingRepository bookingRepository;
    private final MovieClientService movieClientService;
    private final PaymentClientService paymentClientService;
    private final UserRepository userRepository;
    private final TicketTypeRepository ticketTypeRepository;
    private final ConcessionRepository concessionRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final ConcessionOrderRepository concessionOrderRepository;

    public BookingService(BookingRepository bookingRepository, MovieClientService movieClientService, PaymentClientService paymentClientService,
                          UserRepository userRepository, TicketTypeRepository ticketTypeRepository,
                          ConcessionRepository concessionRepository, BookingSeatRepository bookingSeatRepository,
                          ConcessionOrderRepository concessionOrderRepository) {
        this.bookingRepository = bookingRepository;
        this.movieClientService = movieClientService;
        this.paymentClientService = paymentClientService;
        this.userRepository = userRepository;
        this.ticketTypeRepository = ticketTypeRepository;
        this.concessionRepository = concessionRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.concessionOrderRepository = concessionOrderRepository;
    }

    public Booking createBooking(BookingRequestDTO bookingRequest) {
        Booking booking = new Booking();

        User user = userRepository.findById(bookingRequest.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        booking.setUser(user);
        booking.setShowtimeId(bookingRequest.getShowtimeId());
        booking.setBookingTime(LocalDateTime.now());

        booking = bookingRepository.save(booking);
        final Integer bookingId = booking.getBookingId();

        // Create booking seats
        List<BookingSeat> bookingSeats = new ArrayList<>();
        for (SeatRequestDTO seatRequest : bookingRequest.getSeats()) {
            BookingSeat bookingSeat = new BookingSeat();
            BookingSeatId bookingSeatId = new BookingSeatId();
            bookingSeatId.setSeatId(seatRequest.getSeatId());
            bookingSeatId.setBookingId(bookingId);

            TicketType ticketType = ticketTypeRepository.findById(seatRequest.getTicketTypeId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket type not found"));

            bookingSeat.setId(bookingSeatId);
            bookingSeat.setTicketType(ticketType);
            bookingSeat.setBooking(booking);
            bookingSeats.add(bookingSeat);
            // Save each booking seat to the database
            bookingSeatRepository.save(bookingSeat);
        }
        booking.setBookingSeats(bookingSeats);

        // Create concession orders
        List<ConcessionOrder> concessionOrders = new ArrayList<>();
        if (bookingRequest.getConcessionOrders() != null && !bookingRequest.getConcessionOrders().isEmpty()) {
            for (ConcessionOrderDTO orderRequest : bookingRequest.getConcessionOrders()) {
                ConcessionOrder order = new ConcessionOrder();
                Concession concession = concessionRepository.findById(orderRequest.getConcessionId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Concession not found"));

                order.setConcession(concession);
                order.setQuantity(orderRequest.getQuantity());
                order.setBooking(booking);
                concessionOrders.add(order);
                // Save each concession order to the database
                concessionOrderRepository.save(order);
            }
        }
        booking.setConcessionOrders(concessionOrders);

        calculateTotalPrice(booking);

        Booking savedBooking = bookingRepository.save(booking);

        // Update seat status in movie service
        for (BookingSeat seat : savedBooking.getBookingSeats()) {
            movieClientService.addSeatBooking(savedBooking.getShowtimeId(), seat.getSeatId());
        }

        // Create payment request
        paymentClientService.createPayment(savedBooking.getBookingId(),
                savedBooking.getTotalPrice(), bookingRequest.getPaymentMethod());
        return savedBooking;
    }

    private void calculateTotalPrice(Booking booking) {
        BigDecimal totalPrice = BigDecimal.ZERO;

        // Calculate total price for booking seats
        for (BookingSeat seat : booking.getBookingSeats()) {
            BigDecimal seatPrice = seat.getTicketType().getPrice();
            totalPrice = totalPrice.add(seatPrice);
        }

        // Calculate total price for concession orders
        for (ConcessionOrder order : booking.getConcessionOrders()) {
            BigDecimal concessionPrice = order.getConcession().getPrice();
            totalPrice = totalPrice.add(concessionPrice.multiply(BigDecimal.valueOf(order.getQuantity())));
        }

        booking.setTotalPrice(totalPrice);
    }
}