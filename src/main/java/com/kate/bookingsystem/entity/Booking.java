package com.kate.bookingsystem.entity;

import com.kate.bookingsystem.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor

@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;
    @ManyToOne @JoinColumn (name="guest_id", nullable = false)
    private Guest guest;
    @ManyToOne @JoinColumn (name="accommodation_id", nullable = false)
    private Accommodation accommodation;
    @Column(name = "booking_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
}
