package edu.bbte.idde.krim2255.backend.dataacces.jdbc;

import edu.bbte.idde.krim2255.backend.dataacces.AbstractDaoFactory;
import edu.bbte.idde.krim2255.backend.dataacces.ComponentDao;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ComponentJdbcDaoFactory extends AbstractDaoFactory {

    private ComponentDao componentDao;

    @Override
    public synchronized ComponentDao getComponentDao() {
        if (componentDao == null) {
            log.info("Initializing new ComponentJdbcDao instance");
            componentDao = new ComponentJdbcDao();
        }
        return componentDao;
    }
}
