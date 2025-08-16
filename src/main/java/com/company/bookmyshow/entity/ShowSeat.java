package com.company.bookmyshow.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "show_seat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShowSeat {
    //many to many table between show table and physical_seat table
    //This is like virtual seat mapped to a physical seat for this show
    //this is like booking table
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // or AUTO/IDENTITY depending on DB
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;
    @Column(name = "physical_seat_id", nullable = false)
    private Long physicalSeatId;
    @Column(name = "show_id", nullable = false)
    private Long showId;
    @Column(name = "status", nullable = false)
    private String status; //BOOKED,FREE
    @Column(name = "user_id", nullable = false)
    private Long userId; //booked_by

}
