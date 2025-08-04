package pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.MatriculaModel;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.MatriculaEntity;

import java.util.List;
import java.util.Optional;

public interface MatriculaService {

    Optional<MatriculaModel> buscarMatricula(Long id);

    MatriculaModel guar(MatriculaModel model);

    MatriculaModel guardarMatricula();

    List<MatriculaModel> listarMatriculas();

    Page<MatriculaEntity> buscarPorEmailAlumno(String email, Pageable pageable);

    Page<MatriculaEntity> matriculasPaginadas(Pageable pageable);
}