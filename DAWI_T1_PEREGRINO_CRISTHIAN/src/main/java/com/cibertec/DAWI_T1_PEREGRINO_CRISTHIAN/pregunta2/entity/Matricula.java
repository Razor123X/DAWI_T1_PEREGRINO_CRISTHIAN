package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity 
public class Matricula { 
@Id 
private Long id; 
@ManyToOne 
private Alumno alumno; 
@ManyToOne 
private Curso curso; 
} 