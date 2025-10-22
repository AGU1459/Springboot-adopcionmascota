package com.adopcion.mascotas.Repositorio;

import com.adopcion.mascotas.Entidad.Adoptante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdoptanteRepository extends JpaRepository<Adoptante, Long> {
}