
package com.rentadmin.entity;

import com.rentadmin.enums.EstadoLocal;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "locales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Local {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 200)
    private String direccion;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal areaM2;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioMensual;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoLocal estado = EstadoLocal.DISPONIBLE;
}

