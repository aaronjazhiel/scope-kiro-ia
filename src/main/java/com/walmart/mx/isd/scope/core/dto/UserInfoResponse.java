package com.walmart.mx.isd.scope.core.dto;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//DTO encargado de admininstrar los datos de inicio de sesion de los usuarios y su rol
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_DEFAULT)
public class UserInfoResponse implements Serializable {

  private static final long serialVersionUID = -5362563344130714731L;
  
  private List<String> grupo;

  private String username;

  private String email;

  private String rol;

  private String rolKey;

  private String session;


    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }
}
