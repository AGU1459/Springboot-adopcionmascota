package com.adopcion.mascotas.Controller;

import com.adopcion.mascotas.Entidad.Adoptante;
import com.adopcion.mascotas.Servicios.AdoptanteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adoptantes")
@CrossOrigin(origins = "*")
public class AdoptanteController {

    private final AdoptanteService service;

    public AdoptanteController(AdoptanteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Adoptante> listar() { return service.listar(); }

    @PostMapping
    public Adoptante guardar(@RequestBody Adoptante a) { return service.guardar(a); }

    @GetMapping("/{id}")
    public Adoptante obtener(@PathVariable Long id) { return service.obtener(id); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}