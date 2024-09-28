package com.walmart.mx.isd.scope.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScopeResponse {
    private String nombre;
    private byte[] file;
}
