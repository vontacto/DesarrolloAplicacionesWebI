package pe.cibertec.dawi_t1_rios_benites_mario.aplication.demo.usecase;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.MatriculaModel;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.repository.MatriculaRepository;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.service.MatriculaService;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.MatriculaEntity;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MatriculaServiceImpl implements MatriculaService {

    private final MatriculaRepository matriculaRepository;

    @Override
    public Optional<MatriculaModel> buscarMatricula(Long id) {
        return matriculaRepository.buscarId(id);
    }

    @Override
    public MatriculaModel guar(MatriculaModel model) {
        return matriculaRepository.guardar(model);
    }

    @Override
    public MatriculaModel guardarMatricula() {
        return null;
    }

    @Override
    public List<MatriculaModel> listarMatriculas() {
        return matriculaRepository.listarTodos();
    }

    @Override
    public Page<MatriculaEntity> buscarPorEmailAlumno(String email, Pageable pageable) {
        return null;
    }

    @Override
    public Page<MatriculaEntity> matriculasPaginadas(Pageable pageable) {
        return matriculaRepository.matriculasPage(pageable);
    }
}
