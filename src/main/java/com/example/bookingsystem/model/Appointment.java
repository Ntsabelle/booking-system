package com.example.bookingsystem.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(
 name = "appointments", uniqueConstraints = {
         @UniqueConstraint(name = "unique_email", columnNames = "email"),
        @UniqueConstraint(name = "unique_cellphone", columnNames = "cellphone")
    }
 )
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String customerName;

    @NotBlank
    private String branch;

    @NotNull
    private LocalDate date;

    @NotBlank
    private String timeSlot;

    private String confirmationCode;

    @Column(nullable = false, unique = true)
    @org.hibernate.annotations.GenericGenerator(name = "email_unique", strategy = "native")
    private String email;

    @Column(nullable = false, unique = true)
    @org.hibernate.annotations.GenericGenerator(name = "cellphone_unique", strategy = "native")
    private String cellphone;
}
