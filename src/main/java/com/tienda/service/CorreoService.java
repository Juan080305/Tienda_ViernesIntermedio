package com.tienda.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

//Semana 11: servicio para enviar correos en formato HTML (activación y recuperación de cuentas)
/**
 *
 * @author jjtijerino
 */
@Service
@RequiredArgsConstructor
public class CorreoService {

    private final JavaMailSender mailSender;

    public void enviarCorreoHtml(String para, String asunto, String contenidoHtml) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setTo(para);
        helper.setSubject(asunto);
        helper.setText(contenidoHtml, true); //true = el texto es HTML
        mailSender.send(message);
    }
}
