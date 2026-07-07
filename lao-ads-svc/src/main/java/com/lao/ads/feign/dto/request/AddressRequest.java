package com.lao.ads.feign.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class AddressRequest {
    @NotNull
    @NotBlank
    private Long userId;
    @NotNull
    @NotBlank
    private String firebaseToken;
}
