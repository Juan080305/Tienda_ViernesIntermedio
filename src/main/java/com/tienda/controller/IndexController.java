package com.tienda.controller;

import com.tienda.service.CategoriaService;
import com.tienda.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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

    //Semana 8: el método /consultas/{idCategoria} se trasladó a ConsultaController
}
