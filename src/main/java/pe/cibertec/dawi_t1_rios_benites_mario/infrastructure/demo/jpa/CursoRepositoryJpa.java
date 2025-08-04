package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.jpa;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.CursoEntity;

import java.util.List;

@Repository
public interface CursoRepositoryJpa extends JpaRepository<CursoEntity, Long> {

    @Query("SELECT c FROM CursoEntity c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    List<CursoEntity> buscarNombreParcial(@Param("nombre") String nombre);

    Page<CursoEntity> buscarNombrePaginado(String nombre, Pageable pageable);
}

