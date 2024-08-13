package com.walmart.mx.isd.scope.core.response;

import java.util.Date;

public interface CatalogResponse {
    Long getIdCatalogo();
    Long getIdPrototipo();
    String getEquipo();
    String getTipo();
    String getUbicacion();
    String getImagenConfiguracion();
    String getOpcion();
    String getModeloNumeroParte();
    String getResponsableIt();
    String getProveedor();
    String getDescripcion();
    Long getCantidadDispositivo();
    Date getUltimaModificacion();
}



