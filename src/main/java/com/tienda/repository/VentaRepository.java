package com.tienda.repository;

import com.tienda.domain.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {
}
