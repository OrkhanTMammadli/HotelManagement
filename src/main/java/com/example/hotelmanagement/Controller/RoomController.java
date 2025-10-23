package com.example.hotelmanagement.Controller;


import com.example.hotelmanagement.Model.Room;
import com.example.hotelmanagement.Service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor

public class RoomController {
    private final RoomService roomService;

    @GetMapping("/getAllRooms")
    public ResponseEntity<List<Room>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    @PostMapping("/addRoom")
    public ResponseEntity<Room> addRoom(@RequestBody Room room) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.addRoom(room));
    }

    @GetMapping({"/getRoomById/{roomId}"})
    public ResponseEntity<?> getRoomById(@PathVariable Long roomId) {
        try {
            return ResponseEntity.ok(roomService.getRoomById(roomId));
        } catch (Exception e) {return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());}
    }

    @DeleteMapping("/deleteRoom/{roomId}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long roomId) {
        roomService.deleteRoom(roomId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/updateRoom/{roomId}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long roomId, @RequestBody Room room) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(roomService.updateRoom(roomId, room));
    }

}
