package com.walmart.mx.isd.scope.core.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SC_GRUPOS")
@Data
public class GrupoModel {
    @Id
    @Column(name = "ID_GRUPO")
    private Integer idGrupo;

    @Column(name = "DESC_GRUPO")
    private String descGrupo;

    @Column(name = "CLAVE")
    private String clave;

    @Column(name = "PRIORIDAD")
    private Integer prioridad;
}
