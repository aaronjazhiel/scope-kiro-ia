package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PageParams {
    private Integer pageNumber;
    private Integer pageSize;
    private  String sort;
    private  String sortDir;
    private String descPrototipo;
    private String descFormato;
    private  String nombreNegocio;
    private Integer idPrototipo;
    private String tipo;
    private String descNegocio;
    private  String idFormato;
    private Integer estatus;
    private  Integer idCombo;
    private String combo;
    private  String descCatalogo;

}