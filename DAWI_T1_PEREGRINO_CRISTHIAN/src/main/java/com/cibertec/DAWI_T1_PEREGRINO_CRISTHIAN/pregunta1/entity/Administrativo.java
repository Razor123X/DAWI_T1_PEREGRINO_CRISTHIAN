package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta1.entity;

import jakarta.persistence.Entity;

@Entity
public class Administrativo extends Persona {

   private String area;                // Área administrativa donde trabaja, solo para administrativos
   private boolean esContratoIndefinido; // Indica si el contrato es indefinido, relevante solo para administrativos

   // Estos atributos son específicos de administrativos, por eso no están en Persona.
}
