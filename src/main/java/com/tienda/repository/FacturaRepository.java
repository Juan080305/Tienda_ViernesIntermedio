package com.tienda.repository;

import com.tienda.domain.Factura;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface FacturaRepository extends JpaRepository<Factura, Integer> {

    //JPQL con "fetch join": trae la factura, su usuario, sus ventas y los productos en una sola consulta
    @Query("SELECT DISTINCT f FROM Factura f "
            + "JOIN FETCH f.usuario "
            + "LEFT JOIN FETCH f.ventas v "
            + "LEFT JOIN FETCH v.producto "
            + "WHERE f.idFactura = :idFactura")
    public Optional<Factura> findByIdFacturaConDetalle(@Param("idFactura") Integer idFactura);
}
