package com.tienda.service;

import com.tienda.domain.EstadoFactura;
import com.tienda.domain.Factura;
import com.tienda.domain.Item;
import com.tienda.domain.Venta;
import com.tienda.repository.FacturaRepository;
import com.tienda.repository.ProductoRepository;
import com.tienda.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

//Semana 12: el carrito se guarda en la sesión HTTP (atributo "carrito") como una lista de Item
/**
 *
 * @author jjtijerino
 */
@Service
@RequiredArgsConstructor
public class CarritoService {

    private static final String ATRIBUTO_CARRITO = "carrito";

    private final HttpSession session;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;
    private final FacturaRepository facturaRepository;

    @SuppressWarnings("unchecked")
    public List<Item> getItems() {
        var carrito = (List<Item>) session.getAttribute(ATRIBUTO_CARRITO);
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute(ATRIBUTO_CARRITO, carrito);
        }
        return carrito;
    }

    public Optional<Item> buscarItem(Integer idProducto) {
        for (Item item : getItems()) {
            if (item.getProducto().getIdProducto().equals(idProducto)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    //Si el producto ya está en el carrito se suma 1, si no se agrega con cantidad 1
    @Transactional(readOnly = true)
    public void agregarProducto(Integer idProducto) {
        var producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new IllegalArgumentException("El producto no existe."));
        var item = buscarItem(idProducto);
        int cantidadDeseada = item.isPresent() ? item.get().getCantidad() + 1 : 1;
        if (producto.getExistencias() < cantidadDeseada) {
            throw new IllegalStateException("No hay suficientes existencias de " + producto.getDescripcion() + ".");
        }
        if (item.isPresent()) {
            item.get().setCantidad(cantidadDeseada);
        } else {
            getItems().add(new Item(producto, 1, producto.getPrecio()));
        }
        session.setAttribute(ATRIBUTO_CARRITO, getItems()); //se vuelve a poner para que la sesión registre el cambio
    }

    public void eliminarItem(Integer idProducto) {
        var items = getItems();
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProducto().getIdProducto().equals(idProducto)) {
                items.remove(i);
                break;
            }
        }
        session.setAttribute(ATRIBUTO_CARRITO, getItems());
    }

    @Transactional(readOnly = true)
    public void actualizarCantidad(Integer idProducto, int cantidad) {
        var item = buscarItem(idProducto)
                .orElseThrow(() -> new IllegalArgumentException("El producto no está en el carrito."));
        var producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new IllegalArgumentException("El producto no existe."));
        if (cantidad < 1 || cantidad > producto.getExistencias()) {
            throw new IllegalStateException("Cantidad no válida.");
        }
        item.setCantidad(cantidad);
        session.setAttribute(ATRIBUTO_CARRITO, getItems());
    }

    public int contarUnidades() {
        int unidades = 0;
        for (Item item : getItems()) {
            unidades += item.getCantidad();
        }
        return unidades;
    }

    public BigDecimal calcularTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : getItems()) {
            total = total.add(item.getSubTotal());
        }
        return total;
    }

    public void limpiarCarrito() {
        session.removeAttribute(ATRIBUTO_CARRITO);
    }

    //Crea la factura con sus ventas, rebaja las existencias y limpia el carrito (todo en una transacción)
    @Transactional
    public Factura procesarCompra(String username) {
        var usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Usuario autenticado no encontrado."));
        var items = getItems();
        if (items.isEmpty()) {
            throw new IllegalStateException("El carrito está vacío.");
        }
        Factura factura = new Factura();
        factura.setUsuario(usuario);
        factura.setFecha(LocalDateTime.now());
        factura.setEstado(EstadoFactura.Activa);
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : items) {
            var producto = productoRepository.findById(item.getProducto().getIdProducto())
                    .orElseThrow(() -> new IllegalStateException("Un producto del carrito ya no existe."));
            if (producto.getExistencias() < item.getCantidad()) {
                throw new IllegalStateException("No hay suficientes existencias de " + producto.getDescripcion() + ".");
            }
            producto.setExistencias(producto.getExistencias() - item.getCantidad());
            Venta venta = new Venta();
            venta.setFactura(factura);
            venta.setProducto(producto);
            venta.setPrecioHistorico(producto.getPrecio()); //se guarda el precio de hoy
            venta.setCantidad(item.getCantidad());
            factura.getVentas().add(venta);
            total = total.add(venta.getSubTotal());
        }
        factura.setTotal(total);
        factura = facturaRepository.save(factura);
        limpiarCarrito();
        return factura;
    }
}
