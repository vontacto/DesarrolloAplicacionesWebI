package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.CursoModel;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.repository.CursoRepository;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.CursoEntity;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.jpa.CursoRepositoryJpa;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.mapper.CursoMapper;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CursoRepositoryImpl implements CursoRepository {

    private final CursoRepositoryJpa cursoRepositoryJpa;
    private final CursoMapper cursoMapper;

    @Override
    public Optional<CursoModel> buscarId(Long cursoId) {
        return cursoRepositoryJpa.findById(cursoId)
                .map(cursoMapper::toModel);
    }

    @Override
    public List<CursoModel> todosLosCursos() {
        return cursoRepositoryJpa.findAll()
                .stream()
                .map(cursoMapper::toModel)
                .toList();
    }

    @Override
    public CursoModel guardar(CursoModel model) {
        CursoEntity entity = cursoMapper.toEntity(model);
        CursoEntity saved = cursoRepositoryJpa.save(entity);
        return cursoMapper.toModel(saved);
    }

    @Override
    public Page<CursoEntity> cursosPaginados(Pageable pageable) {
        return cursoRepositoryJpa.findAll(pageable);
    }

    @Override
    public Page<CursoEntity> buscarPorNombre(String nombre, Pageable pageable) {
        return cursoRepositoryJpa.buscarNombrePaginado(nombre, pageable);
    }
}
