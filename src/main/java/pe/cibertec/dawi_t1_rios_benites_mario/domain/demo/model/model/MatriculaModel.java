package pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class MatriculaModel {
    private Long id;
    private Long alumnoId;
    private Long cursoId;
}
