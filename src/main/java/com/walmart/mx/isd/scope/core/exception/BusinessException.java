package com.walmart.mx.isd.scope.core.exception;

import lombok.Data;

@Data
public class BusinessException extends Exception{
    private Integer code;

    public BusinessException(String message){
        super(message);
        this.code = -1;
    }

    public BusinessException(Integer code, String message){
        super(message);
        this.code = code;
    }

}