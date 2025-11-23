package com.example.bookingsystem.service;

import com.example.bookingsystem.exception.SlotAlreadyBookedException;
import com.example.bookingsystem.model.Appointment;
import com.example.bookingsystem.repository.AppointmentRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Service class for managing appointment booking logic.
 * Handles booking, retrieval, and checking for fully booked dates.
 */
@Service
public class AppointmentService {
    private final AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }

    /**
     * Books a new appointment if the slot is available and email/cellphone are unique.
     * @param appointment the appointment to book
     * @return the saved appointment
     * @throws SlotAlreadyBookedException if the slot is already taken
     * @throws ResponseStatusException if email or cellphone is already used
     */
    public Appointment book(Appointment appointment) {
        // Check if the time slot is already booked for the branch and date
        boolean slotTaken = !repository
                .findByBranchAndDateAndTimeSlot(appointment.getBranch(), appointment.getDate(), appointment.getTimeSlot())
                .isEmpty();

        if (slotTaken) {
            throw new SlotAlreadyBookedException("Time slot already booked.");
        }
        // Ensure email is unique for appointments
        if (repository.existsByEmail(appointment.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already used for an appointment.");
        }
        // Ensure cellphone is unique for appointments
        if (repository.existsByCellphone(appointment.getCellphone())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cellphone number already used for an appointment.");
        }
        // Generate a unique confirmation code
        appointment.setConfirmationCode(UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        try {
            return repository.save(appointment);
        } catch (DataIntegrityViolationException ex) {
            // Handle possible race condition for duplicate email/cellphone
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Duplicate email or cellphone.");
        }
    }

    /**
     * Finds an appointment by its confirmation code.
     * @param code the confirmation code
     * @return the found appointment
     * @throws SlotAlreadyBookedException if not found
     */
    public Appointment findByConfirmationCode(String code) {
        return repository.findByConfirmationCode(code)
                .orElseThrow(() -> new SlotAlreadyBookedException("Appointment not found"));
    }

    /**
     * Retrieves all appointments for a given branch and date.
     * @param branch the branch name
     * @param date the date
     * @return list of appointments
     */
    public List<Appointment> getByBranchAndDate(String branch, LocalDate date) {
        return repository.findByBranchAndDate(branch, date);
    }

    /**
     * Retrieves all appointments in the system.
     * @return list of all appointments
     */
    public List<Appointment> getAll() {
        return repository.findAll();
    }

    /**
     * Retrieves all appointments in the system.
     * @return list of all appointments
     */
    public List<LocalDate> getFullyBookedDates(String branch) {
        List<LocalDate> allDates = repository.findDistinctDatesByBranch(branch);
        List<LocalDate> fullyBooked = new ArrayList<>();
        // Calculate total slots per day (e.g., 9:00 to 16:30, 30 min interval)
        int totalSlotsPerDay = getSlotCount(LocalTime.of(9, 0), LocalTime.of(16, 30), 30);
        System.out.println("Branch: " + branch);
        System.out.println("Total slots per day: " + totalSlotsPerDay);
        System.out.println("Dates found: " + allDates);

        // Check each date to see if it's fully booked
        for (LocalDate date : allDates) {
            List<Appointment> appts = repository.findByBranchAndDate(branch, date);
            System.out.println("Date: " + date + ", Booked slots: " + appts.size());
            // If booked slots equal total slots, mark as fully booked
            if (appts.size() >= totalSlotsPerDay) {
                fullyBooked.add(date);
            }
        }

        return fullyBooked;
    }

    /**
     * Calculates the number of slots in a day given start/end times and interval.
     * @param start start time
     * @param end end time
     * @param intervalMinutes interval in minutes
     * @return number of slots
     */
    private int getSlotCount(LocalTime start, LocalTime end, int intervalMinutes) {
        // +1 to include the last slot
        return (int) Duration.between(start, end).toMinutes() / intervalMinutes + 1;
    }

}