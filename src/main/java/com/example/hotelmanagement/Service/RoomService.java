package com.example.hotelmanagement.Service;

import com.example.hotelmanagement.Model.Room;
import com.example.hotelmanagement.Repo.RoomRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    private final RoomRepo roomRepo;
    public RoomService(RoomRepo roomRepo) {
        this.roomRepo = roomRepo;
    }

    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    public Room addRoom (Room room) {
        return roomRepo.save(room);
    }

    public Room getRoomById (Long roomId) {
        return roomRepo.findById(roomId).orElseThrow(() -> new RuntimeException("Room not found with id: " + roomId));
    }

    public void deleteRoom (Long roomId) {
        roomRepo.deleteById(roomId);
    }

    public Room updateRoom (Long roomId, Room room) {
        Room existingRoom = roomRepo.findById(roomId).orElseThrow(() -> new RuntimeException("Room not found with id: " + roomId));
        existingRoom.setRoomNumber(room.getRoomNumber());
        existingRoom.setType(room.getType());
        existingRoom.setPricePerNight(room.getPricePerNight());
        existingRoom.setAvailable(room.isAvailable());
        return roomRepo.save(existingRoom);
    }

}
