package com.tienda.repository;

import com.tienda.domain.Producto;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    //Consulta derivada: recupera solo los productos activos
    public List<Producto> findByActivoTrue();

    //Semana 8 - forma 1: consulta derivada (Spring arma la consulta a partir del nombre del método)
    public List<Producto> findByPrecioBetweenOrderByPrecioAsc(BigDecimal precioInf, BigDecimal precioSup);

    //Semana 8 - forma 2: consulta JPQL (se escribe sobre las clases y atributos de Java, no sobre las tablas)
    @Query(value = "SELECT p FROM Producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaJPQL(@Param("precioInf") BigDecimal precioInf, @Param("precioSup") BigDecimal precioSup);

    //Semana 8 - forma 3: consulta nativa SQL (se ejecuta tal cual en el motor de base de datos)
    @Query(nativeQuery = true,
            value = "SELECT * FROM producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaSQL(@Param("precioInf") BigDecimal precioInf, @Param("precioSup") BigDecimal precioSup);

    //Práctica 2 (consulta propia): productos con pocas existencias, para saber qué hay que reabastecer
    public List<Producto> findByExistenciasLessThanEqualOrderByExistenciasAsc(Integer existencias);
}
