package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta1.entity;

import jakarta.persistence.Entity;

@Entity
public class Mantenimiento extends Persona {

    private String especialidad;        // Tipo de especialidad en mantenimiento, solo para este personal
    private int duracionTurnoHoras;     // Duración del turno en horas, solo aplica a mantenimiento

    // Estos atributos son propios del personal de mantenimiento.
}
