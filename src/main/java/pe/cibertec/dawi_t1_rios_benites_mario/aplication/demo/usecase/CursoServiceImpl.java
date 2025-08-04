package pe.cibertec.dawi_t1_rios_benites_mario.aplication.demo.usecase;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.CursoModel;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.repository.CursoRepository;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.service.CursoService;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.CursoEntity;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    @Override
    public Optional<CursoModel> buscarCurso(Long id) {
        return cursoRepository.buscarId(id);
    }

    @Override
    public CursoModel guardarCurso() {
        CursoModel curso = new CursoModel();
        curso.setId(1L);
        curso.setNombre("Matemática");
        curso.setCreditos(4);

        return cursoRepository.guardar(curso);
    }

    @Override
    public List<CursoModel> listarCursos() {
        return cursoRepository.todosLosCursos();
    }

    @Override
    public Page<CursoEntity> listarCursosPaginado(Pageable pageable) {
        return null;
    }

    @Override
    public Page<CursoEntity> cursoEntityPage(Pageable pageable) {
        return cursoRepository.cursosPaginados(pageable);
    }

    @Override
    public Page<CursoEntity> buscarNombre(String nombre, Pageable pageable) {
        return cursoRepository.buscarPorNombre(nombre, pageable);
    }
}