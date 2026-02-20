package edu.bbte.idde.krim2255.backend.dataacces;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InMemoryDaoFactory extends AbstractDaoFactory {

    private ComponentDao componentDao;

    @Override
    public synchronized ComponentDao getComponentDao() {
        if (componentDao == null) {
            componentDao = new ComponentInMemory();
            log.info("Created new instance of ComponentInMemory DAO.");
        }
        return componentDao;
    }
}
