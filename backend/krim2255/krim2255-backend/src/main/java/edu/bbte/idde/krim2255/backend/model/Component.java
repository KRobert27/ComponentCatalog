package edu.bbte.idde.krim2255.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Component extends BaseEntity {

    private String name;

    private String type;

    private Double price;

    private Double weight;

    private Boolean inStock;


}
