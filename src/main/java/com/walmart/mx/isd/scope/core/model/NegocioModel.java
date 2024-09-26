package com.walmart.mx.isd.scope.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SC_NEGOCIOS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NegocioModel {

    private static final long serialVersionUID = -4224496478249683480L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_NEGOCIO")
    private Integer idNegocio;

    @Column(name = "DESC_NEGOCIO")
    private String descNegocio;

    @Column(name = "ESTATUS")
    private Integer estatus;
}