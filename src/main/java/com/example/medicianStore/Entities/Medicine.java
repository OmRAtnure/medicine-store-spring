package com.example.medicianStore.Entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter @Setter @NoArgsConstructor
@Entity
@Table(name = "Medicines")
public class Medicine {

    @Id()
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int price;
    private String company;
    private LocalDate ExpDate;
    private LocalDate MfgDate;
}
