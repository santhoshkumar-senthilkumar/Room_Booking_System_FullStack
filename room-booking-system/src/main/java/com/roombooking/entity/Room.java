package com.roombooking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hotel_name", nullable = false, length = 100)
    private String hotelName;

    @Column(name = "room_type", nullable = false, length = 50)
    private String roomType;

    @Column(name = "room_number", nullable = false, length = 20)
    private String roomNumber;

    @Column(name = "price_per_night", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerNight;

    @Column(name = "is_available", nullable = false)
    private boolean available;

    @Column(name = "description", length = 500)
    private String description;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Booking> bookings;

    // ---- Constructors ----
    public Room() {}

    public Room(Long id, String hotelName, String roomType, String roomNumber,
                BigDecimal pricePerNight, boolean available, String description, List<Booking> bookings) {
        this.id = id;
        this.hotelName = hotelName;
        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.available = available;
        this.description = description;
        this.bookings = bookings;
    }

    // ---- Getters ----
    public Long getId() { return id; }
    public String getHotelName() { return hotelName; }
    public String getRoomType() { return roomType; }
    public String getRoomNumber() { return roomNumber; }
    public BigDecimal getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return available; }
    public String getDescription() { return description; }
    public List<Booking> getBookings() { return bookings; }

    // ---- Setters ----
    public void setId(Long id) { this.id = id; }
    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setDescription(String description) { this.description = description; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
}
