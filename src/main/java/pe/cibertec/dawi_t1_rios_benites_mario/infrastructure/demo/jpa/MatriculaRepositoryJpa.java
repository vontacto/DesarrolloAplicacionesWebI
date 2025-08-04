package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.jpa;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.MatriculaEntity;

import java.util.List;

@Repository
public interface MatriculaRepositoryJpa extends JpaRepository<MatriculaEntity, Long> {

    @Query("SELECT m FROM MatriculaEntity m WHERE LOWER(m.alumno.email) = LOWER(:email)")
    List<MatriculaEntity> listarEmailAlumno(@Param("email") String email);

    Page<MatriculaEntity> buscarEmailAlumno(String email, Pageable pageable);
}
