package com.ECom.grocery.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerDto {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY) // To avoid id field from swagger Request models like POST, PUT, But still available in Response
    private Long id;

    @NotBlank
    private String name;

    @Email
    private String email;

    private String address;

    private String phone;
}