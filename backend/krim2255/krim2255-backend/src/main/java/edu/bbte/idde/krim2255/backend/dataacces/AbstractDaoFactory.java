package edu.bbte.idde.krim2255.backend.dataacces;

import edu.bbte.idde.krim2255.backend.dataacces.config.Config;
import edu.bbte.idde.krim2255.backend.dataacces.config.ConfigFactory;
import edu.bbte.idde.krim2255.backend.dataacces.jdbc.ComponentJdbcDaoFactory;

public abstract class AbstractDaoFactory {

    private static AbstractDaoFactory daoFactory;

    public abstract ComponentDao getComponentDao();

    public static synchronized AbstractDaoFactory getInstance() {
        if (daoFactory == null) {
            Config config = ConfigFactory.getConfig();
            if ("mem".equals(config.getDaotype())) {
                daoFactory = new InMemoryDaoFactory();
            } else if ("jdbc".equals(config.getDaotype())) {
                daoFactory = new ComponentJdbcDaoFactory();
            } else {
                daoFactory = new InMemoryDaoFactory();
            }
        }
        return daoFactory;
    }

}
