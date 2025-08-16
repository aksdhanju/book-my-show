package com.company.bookmyshow.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "theatre")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Threatre {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // or AUTO/IDENTITY depending on DB
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "city_id", nullable = false)
    private Long cityId;
}
