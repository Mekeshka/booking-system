package com.kate.bookingsystem.entity;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@NoArgsConstructor

@Entity
@Table(name = "guest")
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "full_name", nullable = false)
    private String fullName;
}
