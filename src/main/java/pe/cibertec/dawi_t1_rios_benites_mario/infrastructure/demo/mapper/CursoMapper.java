package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.mapper;


import pe.cibertec.dawi_t1_rios_benites_mario.domain.demo.model.model.CursoModel;
import pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity.CursoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CursoMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "creditos", source = "creditos")
    CursoModel cursoMap(CursoEntity entity);

    CursoModel toModel(CursoEntity cursoEntity);

    CursoEntity toEntity(CursoModel model);
}