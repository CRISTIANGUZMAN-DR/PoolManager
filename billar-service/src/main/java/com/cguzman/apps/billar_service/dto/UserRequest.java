package com.cguzman.apps.billar_service.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserRequest {
    @NotNull
    @NotBlank
        private String name;

    @NotNull
    @NotBlank
        private String password;

}
