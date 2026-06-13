package com.veterinaria.services;

import com.veterinaria.entities.Mascota;
import com.veterinaria.entities.Raza;
import com.veterinaria.repositories.MascotaRepository;
import com.veterinaria.repositories.RazaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.LinkedHashMap;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    @Autowired
    private RazaRepository razaRepository;

    public List<Mascota> listarTodas() {
        List<Mascota> mascotas = mascotaRepository.findAllByOrderByNombreAsc();
        // Enriquecer con la raza (join manual con Spring Data JDBC)
        mascotas.forEach(m -> razaRepository.findById(m.getRazaId()).ifPresent(m::setRaza));
        return mascotas;
    }

    public Optional<Mascota> buscarPorId(Long id) {
        Optional<Mascota> opt = mascotaRepository.findById(id);
        opt.ifPresent(m -> razaRepository.findById(m.getRazaId()).ifPresent(m::setRaza));
        return opt;
    }

    public Mascota guardar(Mascota mascota) {
        return mascotaRepository.save(mascota);
    }

    public void eliminar(Long id) {
        mascotaRepository.deleteById(id);
    }

    public long contarTotal() {
        return mascotaRepository.count();
    }

    /** Para estadísticas: mascotas agrupadas por raza */
    public Map<String, Long> mascotasPorRaza() {
        List<Raza> razas = (List<Raza>) razaRepository.findAll();
        Map<String, Long> resultado = new LinkedHashMap<>();
        razas.forEach(r -> {
            long count = mascotaRepository.countByRazaId(r.getId());
            if (count > 0) resultado.put(r.getNombre(), count);
        });
        return resultado;
    }

    /** Distribución de edades: rangos 0-2, 3-5, 6-10, 11+ */
    public Map<String, Long> distribucionEdades() {
        List<Mascota> mascotas = (List<Mascota>) mascotaRepository.findAll();
        Map<String, Long> dist = new LinkedHashMap<>();
        dist.put("0-2 años",  mascotas.stream().filter(m -> m.getEdad() <= 2).count());
        dist.put("3-5 años",  mascotas.stream().filter(m -> m.getEdad() >= 3 && m.getEdad() <= 5).count());
        dist.put("6-10 años", mascotas.stream().filter(m -> m.getEdad() >= 6 && m.getEdad() <= 10).count());
        dist.put("11+ años",  mascotas.stream().filter(m -> m.getEdad() > 10).count());
        return dist;
    }
}
