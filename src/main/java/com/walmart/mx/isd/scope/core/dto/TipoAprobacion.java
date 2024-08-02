package com.walmart.mx.isd.scope.core.dto;

public enum TipoAprobacion {
    COMPONENTES(3), TELCO_TELEFONIA(4), GUIAS_MECANICAS(5), PROTOTIPOS(6);

    private final int idAprobacion;

    TipoAprobacion(int idAprobacion) {
        this.idAprobacion = idAprobacion;
    }

    public int getIdAprobacion(){
        return this.idAprobacion;
    }
}