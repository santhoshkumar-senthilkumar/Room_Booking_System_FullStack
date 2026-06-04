package com.roombooking.config;

import com.roombooking.entity.Room;
import com.roombooking.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoomRepository roomRepository;

    public DataInitializer(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (roomRepository.count() == 0) {
            System.out.println(">>> Inserting sample hotel room data...");

            Room r1 = new Room(); r1.setHotelName("Green Ridge"); r1.setRoomType("Standard");
            r1.setRoomNumber("GR-101"); r1.setPricePerNight(new BigDecimal("1500.00"));
            r1.setAvailable(true); r1.setDescription("Cozy standard room with garden view, AC, WiFi, and complimentary breakfast.");

            Room r2 = new Room(); r2.setHotelName("Green Ridge"); r2.setRoomType("Deluxe");
            r2.setRoomNumber("GR-201"); r2.setPricePerNight(new BigDecimal("2800.00"));
            r2.setAvailable(true); r2.setDescription("Spacious deluxe room with king bed, mountain view, mini bar, and spa access.");

            Room r3 = new Room(); r3.setHotelName("Green Ridge"); r3.setRoomType("Premium");
            r3.setRoomNumber("GR-301"); r3.setPricePerNight(new BigDecimal("4500.00"));
            r3.setAvailable(true); r3.setDescription("Luxury premium suite with private balcony, jacuzzi, and butler service.");

            Room r4 = new Room(); r4.setHotelName("Chennis"); r4.setRoomType("Standard");
            r4.setRoomNumber("CH-101"); r4.setPricePerNight(new BigDecimal("1200.00"));
            r4.setAvailable(true); r4.setDescription("Clean and comfortable standard room with city view and free WiFi.");

            Room r5 = new Room(); r5.setHotelName("Chennis"); r5.setRoomType("Deluxe");
            r5.setRoomNumber("CH-201"); r5.setPricePerNight(new BigDecimal("2200.00"));
            r5.setAvailable(true); r5.setDescription("Deluxe room with premium bedding, large TV, and access to rooftop pool.");

            Room r6 = new Room(); r6.setHotelName("Grand Inns"); r6.setRoomType("Standard");
            r6.setRoomNumber("GI-101"); r6.setPricePerNight(new BigDecimal("1800.00"));
            r6.setAvailable(true); r6.setDescription("Well-appointed standard room in prime city location with all modern amenities.");

            Room r7 = new Room(); r7.setHotelName("Grand Inns"); r7.setRoomType("Deluxe");
            r7.setRoomNumber("GI-201"); r7.setPricePerNight(new BigDecimal("3200.00"));
            r7.setAvailable(true); r7.setDescription("Executive deluxe room with workspace, lounge access, and evening cocktails.");

            Room r8 = new Room(); r8.setHotelName("Grand Inns"); r8.setRoomType("Premium");
            r8.setRoomNumber("GI-301"); r8.setPricePerNight(new BigDecimal("5500.00"));
            r8.setAvailable(true); r8.setDescription("Presidential suite with panoramic city view, private dining room, and personal chef.");

            Room r9 = new Room(); r9.setHotelName("Radison"); r9.setRoomType("Standard");
            r9.setRoomNumber("RD-101"); r9.setPricePerNight(new BigDecimal("2000.00"));
            r9.setAvailable(true); r9.setDescription("Modern standard room with Radison signature bed, rain shower, and business desk.");

            Room r10 = new Room(); r10.setHotelName("Radison"); r10.setRoomType("Deluxe");
            r10.setRoomNumber("RD-201"); r10.setPricePerNight(new BigDecimal("3500.00"));
            r10.setAvailable(true); r10.setDescription("Deluxe room with lake view, in-room spa services, and premium toiletries.");

            Room r11 = new Room(); r11.setHotelName("Radison"); r11.setRoomType("Premium");
            r11.setRoomNumber("RD-301"); r11.setPricePerNight(new BigDecimal("6000.00"));
            r11.setAvailable(true); r11.setDescription("Radison Royal Suite with private pool, 24-hour butler, and airport transfer.");

            List<Room> rooms = Arrays.asList(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
            roomRepository.saveAll(rooms);

            System.out.println(">>> " + rooms.size() + " rooms added across Green Ridge, Chennis, Grand Inns, Radison.");
        } else {
            System.out.println(">>> Database already has data. Skipping seed.");
        }
    }
}
