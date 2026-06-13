package com.veterinaria.repositories;

import com.veterinaria.entities.Mascota;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MascotaRepository extends CrudRepository<Mascota, Long> {
    List<Mascota> findAllByOrderByNombreAsc();
    List<Mascota> findByRazaId(Long razaId);
    long countByRazaId(Long razaId);
}
