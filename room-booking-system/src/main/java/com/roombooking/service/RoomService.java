package com.roombooking.service;

import com.roombooking.dto.RoomResponse;
import com.roombooking.entity.Room;
import com.roombooking.exception.ResourceNotFoundException;
import com.roombooking.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<RoomResponse> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::convertToRoomResponse)
                .collect(Collectors.toList());
    }

    public List<RoomResponse> getAvailableRooms() {
        return roomRepository.findByAvailableTrue()
                .stream()
                .map(this::convertToRoomResponse)
                .collect(Collectors.toList());
    }

    public RoomResponse getRoomById(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + roomId));
        return convertToRoomResponse(room);
    }

    private RoomResponse convertToRoomResponse(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getHotelName(),
                room.getRoomType(),
                room.getRoomNumber(),
                room.getPricePerNight(),
                room.isAvailable(),
                room.getDescription()
        );
    }
}
