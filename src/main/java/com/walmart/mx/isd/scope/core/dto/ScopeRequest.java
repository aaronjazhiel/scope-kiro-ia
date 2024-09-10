package com.walmart.mx.isd.scope.core.dto;

import com.walmart.mx.isd.scope.core.model.ScCatalogosAdministracionModel;
import com.walmart.mx.isd.scope.core.model.ScHistorialComentario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Slf4j
@Data
public class ScopeRequest {

    private Integer idLayout;
    private  String usuarioPropietario;
    private  Integer idPrototipo;
    private  Integer idFormato;
    private  String descNegocio;
    private  String nombreNegocio;
    private  List<ScCatalogosAdministracionModel> catalogo;
    private List<ScHistorialComentario> comentarios ;

}
