package edu.bbte.idde.krim2255.backend.dataacces;

import edu.bbte.idde.krim2255.backend.dataacces.exceptions.DaoException;
import edu.bbte.idde.krim2255.backend.dataacces.exceptions.NotFoundException;
import edu.bbte.idde.krim2255.backend.model.Component;

import java.util.Collection;
import java.util.Optional;

public interface ComponentDao {

    Component create(Component component) throws NotFoundException, DaoException;

    Collection<Component> findAll() throws NotFoundException, DaoException;

    Optional<Component> findById(Long id) throws NotFoundException, DaoException;

    Component update(Component component) throws NotFoundException, DaoException;

    void delete(Long id) throws NotFoundException, DaoException;
}
