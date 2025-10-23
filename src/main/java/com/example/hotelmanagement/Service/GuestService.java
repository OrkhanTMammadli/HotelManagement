package com.example.hotelmanagement.Service;

import com.example.hotelmanagement.Model.Guest;
import com.example.hotelmanagement.Repo.GuestRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestService {

    private final GuestRepo guestRepo;
    public  GuestService(GuestRepo guestRepo) {
        this.guestRepo = guestRepo;
    }
    public Guest addGuest (Guest guest) {
        return guestRepo.save(guest);
    }

    public Guest getGuestById (Long guestId) {
        return guestRepo.findById(guestId).orElseThrow(() -> new RuntimeException("Guest not found with id: " + guestId));
    }

    public void deleteGuest (Long guestId) {
        guestRepo.deleteById(guestId);
    }

    public Guest updateGuest (Long guestId, Guest guest) {
        Guest existingGuest = guestRepo.findById(guestId).orElseThrow(() -> new RuntimeException("Guest not found with id: " + guestId));
        existingGuest.setFullName(guest.getFullName());
        existingGuest.setEmail(guest.getEmail());
        existingGuest.setPhoneNumber(guest.getPhoneNumber());
        return guestRepo.save(existingGuest);
    }
    public List<Guest> getAllGuests() {
        return guestRepo.findAll();
    }
}
