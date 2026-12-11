package com.tienda.controller;

import com.tienda.domain.Categoria;
import com.tienda.service.CategoriaService;
import jakarta.validation.Valid;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author jjtijerino
 */
@Controller
@RequestMapping("/categoria") //Atiende todas las rutas que comienzan con /categoria
@RequiredArgsConstructor
public class CategoriaController {

    //Se usa un servicio mediante inyección por constructor
    private final CategoriaService categoriaService;
    //Semana 4: para leer los textos de messages.properties desde el código
    private final MessageSource messageSource;

    //Atiende /categoria/listado
    @GetMapping("/listado")
    public String listado(Model model) {
        //false: se quieren todas las categorías (activas e inactivas) porque esto es un CRUD
        var categorias = categoriaService.getCategorias(false);
        //Se "inyectan" los datos al modelo para que la vista los pueda usar
        model.addAttribute("categorias", categorias);
        model.addAttribute("totalCategorias", categorias.size());
        return "categoria/listado";
    }

    //Atiende el formulario de la ventana modal (agregar y modificar)
    @PostMapping("/guardar")
    public String guardar(@Valid Categoria categoria, BindingResult bindingResult,
            @RequestParam(required = false) MultipartFile imagenFile,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) { //Falló alguna validación (@NotBlank, @Size)
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("categoria.error04", null, Locale.getDefault()));
            return "redirect:/categoria/listado";
        }
        try {
            categoriaService.save(categoria, imagenFile);
            redirectAttributes.addFlashAttribute("todoOk",
                    messageSource.getMessage("mensaje.actualizado", null, Locale.getDefault()));
        } catch (DataIntegrityViolationException e) { //La descripción es unique en la BD
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("categoria.error05", null, Locale.getDefault()));
        }
        return "redirect:/categoria/listado";
    }

    //Atiende la ventana de confirmación para eliminar
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer idCategoria, RedirectAttributes redirectAttributes) {
        String titulo = "todoOk";
        String detalle = "mensaje.eliminado";
        try {
            categoriaService.delete(idCategoria);
        } catch (IllegalArgumentException e) {
            titulo = "error"; // la categoría no existe
            detalle = "categoria.error01";
        } catch (IllegalStateException e) {
            titulo = "error"; // tiene productos asociados
            detalle = "categoria.error02";
        } catch (Exception e) {
            titulo = "error"; // cualquier otro error inesperado
            detalle = "categoria.error03";
        }
        redirectAttributes.addFlashAttribute(titulo, messageSource.getMessage(detalle, null, Locale.getDefault()));
        return "redirect:/categoria/listado";
    }
}
