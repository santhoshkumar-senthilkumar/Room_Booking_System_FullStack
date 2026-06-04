package com.roombooking.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingResponse {
    private Long bookingId;
    private Long userId;
    private String userFullName;
    private Long roomId;
    private String hotelName;
    private String roomType;
    private String roomNumber;
    private LocalDateTime bookingDate;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private BigDecimal totalPrice;
    private String bookingStatus;

    public BookingResponse() {}

    public BookingResponse(Long bookingId, Long userId, String userFullName, Long roomId,
                           String hotelName, String roomType, String roomNumber,
                           LocalDateTime bookingDate, LocalDate checkInDate, LocalDate checkOutDate,
                           BigDecimal totalPrice, String bookingStatus) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.userFullName = userFullName;
        this.roomId = roomId;
        this.hotelName = hotelName;
        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.bookingDate = bookingDate;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.bookingStatus = bookingStatus;
    }

    public Long getBookingId() { return bookingId; }
    public Long getUserId() { return userId; }
    public String getUserFullName() { return userFullName; }
    public Long getRoomId() { return roomId; }
    public String getHotelName() { return hotelName; }
    public String getRoomType() { return roomType; }
    public String getRoomNumber() { return roomNumber; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public String getBookingStatus() { return bookingStatus; }

    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setUserFullName(String userFullName) { this.userFullName = userFullName; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }
}
