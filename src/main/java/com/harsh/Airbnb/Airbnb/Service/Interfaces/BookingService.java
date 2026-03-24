package com.harsh.Airbnb.Airbnb.Service.Interfaces;

import com.harsh.Airbnb.Airbnb.Dto.BookingDTO;
import com.harsh.Airbnb.Airbnb.Dto.BookingRequest;
import com.harsh.Airbnb.Airbnb.Dto.GuestDTO;
import com.harsh.Airbnb.Airbnb.Dto.HotelReportDTO;
import com.harsh.Airbnb.Airbnb.Enums.BookingStatus;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    BookingDTO initialiseBooking(BookingRequest bookingRequest);

    BookingDTO addGuests(Long bookingId, List<GuestDTO> guestDtoList);

    String initiatePayments(Long bookingId);

    void capturePayment(Event event);

    void cancelBooking(Long bookingId);

    BookingStatus getBookingStatus(Long bookingId);

    List<BookingDTO> getAllBookingsByHotelId(Long hotelId);

    HotelReportDTO getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDTO> getMyBookings();
}
