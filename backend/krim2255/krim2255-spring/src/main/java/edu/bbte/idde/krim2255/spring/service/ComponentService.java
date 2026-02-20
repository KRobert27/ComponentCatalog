package edu.bbte.idde.krim2255.spring.service;


import edu.bbte.idde.krim2255.spring.dataaccess.ComponentDao;
import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.DaoException;
import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.NotFoundException;
import edu.bbte.idde.krim2255.spring.model.Component;
import edu.bbte.idde.krim2255.spring.service.exceptions.NotFoundServiceException;
import edu.bbte.idde.krim2255.spring.service.exceptions.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Slf4j
@Service
public class ComponentService {

    @Autowired
    private ComponentDao componentDao;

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

    public Collection<Component> findAllByStock(Boolean stock) throws NotFoundServiceException, ServiceException {
        log.info("Retrieving all components by stock.");
        try {
            return componentDao.findAllByStock(stock);
        } catch (NotFoundException e) {
            log.warn("Components not found");
            throw new NotFoundServiceException("Failed to retrive all components by stock ! ", e);
        } catch (DaoException e) {
            throw new ServiceException("Failed to retrive all components by stock !", e);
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

    public Component update(Long id, Component component) throws NotFoundServiceException, ServiceException {
        log.info("Updating component");
        try {
            return componentDao.update(id, component);
        } catch (NotFoundException e) {
            log.warn("Component not found for update");
            throw new NotFoundServiceException("Component not found", e);
        } catch (DaoException e) {
            throw new ServiceException("Component not found", e);
        }
    }

    public void deleteById(Long id) throws NotFoundServiceException, ServiceException {
        log.info("Deleting component");
        try {
            componentDao.deleteById(id);
        } catch (NotFoundException e) {
            log.warn("Component not found for deletion");
            throw new NotFoundServiceException("Component not found", e);
        } catch (DaoException e) {
            throw new ServiceException("Component not found jdbc", e);
        }
    }
}
