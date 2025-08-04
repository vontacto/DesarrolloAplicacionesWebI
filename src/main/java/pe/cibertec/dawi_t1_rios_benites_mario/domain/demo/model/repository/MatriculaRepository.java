package pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.MatriculaModel;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.MatriculaEntity;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository {
    Optional<MatriculaModel> buscarId(Long id);

    List<MatriculaModel> listarTodos();

    List<MatriculaModel> listarTodas();

    MatriculaModel guardar(MatriculaModel model);

    Page<MatriculaEntity> listarEmailAlumno(String email, Pageable pageable);

    Page<MatriculaEntity> buscarEmail(String email, Pageable pageable);

    Page<MatriculaEntity> matriculasPage(Pageable pageable);
}

