package com.tienda.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import lombok.Data;

//Semana 10: cada ruta indica si requiere un rol y cuál; así la seguridad se administra desde la BD
/**
 *
 * @author jjtijerino
 */
@Data
@Entity
@Table(name = "ruta")
public class Ruta implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ruta")
    private Integer idRuta;

    @Column(nullable = false, length = 255)
    @NotBlank
    @Size(max = 255)
    private String ruta;

    @Column(name = "requiere_rol", nullable = false)
    private boolean requiereRol;

    //EAGER porque al armar la seguridad se ocupa el rol de cada ruta de inmediato
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_rol")
    private Rol rol;
}
