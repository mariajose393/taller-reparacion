package com.example.taller_reparacion.controllers;

import com.example.taller_reparacion.entities.Averia;
import com.example.taller_reparacion.entities.EstadoReparacion;
import com.example.taller_reparacion.entities.Vehiculo;
import com.example.taller_reparacion.repositories.VehiculoRepository;
import com.example.taller_reparacion.repositories.AveriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class VehiculosController {

    @Autowired
    VehiculoRepository vehiculoRepository;

    @Autowired
    AveriaRepository averiaRepository;

    //Listar vehículos
    @GetMapping("/api/vehiculos")
    public ResponseEntity<List<Vehiculo>> findAllVehiculos() {
        return ResponseEntity.ok(vehiculoRepository.findAll());    //vehículo encontrado 200
    }

    //Obtener un vehiculo por su id
    @GetMapping("/api/vehiculos/{id}")
    public ResponseEntity<Vehiculo> findVehiculo(@PathVariable Long id) {
        return vehiculoRepository.findById(id)
                .map(vehiculo -> ResponseEntity.ok(vehiculo))   //vehículo encontrado 200
                .orElseGet(() -> ResponseEntity.notFound().build());     //vehículo inexistente 404
    }

    //Crear un vehículo
    @PostMapping("/api/vehiculos")
    public ResponseEntity<Vehiculo> createEmpleado(@RequestBody Vehiculo vehiculo) {

        Vehiculo nuevoVehiculo = vehiculoRepository.save(vehiculo);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVehiculo);   //vehículo creado 201
    }

    //Modificar un vehículo
    @PutMapping("/api/vehiculos/{id}")
    public ResponseEntity<Vehiculo> updateEmpleado(@RequestBody Vehiculo vehiculoNuevo, @PathVariable Long id) {
        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(id);
        if (vehiculo.isPresent()) {
            vehiculo.get().setMatricula(vehiculoNuevo.getMatricula());
            vehiculo.get().setModelo(vehiculoNuevo.getModelo());
            vehiculo.get().setFechaMatriculacion(vehiculoNuevo.getFechaMatriculacion());
            vehiculoRepository.save(vehiculo.get());
            return ResponseEntity.ok(vehiculo.get());     //vehículo encontrado 200
        } else {
            return ResponseEntity.notFound().build();     //vehículo inexistente 404
        }
    }

    //Borrar un vehículo
    @Transactional
    @DeleteMapping("/api/vehiculos/{id}")
    public ResponseEntity<Object> deleteVehiculo(@PathVariable Long id) {
        Optional<Vehiculo> vehiculoOptl = vehiculoRepository.findById(id);
        if (vehiculoOptl.isPresent()) {
           Vehiculo vehiculo = vehiculoOptl.get();
           for (Averia averia : vehiculo.getAverias()){
               if (averia.getEstado() != EstadoReparacion.TERMINADO){    //Comprueba si tiene todas sus averías terminadas
                   return ResponseEntity.status(409).build();   //No se puede eliminar porque tiene averias relacionadas 409
               }
           }

            vehiculoRepository.delete(vehiculo);
            return ResponseEntity.noContent().build();  //vehículo eliminado 204
        } else {
            return ResponseEntity.notFound().build();    //vehículo inexistente 404
        }

    }

    // Listar las averías de un vehículo
    @GetMapping("/api/vehiculos/{id}/averias")
    public ResponseEntity<List<Averia>> findAveriasVehiculo(@PathVariable Long id) {

        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(id);

        if (vehiculo.isPresent()) {
            return ResponseEntity.ok(averiaRepository.findByVehiculo_Id(id));  //vehículo encontrado 200
        } else {
            return ResponseEntity.notFound().build();  //vehículo inexistente 404
        }
    }

}
