package com.company.bookmyshow.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "physical_seat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhysicalSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // or AUTO/IDENTITY depending on DB
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;
    @Column(name = "seat_number", nullable = false)
    private String seatNumber;
    @Column(name = "theatre_id", nullable = false)
    private Long theatreId;

    //this physical seat is not changing its status from a show perspective
    //like its not booked, free etc.
    //same physical seat is used for morning, evening, afternoon show.
    //same physical seat can be booked by user1 for morning show but by user2 for evening show
    // this physical seat is mapped to multiple shows.
    // same show is having multiple physical seats
}
