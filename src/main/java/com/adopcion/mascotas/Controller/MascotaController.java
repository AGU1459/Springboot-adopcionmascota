package com.adopcion.mascotas.Controller;

import com.adopcion.mascotas.Entidad.Mascota;
import com.adopcion.mascotas.Servicios.MascotaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "*")
public class MascotaController {

    private final MascotaService service;

    public MascotaController(MascotaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Mascota> listar() { return service.listar(); }

    @PostMapping
    public Mascota guardar(@RequestBody Mascota m) { return service.guardar(m); }

    @GetMapping("/{id}")
    public Mascota obtener(@PathVariable Long id) { return service.obtener(id); }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}