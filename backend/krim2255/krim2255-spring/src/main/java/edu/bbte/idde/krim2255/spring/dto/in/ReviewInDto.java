package edu.bbte.idde.krim2255.spring.dto.in;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ReviewInDto {
    @NotBlank
    @Size(max = 500)
    private String content;
    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;
}
