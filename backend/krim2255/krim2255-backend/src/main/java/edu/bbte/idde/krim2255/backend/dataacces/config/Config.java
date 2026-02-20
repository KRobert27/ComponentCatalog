package edu.bbte.idde.krim2255.backend.dataacces.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Config {

    private String daotype;

    private String jdbcUrl;

    private String jdbcUsername;

    private String jdbcPassword;

    private int jdbcMaxPoolSize;

    private String jdbcDriverClassName;

}
