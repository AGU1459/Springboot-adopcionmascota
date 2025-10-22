package com.adopcion.mascotas.Servicios;


import com.adopcion.mascotas.Entidad.Mascota;
import com.adopcion.mascotas.Repositorio.MascotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MascotaService {

    private final MascotaRepository repo;

    public MascotaService(MascotaRepository repo) {
        this.repo = repo;
    }

    public List<Mascota> listar() { return repo.findAll(); }

    public Mascota guardar(Mascota m) { return repo.save(m); }

    public Mascota obtener(Long id) { return repo.findById(id).orElse(null); }

    public void eliminar(Long id) { repo.deleteById(id); }
}