package com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta2.repository;

import com.cibertec.DAWI_T1_PEREGRINO_CRISTHIAN.pregunta2.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    /**
     * Busca cursos cuyo nombre contenga el texto proporcionado (búsqueda parcial).
     * Se ignora mayúsculas y minúsculas gracias a LOWER().
     *
     * @param nombreParcial texto a buscar dentro del nombre del curso
     * @return lista de cursos que coincidan parcialmente
     */
    @Query("SELECT c FROM Curso c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombreParcial, '%'))")
    List<Curso> buscarPorNombreParcial(@Param("nombreParcial") String nombreParcial);

    /**
     * Variante con paginación y ordenamiento.
     *
     * @param nombreParcial texto parcial del nombre del curso
     * @param pageable configuración de página y ordenamiento
     * @return página de cursos encontrados
     */
    @Query("SELECT c FROM Curso c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombreParcial, '%'))")
    Page<Curso> buscarPorNombreParcial(@Param("nombreParcial") String nombreParcial, Pageable pageable);
}