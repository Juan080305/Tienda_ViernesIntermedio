package com.tienda.service;

import com.tienda.domain.Usuario;
import jakarta.mail.MessagingException;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

//Semana 11: lógica del registro de usuarios nuevos, su activación por correo y "recordar contraseña"
/**
 *
 * @author jjtijerino
 */
@Service
@RequiredArgsConstructor
public class RegistroService {

    private final CorreoService correoService;
    private final UsuarioService usuarioService;
    private final MessageSource messageSource;
    //Semana 13: la dirección del sitio ya no está en application.properties, es una constante de la BD
    private final ConstanteService constanteService;

    private String getServidor() {
        return constanteService.demeValor("servidor.http");
    }

    private String mensaje(String clave) {
        return messageSource.getMessage(clave, null, Locale.getDefault());
    }

    //Se llama desde el enlace del correo: si el username y la clave temporal coinciden se puede activar
    @Transactional(readOnly = true)
    public Model activar(Model model, String username, String clave) {
        var usuario = usuarioService.getUsuarioPorUsernameYPassword(username, clave);
        if (usuario.isPresent()) {
            model.addAttribute("usuario", usuario.get());
        } else {
            model.addAttribute("titulo", mensaje("registro.activar"));
            model.addAttribute("mensaje", mensaje("registro.activar.error"));
        }
        return model;
    }

    //El usuario escogió su contraseña (y opcionalmente su foto): se encripta y queda activo
    @Transactional
    public void activar(Usuario usuario, MultipartFile imagenFile) {
        usuario.setActivo(true);
        usuarioService.save(usuario, imagenFile, true);
    }

    @Transactional
    public Model crearUsuario(Model model, Usuario usuario) {
        String texto;
        if (!usuarioService.existeUsuarioPorUsernameOCorreo(usuario.getUsername(), usuario.getCorreo())) {
            String clave = demeClave();
            usuario.setPassword(clave); //clave temporal, se reemplaza al activar
            usuario.setActivo(false);
            usuarioService.save(usuario, null, false);
            try {
                enviaCorreoActivar(usuario, clave);
                texto = String.format(mensaje("registro.mensaje.activacion.ok"), usuario.getCorreo());
            } catch (MessagingException | RuntimeException e) {
                texto = mensaje("registro.registrado.nocorreo");
            }
        } else {
            texto = String.format(mensaje("registro.mensaje.usuario.o.correo"),
                    usuario.getUsername(), usuario.getCorreo());
        }
        model.addAttribute("titulo", mensaje("registro.activar"));
        model.addAttribute("mensaje", texto);
        return model;
    }

    @Transactional
    public Model recordarUsuario(Model model, Usuario usuario) {
        String texto;
        var usuario2 = usuarioService.getUsuarioPorUsernameOCorreo(usuario.getUsername(), usuario.getCorreo());
        if (usuario2.isPresent()) {
            var u = usuario2.get();
            String clave = demeClave();
            u.setPassword(clave);
            u.setActivo(false);
            usuarioService.save(u, null, false);
            try {
                enviaCorreoRecordar(u, clave);
                texto = String.format(mensaje("registro.mensaje.recordar.ok"), u.getCorreo());
            } catch (MessagingException | RuntimeException e) {
                texto = mensaje("registro.nocorreo");
            }
        } else {
            texto = String.format(mensaje("registro.mensaje.usuario.o.correo"),
                    usuario.getUsername(), usuario.getCorreo());
        }
        model.addAttribute("titulo", mensaje("registro.recordar.us"));
        model.addAttribute("mensaje", texto);
        return model;
    }

    //Genera una clave aleatoria de 40 caracteres que viaja en el enlace del correo
    private String demeClave() {
        String tira = "ABCDEFGHIJKLMNOPQRSTUXYZabcdefghijklmnopqrstuvwxyz0123456789_";
        String clave = "";
        for (int i = 0; i < 40; i++) {
            clave += tira.charAt((int) (Math.random() * tira.length()));
        }
        return clave;
    }

    private void enviaCorreoActivar(Usuario usuario, String clave) throws MessagingException {
        String texto = String.format(mensaje("registro.correo.activar"),
                usuario.getNombre(), usuario.getApellidos(), getServidor(), usuario.getUsername(), clave);
        correoService.enviarCorreoHtml(usuario.getCorreo(), mensaje("registro.mensaje.activacion"), texto);
    }

    private void enviaCorreoRecordar(Usuario usuario, String clave) throws MessagingException {
        String texto = String.format(mensaje("registro.correo.recordar"),
                usuario.getNombre(), usuario.getApellidos(), getServidor(), usuario.getUsername(), clave);
        correoService.enviarCorreoHtml(usuario.getCorreo(), mensaje("registro.mensaje.recordar"), texto);
    }
}
