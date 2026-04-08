package com.felipe.FixNowPrueba.model;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Incidencia {
    private Long id;
    private String titulo;
    private String descripcion;
    private String usuarioReportante;
    private LocalDate fechaRegistro;
    private Estado estado;
    private Prioridad prioridad;

}
