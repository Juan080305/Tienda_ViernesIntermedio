package com.tienda.repository;

import com.tienda.domain.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jjtijerino
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    //Para la autenticación: solo se permiten usuarios activos
    public Optional<Usuario> findByUsernameAndActivoTrue(String username);
}
