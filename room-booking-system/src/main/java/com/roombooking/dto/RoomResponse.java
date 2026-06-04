package com.roombooking.dto;

import java.math.BigDecimal;

public class RoomResponse {
    private Long id;
    private String hotelName;
    private String roomType;
    private String roomNumber;
    private BigDecimal pricePerNight;
    private boolean available;
    private String description;

    public RoomResponse() {}

    public RoomResponse(Long id, String hotelName, String roomType, String roomNumber,
                        BigDecimal pricePerNight, boolean available, String description) {
        this.id = id;
        this.hotelName = hotelName;
        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.available = available;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getHotelName() { return hotelName; }
    public String getRoomType() { return roomType; }
    public String getRoomNumber() { return roomNumber; }
    public BigDecimal getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return available; }
    public String getDescription() { return description; }

    public void setId(Long id) { this.id = id; }
    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setDescription(String description) { this.description = description; }
}
