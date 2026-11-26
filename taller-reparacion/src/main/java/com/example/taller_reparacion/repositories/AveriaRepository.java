package com.example.taller_reparacion.repositories;

import com.example.taller_reparacion.entities.Averia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AveriaRepository extends JpaRepository<Averia,Long> {
    List<Averia> findByVehiculo_Id(Long idVehiculo); //Para obtener toda las averías de un vehículo
}
