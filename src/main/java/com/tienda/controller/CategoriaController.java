package com.tienda.controller;

import com.tienda.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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

    //Atiende /categoria/listado
    @GetMapping("/listado")
    public String listado(Model model) {
        //false: se quieren todas las categorías (activas e inactivas) porque esto será un CRUD
        var categorias = categoriaService.getCategorias(false);
        //Se "inyectan" los datos al modelo para que la vista los pueda usar
        model.addAttribute("categorias", categorias);
        model.addAttribute("totalCategorias", categorias.size());
        return "categoria/listado";
    }
}
