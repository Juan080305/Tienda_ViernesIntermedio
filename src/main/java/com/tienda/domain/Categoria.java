package com.tienda.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

//Esta clase mapea la tabla categoria de la base de datos techshop
/**
 *
 * @author jjtijerino
 */
@Getter //Lombok genera los get sin ensuciar la clase
@Setter //Lombok genera los set
@Entity
@Table(name = "categoria")
public class Categoria implements Serializable {

    //Para poder serializar los objetos cuando viajan entre capas o por la red
    private static final long serialVersionUID = 1L;

    @Id //Es la llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //El valor lo asigna la BD (auto_increment)
    @Column(name = "id_categoria") //Solo para documentar, idCategoria = id_categoria
    private Integer idCategoria;

    //@Column informa hacia la base de datos, @NotBlank y @Size validan hacia las capas superiores
    @Column(unique = true, nullable = false, length = 50)
    @NotBlank
    @Size(max = 50)
    private String descripcion;

    @Column(length = 1024)
    @Size(max = 1024)
    private String rutaImagen;

    @Column(nullable = false)
    private boolean activo;

    // Semana 6: relación de uno a muchos con la clase Producto
    // Sin "cascade" ni "orphanRemoval" para evitar la propagación de operaciones.
    @OneToMany(mappedBy = "categoria")
    private List<Producto> productos;
}
