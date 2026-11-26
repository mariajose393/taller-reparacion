package com.example.taller_reparacion.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vehiculos")
@Entity
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String matricula;
    private String modelo;
    private LocalDate fechaMatriculacion;

    @JsonIgnore
    @OneToMany(mappedBy = "vehiculo", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})    //Al guardar vehículo, se guardan sus averías asociadas y al eliminarlo, se eliminan sus averías
    private List<Averia> averias = new ArrayList<>();
}
