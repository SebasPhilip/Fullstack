package com.bibliotecatecedu.bibliotecatecedu.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Entity
@Table(name= "Libro")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column (nullable=false)
    private String titulo;
    @Column (nullable = false)
    private String nombreAutor;
    @Column (nullable = false)
    private String editorial;
    @Column(nullable = false)
    private Date fechaLanzamiento;
    @Column(nullable = false)
    private Date fechaEdicion;


}
