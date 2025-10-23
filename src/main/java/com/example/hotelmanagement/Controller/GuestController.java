package com.example.hotelmanagement.Controller;

import com.example.hotelmanagement.Model.Guest;
import com.example.hotelmanagement.Service.GuestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/guests")
@RestController
@RequiredArgsConstructor

public class GuestController {

    private final GuestService guestService;

    @PostMapping("/addGuest")
    public ResponseEntity<Guest> addGuest(@RequestBody Guest guest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guestService.addGuest(guest));
    }

    @GetMapping({"/getGuestById/{guestId}"})
    public ResponseEntity<?> getGuestById(@PathVariable Long guestId) {
        try {
            return ResponseEntity.ok(guestService.getGuestById(guestId));
    } catch (Exception e) {return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());}}

    @GetMapping("/getAllGuests")
    public  ResponseEntity<List<Guest>> getAllGuests() {
        return ResponseEntity.status(HttpStatus.OK).body(guestService.getAllGuests());
    }

    @DeleteMapping("/deleteGuest/{guestId}")
    public ResponseEntity<Void> deleteGuest(@PathVariable Long guestId) {
        guestService.deleteGuest(guestId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping
    public ResponseEntity<Guest> updateGuest(@PathVariable Long guestId, @RequestBody Guest guest) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(guestService.updateGuest(guestId, guest));
    }

}
