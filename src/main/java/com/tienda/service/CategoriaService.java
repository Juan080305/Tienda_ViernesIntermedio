package com.tienda.service;

import com.tienda.domain.Categoria;
import com.tienda.repository.CategoriaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author jjtijerino
 */
@Service
@RequiredArgsConstructor //Lombok crea el constructor con los atributos final (inyección)
public class CategoriaService {

    //Se enlaza con el repositorio por medio de CategoriaRepository
    private final CategoriaRepository categoriaRepository;

    //Transacción de solo lectura, mejora el desempeño de la base de datos
    @Transactional(readOnly = true)
    public List<Categoria> getCategorias(boolean activo) {
        if (activo) { //Solo quiero las categorías activas...
            return categoriaRepository.findByActivoTrue();
        } else { //Quiero todas las categorías
            return categoriaRepository.findAll();
        }
    }
}
