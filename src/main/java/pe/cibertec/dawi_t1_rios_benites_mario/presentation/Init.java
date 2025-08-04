package pe.cibertec.dawi_t1_rios_benites_mario.presentation;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.CursoModel;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.service.CursoService;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.CursoEntity;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class Init {

    private final CursoService cursoService;

    @PostConstruct
    public void start() {
        List<CursoModel> lista = cursoService.listarCursos();
        lista.forEach(curso -> log.info("Curso sin paginar: {}", curso.toString()));

        Pageable pageable = PageRequest.of(0, 10); // página 0, 10 registros
        Page<CursoEntity> paginados = cursoService.listarCursosPaginado(pageable);
        paginados.forEach(curso -> log.info("Curso paginado: {}", curso.toString()));

        String nombreBuscado = "Java"; // puedes cambiar este filtro
        Pageable pageableSort = PageRequest.of(0, 10, Sort.by("nombre").ascending());
        Page<CursoEntity> filtrados = cursoService.buscarNombre(nombreBuscado, pageableSort);
        filtrados.forEach(curso -> log.info("Curso filtrado por nombre: {}", curso.toString()));
    }
}