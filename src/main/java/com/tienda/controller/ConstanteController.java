package com.tienda.controller;

import com.tienda.domain.Constante;
import com.tienda.service.ConstanteService;
import jakarta.validation.Valid;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//Semana 13: mantenimiento de constantes (solo ADMIN, ruta /constante/**)
/**
 *
 * @author jjtijerino
 */
@Controller
@RequestMapping("/constante")
@RequiredArgsConstructor
public class ConstanteController {

    private final ConstanteService constanteService;
    private final MessageSource messageSource;

    private String mensaje(String clave) {
        return messageSource.getMessage(clave, null, Locale.getDefault());
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var constantes = constanteService.getConstantes();
        model.addAttribute("constantes", constantes);
        model.addAttribute("totalConstantes", constantes.size());
        model.addAttribute("constante", new Constante());
        return "constante/listado";
    }

    @GetMapping("/modificar/{idConstante}")
    public String modificar(@PathVariable Integer idConstante, Model model, RedirectAttributes redirectAttributes) {
        var constante = constanteService.getConstante(idConstante);
        if (constante.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", mensaje("constante.error01"));
            return "redirect:/constante/listado";
        }
        model.addAttribute("constante", constante.get());
        return "constante/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid Constante constante, BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", mensaje("constante.error04"));
            return "redirect:/constante/listado";
        }
        try {
            constanteService.save(constante);
            redirectAttributes.addFlashAttribute("todoOk", mensaje("mensaje.actualizado"));
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", mensaje("constante.error05"));
        }
        return "redirect:/constante/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer idConstante, RedirectAttributes redirectAttributes) {
        String titulo = "todoOk";
        String detalle = "mensaje.eliminado";
        try {
            constanteService.delete(idConstante);
        } catch (IllegalArgumentException e) {
            titulo = "error";
            detalle = "constante.error01";
        } catch (IllegalStateException e) {
            titulo = "error";
            detalle = "constante.error02";
        } catch (Exception e) {
            titulo = "error";
            detalle = "constante.error03";
        }
        redirectAttributes.addFlashAttribute(titulo, mensaje(detalle));
        return "redirect:/constante/listado";
    }
}
