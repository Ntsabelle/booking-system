package com.example.bookingsystem.controller;

import com.example.bookingsystem.model.Appointment;
import com.example.bookingsystem.service.AppointmentService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.List;

/**
 * Controller for managing appointments
 * @author Joseph Ntsabelle
 */
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> bookAppointment(@RequestBody Appointment appointment) {
        try {
            Appointment saved = service.book(appointment);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }
    }

    /**
     * Get appointment by confirmation code (admin only)
     * @param confirmationCode
     * @param request
     * @return
     */
    @GetMapping("/{confirmationCode}")
    public ResponseEntity<?> getByConfirmationCode(@PathVariable String confirmationCode, HttpServletRequest request) {
        if (request.getAttribute("admin") == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            Appointment appointment = service.findByConfirmationCode(confirmationCode);
            return ResponseEntity.ok(appointment);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @GetMapping(params = {"branch", "date"})
    public List<Appointment> getByBranchAndDate(@RequestParam String branch, @
            RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.getByBranchAndDate(branch, date);
    }

    @GetMapping("/fully-booked")
    public List<LocalDate> getFullyBookedDates(@RequestParam String branch) {
        return service.getFullyBookedDates(branch);
    }

    /**
     * Get all appointments (admin only)
     * @param request
     * @return
     */
    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments(HttpServletRequest request) {
        if (request.getAttribute("admin") == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(service.getAll());
    }

}
