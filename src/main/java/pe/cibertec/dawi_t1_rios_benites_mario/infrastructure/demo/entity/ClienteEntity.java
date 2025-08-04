package pe.cibertec.dawi_t1_rios_benites_mario.infrastructure.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cliente")
@PrimaryKeyJoinColumn(name = "id")
@Getter
@Setter
public class ClienteEntity extends PersonaEntity {

    @Column(name = "empresa")
    private String empresa;

    @Column(name = "telefono")
    private String telefono;
}
