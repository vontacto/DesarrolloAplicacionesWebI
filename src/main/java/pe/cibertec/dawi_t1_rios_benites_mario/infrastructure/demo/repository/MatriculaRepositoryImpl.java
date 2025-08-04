package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.MatriculaModel;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.repository.MatriculaRepository;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.MatriculaEntity;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.jpa.MatriculaRepositoryJpa;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.mapper.MatriculaMapper;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MatriculaRepositoryImpl implements MatriculaRepository {

    private final MatriculaRepositoryJpa matriculaRepositoryJpa;
    private final MatriculaMapper matriculaMapper;

    @Override
    public Optional<MatriculaModel> buscarId(Long id) {
        return matriculaRepositoryJpa.findById(id)
                .map(matriculaMapper::toModel);
    }

    @Override
    public List<MatriculaModel> listarTodos() {
        return List.of();
    }

    @Override
    public List<MatriculaModel> listarTodas() {
        return matriculaRepositoryJpa.findAll()
                .stream()
                .map(matriculaMapper::toModel)
                .toList();
    }

    @Override
    public MatriculaModel guardar(MatriculaModel model) {
        MatriculaEntity entity = matriculaMapper.toEntity(model);
        MatriculaEntity saved = matriculaRepositoryJpa.save(entity);
        return matriculaMapper.toModel(saved);
    }

    @Override
    public Page<MatriculaEntity> listarEmailAlumno(String email, Pageable pageable) {
        return null;
    }

    @Override
    public Page<MatriculaEntity> buscarEmail(String email, Pageable pageable) {
        return matriculaRepositoryJpa.buscarEmailAlumno(email, pageable);
    }

    @Override
    public Page<MatriculaEntity> matriculasPage(Pageable pageable) {
        return null;
    }
}