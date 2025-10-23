package com.example.hotelmanagement.Repo;

import com.example.hotelmanagement.Model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepo extends JpaRepository<Room, Long> {

}
