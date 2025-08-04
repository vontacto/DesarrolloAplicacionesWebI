package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.MatriculaModel;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.MatriculaEntity;

@Mapper(componentModel = "spring")
public interface MatriculaMapper {

    @Mapping(target = "alumno.id", source = "alumnoId")
    @Mapping(target = "curso.id", source = "cursoId")
    MatriculaEntity toEntity(MatriculaModel model);

    @Mapping(target = "alumnoId", source = "alumno.id")
    @Mapping(target = "cursoId", source = "curso.id")
    MatriculaModel toModel(MatriculaEntity entity);
}