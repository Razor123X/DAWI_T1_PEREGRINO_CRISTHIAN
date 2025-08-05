package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta1.entity;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED) // Permite herencia en JPA
public abstract class Persona {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id; // Identificador único para cada persona

   private String nombre; // Nombre de la persona, común a todos los tipos
   private String dni;    // DNI, documento de identidad, común a todos los tipos

   // Los atributos aquí son generales y aplican a cualquier persona de la institución.
}
