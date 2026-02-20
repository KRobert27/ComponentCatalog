package edu.bbte.idde.krim2255.spring.dto.outt;

import lombok.Data;

import java.util.List;

@Data
public class ComponentOutDto {
    private Long id;
    private String name;
    private String type;
    private Double price;
    private Double weight;
    private Boolean inStock;
    private List<ReviewOutDto> review;
}
