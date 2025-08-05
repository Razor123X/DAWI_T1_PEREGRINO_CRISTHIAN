package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta2.repository;

import com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta2.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    /**
     * Lista todas las matrículas asociadas a un alumno identificado por su email.
     * La comparación de email se hace sin distinguir mayúsculas o minúsculas.
     *
     * @param email email del alumno
     * @return lista de matrículas del alumno
     */
    @Query("SELECT m FROM Matricula m WHERE LOWER(m.alumno.email) = LOWER(:email)")
    List<Matricula> listarPorEmailAlumno(@Param("email") String email);
}