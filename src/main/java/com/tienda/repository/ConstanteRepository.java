package com.tienda.repository;

import com.tienda.domain.Constante;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface ConstanteRepository extends JpaRepository<Constante, Integer> {

    public Optional<Constante> findByAtributo(String atributo);
}
