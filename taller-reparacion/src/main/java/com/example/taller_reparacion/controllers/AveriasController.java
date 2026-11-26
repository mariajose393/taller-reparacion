package com.example.taller_reparacion.controllers;

import com.example.taller_reparacion.entities.Averia;
import com.example.taller_reparacion.entities.Vehiculo;
import com.example.taller_reparacion.repositories.AveriaRepository;
import com.example.taller_reparacion.repositories.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class AveriasController {

    @Autowired
    AveriaRepository averiaRepository;

    @Autowired
    VehiculoRepository vehiculoRepository;

    // Listar las averías
    @GetMapping("/api/averias")
    public ResponseEntity<List<Averia>> findAllAverias() {
        return ResponseEntity.ok(averiaRepository.findAll());  //Avería encontrada 200
    }

    // Obtener una avería por su ID
    @GetMapping("/api/averias/{id}")
    public ResponseEntity<Averia> findAveria(@PathVariable Long id) {

        Optional<Averia> averia = averiaRepository.findById(id);

        if (averia.isPresent()) {
            return ResponseEntity.ok(averia.get());  //Avería encontrada 200
        } else {
            return ResponseEntity.notFound().build();  //Avería inexistente 404
        }
    }

    // Crear una avería para un vehículo
    @PostMapping("/api/averias")
    public ResponseEntity<Averia> createAveria(@RequestBody Averia averia) {

        if (averia.getVehiculo() == null || averia.getVehiculo().getId() == null) {
            return ResponseEntity.badRequest().build();   //Solicitud incorrecta 400
        }

        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(
                averia.getVehiculo().getId()
        );

        if (vehiculo.isPresent()) {

            averia.setVehiculo(vehiculo.get());

            Averia nuevaAveria = averiaRepository.save(averia);

            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaAveria);  //Avería creada 201

        } else {
            return ResponseEntity.notFound().build();   //Avería inexistente 404
        }
    }

    //Modificar una avería
    @PutMapping("/api/averias/{id}")
    public ResponseEntity<Averia> updateAveria(@RequestBody Averia averiaNueva, @PathVariable Long id) {
        return averiaRepository.findById(id)
                .map(averia -> {
                    averia.setDescripcion(averiaNueva.getDescripcion());
                    averia.setEstado(averiaNueva.getEstado());
                    return ResponseEntity.ok(averiaRepository.save(averia));   //Avería encontrada 200
                })
                .orElseGet(() -> ResponseEntity.notFound().build());       //Avería inexistente 404
    }

    //Borrar una avería
    @DeleteMapping("/api/averias/{id}")
    public ResponseEntity<Object> deleteAveria(@PathVariable Long id) {
        Optional<Averia> averiaOptl = averiaRepository.findById(id);
        if (averiaOptl.isPresent()) {
            averiaRepository.deleteById(id);
             return ResponseEntity.noContent().build();     //Avería eliminada 204
        } else {
            return ResponseEntity.notFound().build();    //Avería inexistente 404
        }

    }

}
