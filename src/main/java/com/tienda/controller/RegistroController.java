package com.tienda.controller;

import com.tienda.domain.Usuario;
import com.tienda.service.RegistroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

//Semana 11: registro público de usuarios (la ruta /registro/** no requiere rol)
/**
 *
 * @author jjtijerino
 */
@Controller
@RequestMapping("/registro")
@RequiredArgsConstructor
public class RegistroController {

    private final RegistroService registroService;

    @GetMapping("/nuevo")
    public String nuevo(Model model, Usuario usuario) {
        return "registro/nuevo";
    }

    @GetMapping("/recordar")
    public String recordar(Model model, Usuario usuario) {
        return "registro/recordar";
    }

    @PostMapping("/crearUsuario")
    public String crearUsuario(Model model, Usuario usuario) {
        registroService.crearUsuario(model, usuario);
        return "registro/salida";
    }

    //Enlace que llega por correo
    @GetMapping("/activacion/{usuario}/{id}")
    public String activar(Model model, @PathVariable("usuario") String usuario, @PathVariable("id") String id) {
        registroService.activar(model, usuario, id);
        if (model.containsAttribute("usuario")) {
            return "registro/activa";
        }
        return "registro/salida";
    }

    @PostMapping("/activar")
    public String activar(Usuario usuario, @RequestParam(required = false) MultipartFile imagenFile) {
        registroService.activar(usuario, imagenFile);
        return "redirect:/login";
    }

    @PostMapping("/recordarUsuario")
    public String recordarUsuario(Model model, Usuario usuario) {
        registroService.recordarUsuario(model, usuario);
        return "registro/salida";
    }
}
