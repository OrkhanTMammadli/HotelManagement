package com.example.hotelmanagement.Repo;

import com.example.hotelmanagement.Model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepo extends JpaRepository<Guest,Long> { }
