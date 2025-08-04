package pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.CursoModel;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.CursoEntity;

import java.util.List;
import java.util.Optional;

public interface CursoRepository {
    Optional<CursoModel> buscarId(Long id);

    List<CursoModel> todosLosCursos();

    CursoModel guardar(CursoModel model);


    Page<CursoEntity> cursosPaginados(Pageable pageable);

    Page<CursoEntity> buscarPorNombre(String nombre, Pageable pageable);
}

