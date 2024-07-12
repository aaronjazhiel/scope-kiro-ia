package com.walmart.mx.isd.scope.core.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RefreshTokenDTO {
    private  String accessToken;
    private  String refreshToken;
    private  Long expiresAt;

}
