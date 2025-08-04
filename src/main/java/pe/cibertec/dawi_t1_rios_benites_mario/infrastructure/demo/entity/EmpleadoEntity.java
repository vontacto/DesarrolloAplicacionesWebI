package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "empleado")
@PrimaryKeyJoinColumn(name = "id")
@Getter
@Setter
public class EmpleadoEntity extends PersonaEntity {

    @Column(name = "cargo")
    private String cargo;

    @Column(name = "salario")
    private Double salario;
}