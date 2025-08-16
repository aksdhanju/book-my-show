package com.company.bookmyshow.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "show")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Show {
    //many-many table for movie_theatre table
    //1 movie will have many theatres
    //1 theatre will have many movies
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // or AUTO/IDENTITY depending on DB
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;
    @Column(name = "movie_id", nullable = false)
    private Long movieId;
    @Column(name = "theatre_id", nullable = false)
    private Long theatreId;
    @Column(name = "start_date_time", nullable = false)
    private LocalDateTime startDateTime;
}
