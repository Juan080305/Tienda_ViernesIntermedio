package com.tienda.repository;

import com.tienda.domain.Ruta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface RutaRepository extends JpaRepository<Ruta, Integer> {

    //Primero las rutas que no requieren rol (false) y luego las que sí
    public List<Ruta> findAllByOrderByRequiereRolAsc();
}
