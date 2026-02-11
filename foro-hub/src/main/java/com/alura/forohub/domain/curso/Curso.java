package com.alura.forohub.domain.curso;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cursos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String categoria;
    private Boolean activo;

    public Curso(String nombre, String categoria) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.activo = true;
    }
}
