package com.adopcion.mascotas.Servicios;

import com.adopcion.mascotas.Entidad.Adoptante;
import com.adopcion.mascotas.Repositorio.AdoptanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdoptanteService {

    private final AdoptanteRepository repo;

    public AdoptanteService(AdoptanteRepository repo) {
        this.repo = repo;
    }

    public List<Adoptante> listar() { return repo.findAll(); }

    public Adoptante guardar(Adoptante a) { return repo.save(a); }

    public Adoptante obtener(Long id) { return repo.findById(id).orElse(null); }

    public void eliminar(Long id) { repo.deleteById(id); }
}
