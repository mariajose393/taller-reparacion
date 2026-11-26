package com.example.taller_reparacion.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="averias")
public class Averia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;

    @Enumerated(EnumType.STRING)
    private EstadoReparacion estado = EstadoReparacion.PENDIENTE;  //Si al crear la averia no se indica estado, se utilizará pendiente como valor por defecto
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaUltimaActualizacion;


    @ManyToOne(optional = false)
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private Vehiculo vehiculo;

    @PrePersist  // Antes de insertar una avería
    public void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaUltimaActualizacion = fechaCreacion;
        if (estado == null) {
            estado = EstadoReparacion.PENDIENTE;
        }


    }

    @PreUpdate  //  Antes de actualizar avería
    protected void onUpdate() {
        fechaUltimaActualizacion = LocalDateTime.now();
    }

}
