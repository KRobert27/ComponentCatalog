package edu.bbte.idde.krim2255.backend.service;

import edu.bbte.idde.krim2255.backend.dataacces.AbstractDaoFactory;
import edu.bbte.idde.krim2255.backend.dataacces.ComponentDao;
import edu.bbte.idde.krim2255.backend.dataacces.exceptions.DaoException;
import edu.bbte.idde.krim2255.backend.dataacces.exceptions.NotFoundException;
import edu.bbte.idde.krim2255.backend.model.Component;
import edu.bbte.idde.krim2255.backend.service.exceptions.NotFoundServiceException;
import edu.bbte.idde.krim2255.backend.service.exceptions.ServiceException;
import lombok.extern.slf4j.Slf4j;

import java.util.Collection;
import java.util.Optional;

@Slf4j
public class ComponentService {

    private final ComponentDao componentDao = AbstractDaoFactory.getInstance().getComponentDao();

    public Component create(Component component) throws NotFoundServiceException, ServiceException {
        log.info("Creating component");
        try {
            return componentDao.create(component);
        } catch (NotFoundException e) {
            log.error("Error creating component");
            throw new NotFoundServiceException("Error creating component", e);
        } catch (DaoException e) {
            throw new ServiceException("Error creating component jdbc", e);
        }
    }

    public Collection<Component> findAll() throws NotFoundServiceException, ServiceException {
        log.info("Retrieving all components.");
        try {
            return componentDao.findAll();
        } catch (NotFoundException e) {
            log.warn("Components not found");
            throw new NotFoundServiceException("Failed to retrive all components ! ", e);
        } catch (DaoException e) {
            throw new ServiceException("Failed to retrive all components !", e);
        }

    }

    public Optional<Component> findById(Long id) throws NotFoundServiceException, ServiceException {
        log.info("Finding component");
        try {
            return componentDao.findById(id);
        } catch (NotFoundException e) {
            log.warn("Component not found");
            throw new NotFoundServiceException("Component not found", e);
        } catch (DaoException e) {
            throw new ServiceException("Component not found jdbc", e);
        }
    }

    public Component update(Component component) throws NotFoundServiceException, ServiceException {
        log.info("Updating component");
        try {
            return componentDao.update(component);
        } catch (NotFoundException e) {
            log.warn("Component not found for update");
            throw new NotFoundServiceException("Component not found", e);
        } catch (DaoException e) {
            throw new ServiceException("Component not found", e);
        }
    }

    public void delete(Long id) throws NotFoundServiceException, ServiceException {
        log.info("Deleting component");
        try {
            componentDao.delete(id);
        } catch (NotFoundException e) {
            log.warn("Component not found for deletion");
            throw new NotFoundServiceException("Component not found", e);
        } catch (DaoException e) {
            throw new ServiceException("Component not found jdbc", e);
        }
    }
}
