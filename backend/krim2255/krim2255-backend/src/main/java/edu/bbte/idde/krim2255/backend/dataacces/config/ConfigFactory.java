package edu.bbte.idde.krim2255.backend.dataacces.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Map;

@Slf4j
public class ConfigFactory {
    private static Config config;

    public static synchronized Config getConfig() {
        if (config == null) {
            var objMapper = new ObjectMapper(new YAMLFactory());
            log.info("Loading config application.yaml file");
            try {
                Map<String, Object> yamlConfig = objMapper.readValue(
                        ConfigFactory.class.getResource("/application.yaml"), Map.class);
                String activeProfile = System.getenv("IDDE_PROFILE");
                if (activeProfile == null) {
                    activeProfile = (String) ((Map<?, ?>) yamlConfig.get("profiles")).get("active");
                }
                Map<String, Object> profileConfig = (Map<String, Object>) yamlConfig.get(activeProfile);

                config = objMapper.convertValue(profileConfig, Config.class);
                log.info("Loading profile");
            } catch (IOException e) {
                log.warn("Could not read file");
            }
        }
        return config;
    }
}
