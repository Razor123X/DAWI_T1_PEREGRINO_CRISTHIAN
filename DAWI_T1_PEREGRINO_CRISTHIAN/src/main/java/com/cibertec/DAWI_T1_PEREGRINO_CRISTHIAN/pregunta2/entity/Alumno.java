package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class Alumno { 
   @Id 
private Long id; 
private String nombre; 
private String email; 
}