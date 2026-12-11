package com.tienda.controller;

import com.tienda.service.CategoriaService;
import com.tienda.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 *
 * @author jjtijerino
 */
@Controller
@RequiredArgsConstructor //Las últimas versiones de Spring recomiendan final + constructor en lugar de @Autowired
public class IndexController {

    //Se debe comunicar con la capa de servicio
    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    @GetMapping("/")
    public String cargarPaginaInicio(Model model) {
        var productos = productoService.getProductos(true);
        model.addAttribute("productos", productos);
        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        return "index";
    }

    @GetMapping("/consultas/{idCategoria}")
    public String listado(@PathVariable("idCategoria") Integer idCategoria, Model model) {
        model.addAttribute("idCategoriaActual", idCategoria);
        var categoriaOptional = categoriaService.getCategoria(idCategoria);
        if (categoriaOptional.isEmpty()) {
            //Puede ser que no exista la categoría buscada...
            model.addAttribute("productos", java.util.Collections.emptyList());
        } else {
            //Gracias a la asociación @OneToMany la categoría ya trae sus productos
            var productos = categoriaOptional.get().getProductos();
            model.addAttribute("productos", productos);
        }
        var categorias = categoriaService.getCategorias(true);
        model.addAttribute("categorias", categorias);
        return "index";
    }
}
