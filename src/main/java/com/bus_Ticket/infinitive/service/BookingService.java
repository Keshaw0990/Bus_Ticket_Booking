package com.bus_Ticket.infinitive.service;
import com.bus_Ticket.infinitive.dto.BookingRequestDto;
import com.bus_Ticket.infinitive.dto.BookingResponseDto;
import com.bus_Ticket.infinitive.entity.Booking;
import com.bus_Ticket.infinitive.entity.Stop;
import com.bus_Ticket.infinitive.entity.Trip;
import com.bus_Ticket.infinitive.entity.User;
import com.bus_Ticket.infinitive.repo.BookingRepository;
import com.bus_Ticket.infinitive.repo.StopRepository;
import com.bus_Ticket.infinitive.repo.TripRepository;
import com.bus_Ticket.infinitive.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StopRepository stopRepository;

    @Autowired
    private FareService fareService;

    // ✅ Create Booking
    public BookingResponseDto createBooking(BookingRequestDto dto) {

        Trip trip = tripRepository.findById(dto.getTripId())
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Stop boardingStop = stopRepository.findById(dto.getBoardingStopId())
                .orElseThrow(() -> new RuntimeException("Boarding stop not found"));

        Stop droppingStop = stopRepository.findById(dto.getDroppingStopId())
                .orElseThrow(() -> new RuntimeException("Dropping stop not found"));

        // ✅ Calculate dynamic departure time for boarding stop
        LocalTime tripDepartureTime = trip.getDepartureTime();

        // Example: assume each stop takes 5 minutes from previous stop
        int minutesPerStop = 5;

        LocalTime boardingStopTime = tripDepartureTime.plusMinutes(
                minutesPerStop * (boardingStop.getSequenceNumber() - 1)
        );

        LocalTime droppingStopTime = tripDepartureTime.plusMinutes(
                minutesPerStop * (droppingStop.getSequenceNumber() - 1)
        );

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime boardingDateTime = LocalDateTime.of(now.toLocalDate(), boardingStopTime);

        if (now.isAfter(boardingDateTime)) {
            throw new RuntimeException("Booking failed: The bus has already departed from the boarding stop.");
        }

        Booking booking = new Booking();
        booking.setTrip(trip);
        booking.setUser(user);
        booking.setBoardingStop(boardingStop);
        booking.setDroppingStop(droppingStop);
        booking.setSeatNumber(dto.getSeatNumber());

        // ✅ Calculate fare
        Double fare = fareService.calculateFare(
                trip.getRoute().getId(),
                boardingStop,
                droppingStop,
                trip.getRoute()
        ).getFare();
        booking.setFare(fare);

        // ✅ Payment Status
        booking.setPaymentStatus(dto.getPaymentStatus() != null ?
                Booking.PaymentStatus.valueOf(dto.getPaymentStatus()) :
                Booking.PaymentStatus.PENDING);

        // ✅ Booking Status
        booking.setBookingStatus(Booking.BookingStatus.CONFIRMED);

        Booking savedBooking = bookingRepository.save(booking);

        // ✅ Map response including dynamic times
        BookingResponseDto responseDto = mapToResponseDto(savedBooking);
        responseDto.setDepartureTime(boardingStopTime);
        responseDto.setArrivalTime(droppingStopTime);

        return responseDto;
    }

    // ✅ Get All Bookings
    public List<BookingResponseDto> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    // ✅ Get Booking By Id
    public BookingResponseDto getBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        BookingResponseDto dto = mapToResponseDto(booking);

        // Calculate dynamic times for response
        LocalTime tripDepartureTime = booking.getTrip().getDepartureTime();
        int minutesPerStop = 5;

        dto.setDepartureTime(tripDepartureTime.plusMinutes(
                minutesPerStop * (booking.getBoardingStop().getSequenceNumber() - 1)
        ));

        dto.setArrivalTime(tripDepartureTime.plusMinutes(
                minutesPerStop * (booking.getDroppingStop().getSequenceNumber() - 1)
        ));

        return dto;
    }

    // ✅ Cancel Booking
    public BookingResponseDto cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setBookingStatus(Booking.BookingStatus.CANCELLED);
        bookingRepository.save(booking);
        return mapToResponseDto(booking);
    }

    // ✅ Map Booking entity to BookingResponseDto
    private BookingResponseDto mapToResponseDto(Booking booking) {
        BookingResponseDto dto = new BookingResponseDto();
        dto.setBookingId(booking.getId());
        dto.setUserId(booking.getUser().getId());
        dto.setUserName(booking.getUser().getFullName());
        dto.setTripId(booking.getTrip().getId());
        dto.setRouteName(booking.getTrip().getRoute().getRouteName());
        dto.setBusNumber(booking.getTrip().getBus().getBusNumber());
        dto.setBoardingStopId(booking.getBoardingStop().getId());
        dto.setBoardingStopName(booking.getBoardingStop().getStopName());
        dto.setDroppingStopId(booking.getDroppingStop().getId());
        dto.setDroppingStopName(booking.getDroppingStop().getStopName());
        dto.setSeatNumber(booking.getSeatNumber());
        dto.setFare(booking.getFare());
        dto.setPaymentStatus(booking.getPaymentStatus().name());
        dto.setBookingStatus(booking.getBookingStatus().name());
        dto.setBookedAt(booking.getBookedAt());
        return dto;
    }
}
