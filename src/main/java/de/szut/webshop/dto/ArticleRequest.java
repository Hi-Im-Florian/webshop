package de.szut.webshop.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ArticleRequest {

    @NotBlank(message = "designation is mandatory")
    @Size(max = 50, message = "designation must not be longer than 50 characters")
    private String designation;

    @NotNull(message = "price is mandatory")
    @DecimalMin(value = "0.0", message = "price must be greater than or equal to 0")
    private Double price;

    @NotNull(message = "supplierId is mandatory")
    private Long supplierId;
}
