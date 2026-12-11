package com.tienda.controller;

import com.tienda.domain.Rol;
import com.tienda.repository.RolRepository;
import com.tienda.service.UsuarioService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//Semana 13: asignar y quitar roles a los usuarios (Seguridad > Permisos, solo ADMIN)
/**
 *
 * @author jjtijerino
 */
@Controller
@RequestMapping("/usuario_rol")
@RequiredArgsConstructor
public class UsuarioRolController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepository;
    private final MessageSource messageSource;

    @GetMapping("/mantenimiento")
    public String mantenimiento() {
        return "usuario_rol/mantenimiento";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam String username, Model model, RedirectAttributes redirectAttributes) {
        var usuario = usuarioService.getUsuarioPorUsername(username);
        if (usuario.isEmpty()) {
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("usuario.error01", null, Locale.getDefault()));
            return "redirect:/usuario_rol/mantenimiento";
        }
        var asignados = usuarioService.getRolesNombres(username);
        //Roles que todavía no tiene el usuario
        List<String> disponibles = new ArrayList<>();
        for (Rol rol : rolRepository.findAll()) {
            if (!asignados.contains(rol.getRol())) {
                disponibles.add(rol.getRol());
            }
        }
        model.addAttribute("usuario", usuario.get());
        model.addAttribute("rolesAsignados", asignados);
        model.addAttribute("rolesDisponibles", disponibles);
        return "usuario_rol/mantenimiento";
    }

    @PostMapping("/agregar")
    public String agregar(@RequestParam String username, @RequestParam String rol,
            RedirectAttributes redirectAttributes) {
        try {
            usuarioService.asignarRolPorUsername(username, rol);
            redirectAttributes.addFlashAttribute("todoOk",
                    messageSource.getMessage("mensaje.actualizado", null, Locale.getDefault()));
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("rol.error01", null, Locale.getDefault()));
        }
        redirectAttributes.addAttribute("username", username);
        return "redirect:/usuario_rol/buscar";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam String username, @RequestParam String rol,
            RedirectAttributes redirectAttributes) {
        try {
            usuarioService.eliminarRol(username, rol);
            redirectAttributes.addFlashAttribute("todoOk",
                    messageSource.getMessage("mensaje.eliminado", null, Locale.getDefault()));
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("usuario.error01", null, Locale.getDefault()));
        }
        redirectAttributes.addAttribute("username", username);
        return "redirect:/usuario_rol/buscar";
    }
}
