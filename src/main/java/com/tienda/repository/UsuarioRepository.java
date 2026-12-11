package com.tienda.repository;

import com.tienda.domain.Usuario;
import java.util.List;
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

    //Semana 11: consultas derivadas para el CRUD y el registro de usuarios
    public List<Usuario> findByActivoTrue();

    public Optional<Usuario> findByUsername(String username);

    public Optional<Usuario> findByUsernameAndPassword(String username, String password);

    public Optional<Usuario> findByUsernameOrCorreo(String username, String correo);

    public boolean existsByUsernameOrCorreo(String username, String correo);
}
