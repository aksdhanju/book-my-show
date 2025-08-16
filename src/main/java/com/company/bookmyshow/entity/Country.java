package com.company.bookmyshow.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "country")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // or AUTO/IDENTITY depending on DB
    @Column(name = "id", nullable = false, updatable = false)
    private Long country;

    @Column(name = "name", nullable = false)
    private String name;
}
