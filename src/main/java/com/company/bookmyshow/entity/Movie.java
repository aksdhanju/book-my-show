package com.company.bookmyshow.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "movie")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movie   {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // or AUTO/IDENTITY depending on DB
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "pin_code", nullable = false)
    private String genre;

    //private Long theatreId;  //explained in op1 why it should not be here
    //private List<Long> theatreIds; //explained in op2 why it should not be here
}
