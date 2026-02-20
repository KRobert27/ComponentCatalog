package edu.bbte.idde.krim2255.backend.dataacces.jdbc;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.krim2255.backend.dataacces.config.Config;
import edu.bbte.idde.krim2255.backend.dataacces.config.ConfigFactory;
import lombok.extern.slf4j.Slf4j;

import javax.sql.DataSource;

@Slf4j
public class DataSourceFactory {
    private static DataSource dataSource;

    public static synchronized DataSource getDataSource() {
        if (dataSource == null) {
            Config config = ConfigFactory.getConfig();
            log.info("Creating new HikariDataSource");
            var hikariConfig = new HikariConfig();
            hikariConfig.setJdbcUrl(config.getJdbcUrl());
            hikariConfig.setUsername(config.getJdbcUsername());
            hikariConfig.setPassword(config.getJdbcPassword());
            hikariConfig.setMaximumPoolSize(config.getJdbcMaxPoolSize());
            hikariConfig.setDriverClassName(config.getJdbcDriverClassName());
            dataSource = new HikariDataSource(hikariConfig);
            log.info("HikariDataSource instance created successfully");
        }
        return dataSource;
    }
}
