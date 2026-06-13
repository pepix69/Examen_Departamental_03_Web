package com.veterinaria.services;

import com.veterinaria.entities.Raza;
import com.veterinaria.repositories.MascotaRepository;
import com.veterinaria.repositories.RazaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RazaService {

    @Autowired
    private RazaRepository razaRepository;

    @Autowired
    private MascotaRepository mascotaRepository;

    public List<Raza> listarTodas() {
        return razaRepository.findAllByOrderByNombreAsc();
    }

    public Optional<Raza> buscarPorId(Long id) {
        return razaRepository.findById(id);
    }

    public Raza guardar(Raza raza) {
        return razaRepository.save(raza);
    }

    public void eliminar(Long id) {
        long mascotasAsociadas = mascotaRepository.countByRazaId(id);
        if (mascotasAsociadas > 0) {
            throw new IllegalStateException(
                "No se puede eliminar la raza porque tiene " + mascotasAsociadas + " mascota(s) asociada(s)."
            );
        }
        razaRepository.deleteById(id);
    }

    public long contarTotal() {
        return razaRepository.count();
    }
}
