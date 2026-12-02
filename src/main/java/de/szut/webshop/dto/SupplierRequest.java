package de.szut.webshop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierRequest {

    @NotBlank(message = "name is mandatory")
    @Size(max = 50, message = "name must not be longer than 50 characters")
    private String name;

    @Pattern(regexp = "^\\+?[0-9 /()-]{5,25}$", message = "phone is not a valid phone number")
    private String phone;

    @NotBlank(message = "email is mandatory")
    @Email(message = "email is not a valid email address")
    private String email;
}
