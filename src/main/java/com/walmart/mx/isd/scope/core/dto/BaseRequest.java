package com.walmart.mx.isd.scope.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
    @Data
    @SuperBuilder
    @AllArgsConstructor
    @NoArgsConstructor
    public class BaseRequest {
        @JsonIgnore
        private transient String ip;
        @JsonIgnore
        private transient String token;
    }
