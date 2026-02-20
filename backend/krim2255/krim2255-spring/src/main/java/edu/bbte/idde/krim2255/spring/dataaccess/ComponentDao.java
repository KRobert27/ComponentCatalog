package edu.bbte.idde.krim2255.spring.dataaccess;


import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.DaoException;
import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.NotFoundException;
import edu.bbte.idde.krim2255.spring.model.Component;

import java.util.Collection;
import java.util.Optional;

public interface ComponentDao {

    Component create(Component component) throws NotFoundException, DaoException;

    Collection<Component> findAll() throws NotFoundException, DaoException;

    Collection<Component> findAllByStock(Boolean stock) throws NotFoundException, DaoException;

    Optional<Component> findById(Long id) throws NotFoundException, DaoException;

    Component update(Long id, Component component) throws NotFoundException, DaoException;

    void deleteById(Long id) throws NotFoundException, DaoException;
}
