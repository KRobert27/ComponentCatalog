package edu.bbte.idde.krim2255.spring.dto.in;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ComponentInDto {

    @NotBlank
    @Size(max = 255)
    private String name;

    @NotBlank
    @Size(max = 100)
    private String type;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    @Positive
    private Double weight;

    @NotNull
    private Boolean inStock;
}
