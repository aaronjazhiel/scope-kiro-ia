package com.walmart.mx.isd.scope.core.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.StringJoiner;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenericResponse<T> {
    private Integer code;
    private String message;
    private T result;

    @Override
    public String toString() {
        return new StringJoiner(", ", GenericResponse.class.getSimpleName() + "[", "]")
                .add("code=" + code)
                .add("message='" + message + "'")
                .add("result=" + (result instanceof Collection ? ((Collection<?>) result).size() : result ))
                .toString();
    }

}