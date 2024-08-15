package com.walmart.mx.isd.scope.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "SC_FORMATOS_NEGOCIO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormatoNegocioModel {
    private static final long serialVersionUID = -3847964287978550411L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FORMATO")
    private Integer idFormato;

    @Column(name = "ID_NEGOCIO")
    private Integer idNegocio;

    @OneToOne
    @JoinColumn(name = "ID_NEGOCIO", referencedColumnName = "ID_NEGOCIO ", insertable = false, updatable = false)
    private NegocioModel negocioModel;

    @Column(name = "DESC_FORMATO")
    private String descFormato;

    @Column(name = "ESTATUS")
    private Integer estatus;


}
