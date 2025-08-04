package pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.CursoModel;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.CursoEntity;

import java.util.List;
import java.util.Optional;

public interface CursoService {

    Optional<CursoModel> buscarCurso(Long cursoId);

    CursoModel guardarCurso();

    List<CursoModel> listarCursos();

    Page<CursoEntity> listarCursosPaginado(Pageable pageable);

    Page<CursoEntity> cursoEntityPage(Pageable pageable);

    Page<CursoEntity> buscarNombre(String nombre, Pageable pageable);
}