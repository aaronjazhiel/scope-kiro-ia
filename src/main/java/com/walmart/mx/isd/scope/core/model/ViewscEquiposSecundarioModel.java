package com.walmart.mx.isd.scope.core.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


@Entity
@Table(name = "SC_EQUIPOS_SECUNDARIO_VW")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewscEquiposSecundarioModel {
 @Id
 @Column(name = "ID_CATALOGO")
 private Integer idCatalogo;

 @Column(name = "ID_PROTOTIPO")
 private Integer idPrototipo;

 @Column(name = "EQUIPO")
 private String equipo;

 @Column(name = "TIPO")
 private String tipo;

 @Column(name = "UBICACION")
 private String ubicacion;

 @Column(name = "IMAGEN_CONFIGURACION")
 private String imagenConfiguracion;

 @Column(name = "OPCION")
 private String opcion;

 @Column(name = "MODELO_NUMERO_PARTE")
 private String modeloNumeroParte;

 @Column(name = "RESPONSABLE_TI")
 private String responsableIt;

 @Column(name = "PROVEEDOR")
 private String proveedor;

 @Column(name = "DESCRIPCION")
 private String descripcion;

 @Column(name = "CANTIDAD_DISPOSITIVO")
 private Integer cantidadDispositivo;

 @Column(name = "ULTIMA_MODIFICACION")
 @JsonFormat(pattern = "dd/MM/YYYY - HH:mm:ss")
 private Date ultimaModificacion;

 @Column(name = "ID_TIPO")
 private Integer idTipo;

 @Column(name = "ESTATUS")
 private Integer estatus;

 @Column(name = "ID_PRINCIPAL")
 private Integer idprincipal;


}
