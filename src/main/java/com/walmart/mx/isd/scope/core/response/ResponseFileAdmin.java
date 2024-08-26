package com.walmart.mx.isd.scope.core.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseFileAdmin {
    String nombre;
    byte[] file;

}
