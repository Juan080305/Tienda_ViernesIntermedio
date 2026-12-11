package com.tienda.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import lombok.Data;

//Semana 10: los roles ahora vienen de la base de datos (ADMIN, VENDEDOR, USER)
/**
 *
 * @author jjtijerino
 */
@Data
@Entity
@Table(name = "rol")
public class Rol implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Integer idRol;

    @Column(unique = true, nullable = false, length = 25)
    @NotBlank
    @Size(max = 25)
    private String rol;
}
