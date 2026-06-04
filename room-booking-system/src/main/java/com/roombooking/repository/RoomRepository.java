package com.roombooking.repository;

import com.roombooking.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * ROOM REPOSITORY
 *
 * Spring Data JPA generates SQL from method names automatically!
 */
@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    /**
     * Finds all available rooms:
     *   SELECT * FROM rooms WHERE is_available = true
     */
    List<Room> findByAvailableTrue();

    /**
     * Finds rooms by hotel name:
     *   SELECT * FROM rooms WHERE hotel_name = ?
     */
    List<Room> findByHotelName(String hotelName);

    /**
     * Finds rooms by type:
     *   SELECT * FROM rooms WHERE room_type = ?
     */
    List<Room> findByRoomType(String roomType);
}
