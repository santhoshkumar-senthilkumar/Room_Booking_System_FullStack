package com.roombooking.repository;

import com.roombooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * BOOKING REPOSITORY
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    /**
     * Get all bookings for a specific user:
     *   SELECT * FROM bookings WHERE user_id = ?
     *
     * Spring joins through the User entity automatically.
     */
    List<Booking> findByUserId(Long userId);

    /**
     * Get all bookings for a specific room:
     *   SELECT * FROM bookings WHERE room_id = ?
     */
    List<Booking> findByRoomId(Long roomId);
}
