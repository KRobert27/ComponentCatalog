package edu.bbte.idde.krim2255.spring.dataaccess.jdbc;

import edu.bbte.idde.krim2255.spring.dataaccess.ComponentDao;
import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.DaoException;
import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.NotFoundException;
import edu.bbte.idde.krim2255.spring.model.Component;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

@Slf4j
@Repository
@Profile("jdbc")
public class ComponentJdbcDao implements ComponentDao {

    @Autowired
    private DataSource dataSource;

    @Override
    public Component create(Component component) throws DaoException {
        String sql = "INSERT INTO components (name, type, price, weight, inStock) VALUES (?, ?, ?, ?, ?)";
        try (var connection = dataSource.getConnection();
             var statement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, component.getName());
            statement.setString(2, component.getType());
            statement.setDouble(3, component.getPrice());
            statement.setDouble(4, component.getWeight());
            statement.setBoolean(5, component.getInStock());

            statement.executeUpdate();

            try (var generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    component.setId(generatedKeys.getLong(1));
                    log.info("Created component");
                }
            }
            return component;
        } catch (SQLException e) {
            log.error("Error creating component");
            throw new DaoException("Error creating component jdbc", e);
        }

    }

    @Override
    public Collection<Component> findAll() throws DaoException {
        Collection<Component> components = new ArrayList<>();
        String sql = "SELECT * FROM components";
        try (var connection = dataSource.getConnection(); var statement = connection.prepareStatement(sql)) {
            var res = statement.executeQuery();
            while (res.next()) {
                Component component = createComponent(res);
                components.add(component);
            }
            log.info("Retrieved all components");
            return components;
        } catch (SQLException e) {
            log.error("Error retrieving components");
            throw new DaoException("Failed to retrive all components ! jdbc ", e);
        }
    }

    @Override
    public Collection<Component> findAllByStock(Boolean stock) throws DaoException {
        Collection<Component> components = new ArrayList<>();
        String sql = "SELECT * FROM components WHERE inStock = ?";
        try (var connection = dataSource.getConnection(); var statement = connection.prepareStatement(sql)) {
            statement.setBoolean(1, stock);
            var res = statement.executeQuery();
            while (res.next()) {
                Component component = createComponent(res);
                components.add(component);
            }
            log.info("Retrieved all components by stock");
            return components;
        } catch (SQLException e) {
            log.error("Error retrieving components by stock");
            throw new DaoException("Failed to retrive all components by stock ! jdbc ", e);
        }
    }

    private Component createComponent(ResultSet res) throws SQLException {
        Component component = new Component();
        component.setId(res.getLong("id"));
        component.setName(res.getString("name"));
        component.setType(res.getString("type"));
        component.setPrice(res.getDouble("price"));
        component.setWeight(res.getDouble("weight"));
        component.setInStock(res.getBoolean("inStock"));
        return component;
    }

    @Override
    public Optional<Component> findById(Long id) throws DaoException, NotFoundException {
        String sql = "SELECT * FROM components WHERE id = ?";
        try (var connection = dataSource.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try (var result = statement.executeQuery()) {
                if (result.next()) {
                    var component = createComponent(result);
                    log.info("Found component");
                    return Optional.of(component);
                } else {
                    log.warn("Component not found");
                    throw new NotFoundException("Component not found.");
                }
            }
        } catch (SQLException e) {
            log.error("Error finding component");
            throw new DaoException("Error findById method jdbc", e);
        }
    }

    @Override
    public Component update(Long id, Component component) throws DaoException, NotFoundException {
        String sql = "UPDATE components SET name = ?, type = ?, price = ?, weight = ?, inStock = ? WHERE id = ?";
        try (var connection = dataSource.getConnection();
             var statement = connection.prepareStatement(sql)) {
            statement.setString(1, component.getName());
            statement.setString(2, component.getType());
            statement.setDouble(3, component.getPrice());
            statement.setDouble(4, component.getWeight());
            statement.setBoolean(5, component.getInStock());
            statement.setLong(6, id);

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                log.warn("Component not found for update");
                throw new NotFoundException("Component not found");
            }
            log.info("Updated component");
            component.setId(id);
            return component;
        } catch (SQLException e) {
            log.error("Error updating component");
            throw new DaoException("Error deleting component jdbc", e);
        }

    }

    @Override
    public void deleteById(Long id) throws NotFoundException, DaoException {
        String sql = "DELETE FROM components WHERE id = ?";
        try (var connection = dataSource.getConnection();
             var statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                log.warn("Component not found for deletion");
                throw new NotFoundException("Component not found");
            }
            log.info("Deleted component");
        } catch (SQLException e) {
            log.error("Error deleting component");
            throw new DaoException("Error deleting component jdbc", e);
        }

    }
}
