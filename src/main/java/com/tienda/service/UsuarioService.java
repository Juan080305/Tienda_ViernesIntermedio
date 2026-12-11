package com.tienda.service;

import com.tienda.domain.Rol;
import com.tienda.domain.Usuario;
import com.tienda.repository.RolRepository;
import com.tienda.repository.UsuarioRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author jjtijerino
 */
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final FirebaseStorageService firebaseStorageService;

    @Transactional(readOnly = true)
    public List<Usuario> getUsuarios(boolean activo) {
        if (activo) {
            return usuarioRepository.findByActivoTrue();
        }
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuario(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuarioPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuarioPorUsernameYPassword(String username, String password) {
        return usuarioRepository.findByUsernameAndPassword(username, password);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> getUsuarioPorUsernameOCorreo(String username, String correo) {
        return usuarioRepository.findByUsernameOrCorreo(username, correo);
    }

    @Transactional(readOnly = true)
    public boolean existeUsuarioPorUsernameOCorreo(String username, String correo) {
        return usuarioRepository.existsByUsernameOrCorreo(username, correo);
    }

    /**
     * Guarda un usuario. Si es nuevo se le asigna el rol USER.
     *
     * @param usuario el usuario a guardar
     * @param imagenFile la fotografía (puede ser null o vacía)
     * @param encriptaClave true si la clave viene en texto plano y se debe encriptar con BCrypt
     */
    @Transactional
    public Usuario save(Usuario usuario, MultipartFile imagenFile, boolean encriptaClave) {
        boolean esNuevo = usuario.getIdUsuario() == null;
        if (!esNuevo) {
            //Si se modifica desde el formulario no vienen los roles ni (a veces) la clave: se conservan
            var actual = usuarioRepository.findById(usuario.getIdUsuario());
            if (actual.isPresent()) {
                usuario.setRoles(actual.get().getRoles());
                if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
                    usuario.setPassword(actual.get().getPassword());
                    encriptaClave = false; //ya estaba encriptada
                }
            }
        }
        if (encriptaClave) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        usuario = usuarioRepository.save(usuario);
        if (esNuevo) {
            asignarRol(usuario, "USER");
        }
        if (imagenFile != null && !imagenFile.isEmpty()) {
            try {
                String rutaImagen = firebaseStorageService.uploadImage(imagenFile, "usuario", usuario.getIdUsuario());
                usuario.setRutaImagen(rutaImagen);
                usuario = usuarioRepository.save(usuario);
            } catch (IOException e) {
                //Si la imagen falla el usuario igual queda guardado
            }
        }
        return usuario;
    }

    @Transactional
    public void delete(Integer idUsuario) {
        if (!usuarioRepository.existsById(idUsuario)) {
            throw new IllegalArgumentException("El usuario con ID " + idUsuario + " no existe.");
        }
        try {
            usuarioRepository.deleteById(idUsuario);
            usuarioRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar el usuario. Tiene datos asociados.", e);
        }
    }

    //Asigna un rol (por su nombre) a un usuario (por su username)
    @Transactional
    public void asignarRolPorUsername(String username, String rolStr) {
        var usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("El usuario " + username + " no existe."));
        asignarRol(usuario, rolStr);
    }

    //Semana 13: nombres de los roles que tiene un usuario
    @Transactional(readOnly = true)
    public List<String> getRolesNombres(String username) {
        var usuario = usuarioRepository.findByUsername(username);
        List<String> nombres = new ArrayList<>();
        if (usuario.isPresent()) {
            for (Rol rol : usuario.get().getRoles()) {
                nombres.add(rol.getRol());
            }
        }
        return nombres;
    }

    //Semana 13: quita un rol a un usuario
    @Transactional
    public void eliminarRol(String username, String rolStr) {
        var usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("El usuario " + username + " no existe."));
        Rol rolEliminar = null;
        for (Rol rol : usuario.getRoles()) {
            if (rol.getRol().equals(rolStr)) {
                rolEliminar = rol;
            }
        }
        if (rolEliminar != null) {
            usuario.getRoles().remove(rolEliminar);
        }
        usuarioRepository.save(usuario);
    }

    private void asignarRol(Usuario usuario, String rolStr) {
        Rol rol = rolRepository.findByRol(rolStr)
                .orElseThrow(() -> new IllegalArgumentException("El rol " + rolStr + " no existe."));
        usuario.getRoles().add(rol);
        usuarioRepository.save(usuario);
    }
}
