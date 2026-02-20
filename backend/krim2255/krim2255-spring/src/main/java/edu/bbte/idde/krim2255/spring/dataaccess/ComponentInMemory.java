package edu.bbte.idde.krim2255.spring.dataaccess;


import edu.bbte.idde.krim2255.spring.dataaccess.exceptions.NotFoundException;
import edu.bbte.idde.krim2255.spring.model.Component;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Slf4j
@Repository
@Profile("mem")
public class ComponentInMemory implements ComponentDao {

    private final Map<Long, Component> components = new ConcurrentHashMap<>();

    private final AtomicLong incrementerId = new AtomicLong(0L);

    @Override
    public Component create(Component component) {

        component.setId(incrementerId.getAndIncrement());
        components.put(component.getId(), component);
        log.info("Created component");
        return component;

    }

    @Override
    public Collection<Component> findAll() {
        log.info("Retrieving all components");
        return components.values();

    }

    @Override
    public Optional<Component> findById(Long id) throws NotFoundException {
        Component component = components.get(id);
        if (component == null) {
            log.warn("Component not found");
            throw new NotFoundException("Component not found");
        }
        log.info("Found component");
        return Optional.ofNullable(components.get(id));
    }

    @Override
    public Component update(Long id, Component component) throws NotFoundException {
        if (components.get(id) == null) {
            log.warn("Component not found for update");
            throw new NotFoundException();
        }
        component.setId(id);
        components.put(id, component);
        log.info("Updated component");
        return component;
    }

    @Override
    public void deleteById(Long id) throws NotFoundException {
        if (components.remove(id) == null) {
            log.warn("Component not found for deletion ");
            throw new NotFoundException();
        }
        log.info("Deleted component");
    }

    @Override
    public Collection<Component> findAllByStock(Boolean stock) {
        log.info("Retrieving components with inStock = {}", stock);
        return components.values().stream()
                .filter(component -> component.getInStock().equals(stock))
                .collect(Collectors.toList());
    }
}
