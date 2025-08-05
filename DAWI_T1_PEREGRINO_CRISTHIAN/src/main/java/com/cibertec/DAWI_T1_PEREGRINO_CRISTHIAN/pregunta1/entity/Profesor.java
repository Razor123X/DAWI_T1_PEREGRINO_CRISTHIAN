package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta1.entity;

import jakarta.persistence.Entity;

@Entity
public class Profesor extends Persona {

    private String especialidad;   // Especialidad del profesor, solo aplica a profesores
    private int horasDictadas;     // Cantidad de horas dictadas, relevante solo para profesores

    // Estos atributos no se ponen en Persona porque no todos los tipos de persona los tienen.
}
