package com.walmart.mx.isd.scope.core.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LayoutsResponse {
    private Integer idLayouts;
    private Integer idPrototipo;
    private String layoutCad;
    private String layoutPdf;
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "dd/MM/YYYY - HH:mm:ss")
    private Date fechaCarga;
    private Integer idEstatus;
    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(pattern = "dd/MM/YYYY - HH:mm:ss")
    private Date ultimaModificacion;
    private String comentarios;
    private String flujoAprobacion;
    private String estadoAprobacion;
    private String rechazo;
    private String descEstatus;
    private String tipoSolicitud;

}
