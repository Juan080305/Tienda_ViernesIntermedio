package com.tienda.service;

import com.tienda.domain.Categoria;
import com.tienda.repository.CategoriaRepository;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author jjtijerino
 */
@Service
@RequiredArgsConstructor //Lombok crea el constructor con los atributos final (inyección)
public class CategoriaService {

    //Se enlaza con el repositorio por medio de CategoriaRepository
    private final CategoriaRepository categoriaRepository;
    //Semana 4: para subir las imágenes a Firebase Storage
    private final FirebaseStorageService firebaseStorageService;

    //Transacción de solo lectura, mejora el desempeño de la base de datos
    @Transactional(readOnly = true)
    public List<Categoria> getCategorias(boolean activo) {
        if (activo) { //Solo quiero las categorías activas...
            return categoriaRepository.findByActivoTrue();
        } else { //Quiero todas las categorías
            return categoriaRepository.findAll();
        }
    }

    //Recupera una categoría por su id (Optional porque puede no existir)
    @Transactional(readOnly = true)
    public Optional<Categoria> getCategoria(Integer idCategoria) {
        return categoriaRepository.findById(idCategoria);
    }

    //Inserta (si no tiene id) o actualiza (si tiene id) la categoría
    @Transactional
    public void save(Categoria categoria, MultipartFile imagenFile) {
        categoria = categoriaRepository.save(categoria);
        if (imagenFile != null && !imagenFile.isEmpty()) { //Si no está vacío... pasaron una imagen...
            try {
                String rutaImagen = firebaseStorageService.uploadImage(
                        imagenFile, "categoria",
                        categoria.getIdCategoria());
                categoria.setRutaImagen(rutaImagen);
                categoriaRepository.save(categoria);
            } catch (IOException e) {
                //Si la imagen no se pudo subir, la categoría igual queda guardada
            }
        }
    }

    @Transactional
    public void delete(Integer idCategoria) {
        // Verifica si la categoría existe antes de intentar eliminarla
        if (!categoriaRepository.existsById(idCategoria)) {
            // Lanza una excepción para indicar que la categoría no fue encontrada
            throw new IllegalArgumentException("La categoría con ID " + idCategoria + " no existe.");
        }
        try {
            categoriaRepository.deleteById(idCategoria);
            categoriaRepository.flush(); //Fuerza el delete para detectar ya las llaves foráneas
        } catch (DataIntegrityViolationException e) {
            // Lanza una nueva excepción para encapsular el problema de integridad de datos
            throw new IllegalStateException("No se puede eliminar la categoría. Tiene productos asociados.", e);
        }
    }
}
