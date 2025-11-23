package com.example.bookingsystem.repository;

import com.example.bookingsystem.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository for managing Appointment entities
 * @author Joseph Ntsabelle
 */
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByEmail(String email);
    boolean existsByCellphone(String cellphone);
    List<Appointment> findByBranchAndDateAndTimeSlot(String branch, LocalDate date, String timeSlot);

    List<Appointment> findByBranchAndDate(String branch, LocalDate date);

    Optional<Appointment> findByConfirmationCode(String confirmationCode);

    // Get distinct dates for a given branch
    @Query("SELECT DISTINCT a.date FROM Appointment a WHERE a.branch = :branch")
    List<LocalDate> findDistinctDatesByBranch(@Param("branch") String branch);

}
