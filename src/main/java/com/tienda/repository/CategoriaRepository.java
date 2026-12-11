package com.tienda.repository;

import com.tienda.domain.Categoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface CategoriaRepository
        extends JpaRepository<Categoria, Integer> {
    //JpaRepository ya trae programado el insert, update, delete y select (findAll, findById, save...)

    //Se crea una consulta derivada para recuperar solo los registros de las categorías activas
    //Equivale a: select * from categoria where activo = true
    public List<Categoria> findByActivoTrue();
}
