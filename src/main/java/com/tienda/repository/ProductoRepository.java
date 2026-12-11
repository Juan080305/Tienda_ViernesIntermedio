package com.tienda.repository;

import com.tienda.domain.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    //Consulta derivada: recupera solo los productos activos
    public List<Producto> findByActivoTrue();
}
