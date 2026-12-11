package com.tienda.controller;

import com.tienda.service.CarritoService;
import com.tienda.service.ConstanteService;
import com.tienda.service.FacturaService;
import java.security.Principal;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//Semana 12: carrito de compras y facturación
/**
 *
 * @author jjtijerino
 */
@Controller
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;
    private final FacturaService facturaService;
    private final ConstanteService constanteService; //Semana 13: tipo de cambio
    private final MessageSource messageSource;

    private String mensaje(String clave) {
        return messageSource.getMessage(clave, null, Locale.getDefault());
    }

    @GetMapping("/carrito/listado")
    public String listado(Model model) {
        model.addAttribute("items", carritoService.getItems());
        var montoColones = carritoService.calcularTotal();
        model.addAttribute("carritoTotal", montoColones);
        //Semana 13: se muestra también el total en dólares usando la constante "dolar"
        model.addAttribute("montoColones", montoColones);
        model.addAttribute("montoDolares", constanteService.demeDolares(montoColones));
        return "carrito/listado";
    }

    //Se llama por AJAX desde las tarjetas: devuelve solo un fragmento que se pinta en #resultBlock
    @PostMapping("/carrito/agregar")
    public ModelAndView agregar(@RequestParam Integer idProducto) {
        try {
            carritoService.agregarProducto(idProducto);
            return new ModelAndView("carrito/fragmentos :: verCarrito");
        } catch (IllegalArgumentException | IllegalStateException e) {
            var mav = new ModelAndView("errores/fragmentos :: errorMensaje");
            mav.addObject("mensaje", e.getMessage());
            return mav;
        }
    }

    @GetMapping("/carrito/eliminar/{idProducto}")
    public String eliminar(@PathVariable Integer idProducto, RedirectAttributes redirectAttributes) {
        carritoService.eliminarItem(idProducto);
        redirectAttributes.addFlashAttribute("todoOk", mensaje("carrito.eliminado"));
        return "redirect:/carrito/listado";
    }

    @GetMapping("/carrito/modificar/{idProducto}")
    public String modificar(@PathVariable Integer idProducto, Model model) {
        var item = carritoService.buscarItem(idProducto);
        if (item.isEmpty()) {
            return "redirect:/carrito/listado";
        }
        model.addAttribute("item", item.get());
        return "carrito/modifica";
    }

    @PostMapping("/carrito/actualizar")
    public String actualizar(@RequestParam Integer idProducto, @RequestParam Integer cantidad,
            RedirectAttributes redirectAttributes) {
        try {
            carritoService.actualizarCantidad(idProducto, cantidad);
            redirectAttributes.addFlashAttribute("todoOk", mensaje("mensaje.actualizado"));
        } catch (IllegalArgumentException | IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", mensaje("carrito.error.actualizar"));
        }
        return "redirect:/carrito/listado";
    }

    //Requiere el rol USER (tabla ruta: /facturar/carrito)
    @GetMapping("/facturar/carrito")
    public String facturar(Principal principal, RedirectAttributes redirectAttributes) {
        try {
            var factura = carritoService.procesarCompra(principal.getName());
            redirectAttributes.addFlashAttribute("todoOk",
                    String.format(mensaje("carrito.facturacion.ok"), factura.getIdFactura()));
            return "redirect:/carrito/verFactura?idFactura=" + factura.getIdFactura();
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", mensaje("carrito.error.facturar") + " " + e.getMessage());
            return "redirect:/carrito/listado";
        }
    }

    @GetMapping("/carrito/verFactura")
    public String verFactura(@RequestParam Integer idFactura, Model model) {
        var factura = facturaService.getFacturaConVentas(idFactura);
        if (factura.isEmpty()) {
            return "redirect:/carrito/listado";
        }
        model.addAttribute("factura", factura.get());
        return "carrito/verFactura";
    }
}
