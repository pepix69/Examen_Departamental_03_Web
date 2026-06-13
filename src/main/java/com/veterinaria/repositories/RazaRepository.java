package com.veterinaria.repositories;

import com.veterinaria.entities.Raza;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RazaRepository extends CrudRepository<Raza, Long> {
    List<Raza> findAllByOrderByNombreAsc();
    boolean existsByNombre(String nombre);
}
