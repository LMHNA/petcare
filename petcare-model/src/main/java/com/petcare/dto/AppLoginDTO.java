package com.petcare.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AppLoginDTO {
    @NotBlank
    private String code;
}
