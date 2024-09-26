package com.walmart.mx.isd.scope.core.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFColor;

import java.io.InputStream;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TipoScopeRequest {
    private int pictureIdx;
    private  XSSFColor color;


}

