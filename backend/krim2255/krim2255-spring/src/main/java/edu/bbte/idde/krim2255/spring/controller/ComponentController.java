package edu.bbte.idde.krim2255.spring.controller;

import edu.bbte.idde.krim2255.spring.dto.in.ComponentInDto;
import edu.bbte.idde.krim2255.spring.dto.outt.ComponentOutDto;
import edu.bbte.idde.krim2255.spring.mapper.ComponentMapper;
import edu.bbte.idde.krim2255.spring.service.ComponentService;
import edu.bbte.idde.krim2255.spring.service.exceptions.NotFoundServiceException;
import edu.bbte.idde.krim2255.spring.service.exceptions.ServiceException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Slf4j
@RestController
@RequestMapping("/components")
@CrossOrigin(origins = "*")
public class ComponentController {
    @Autowired
    private ComponentService componentService;
    @Autowired
    private ComponentMapper componentMapper;

    @GetMapping
    public Collection<ComponentOutDto> findAll(@RequestParam(name = "inStock", required = false) Boolean inStock)
            throws NotFoundServiceException, ServiceException {

        if (inStock == null) {
            return componentMapper.componentsToOutDtos(componentService.findAll());
        }
        return componentMapper.componentsToOutDtos(componentService.findAllByStock(inStock));

    }

    @GetMapping("/{id}")
    public ComponentOutDto findById(@PathVariable(name = "id") Long id) throws NotFoundServiceException,
            ServiceException {
        var component = componentService.findById(id);
        return componentMapper.componentToOutDto(component.get());
    }

    @PostMapping
    public ComponentOutDto create(@RequestBody @Valid ComponentInDto componentInDto)
            throws NotFoundServiceException, ServiceException {
        var component = componentMapper.dtoToComponent(componentInDto);
        var createdComponent = componentService.create(component);
        return componentMapper.componentToOutDto(createdComponent);
    }

    @PutMapping("/{id}")
    public ComponentOutDto update(@PathVariable(name = "id") Long id,
                                  @RequestBody @Valid ComponentInDto componentInDto)
            throws NotFoundServiceException, ServiceException {
        var component = componentMapper.dtoToComponent(componentInDto);
        var updatedComponent = componentService.update(id, component);
        return componentMapper.componentToOutDto(updatedComponent);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComponent(@PathVariable(name = "id") Long id) throws NotFoundServiceException, ServiceException {
        componentService.deleteById(id);
    }


}
