package com.ironhack.libraryseatreservation.repository;

import com.ironhack.libraryseatreservation.model.Library;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<Library, Long> {
}
