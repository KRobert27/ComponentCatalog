package edu.bbte.idde.krim2255.spring.dataaccess.repository;

import edu.bbte.idde.krim2255.spring.dataaccess.ComponentDao;
import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.DaoException;
import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.NotFoundException;
import edu.bbte.idde.krim2255.spring.model.Component;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
@Profile("jpa")
public interface ComponentJpaRepo extends JpaRepository<Component, Long>, ComponentDao {
    @Override
    @Query("SELECT c FROM Component c WHERE c.inStock = ?1")
    Collection<Component> findAllByStock(Boolean stock) throws NotFoundException, DaoException;

    @Override
    default Component create(Component component) throws NotFoundException, DaoException {
        return save(component);
    }

    @Override
    default Component update(Long id, Component component) throws NotFoundException, DaoException {
        if (!existsById(id)) {
            throw new NotFoundException("Component with id " + id + " not found.");
        }
        component.setId(id);
        return save(component);
    }

}