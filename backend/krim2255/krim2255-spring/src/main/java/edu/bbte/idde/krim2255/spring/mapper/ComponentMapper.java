package edu.bbte.idde.krim2255.spring.mapper;

import edu.bbte.idde.krim2255.spring.model.Component;
import edu.bbte.idde.krim2255.spring.dto.in.ComponentInDto;
import edu.bbte.idde.krim2255.spring.dto.outt.ComponentOutDto;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collection;

@Mapper(componentModel = "spring", uses = ReviewMapper.class)
public abstract class ComponentMapper {
    @Mapping(target = "id", ignore = true)
    public abstract Component dtoToComponent(ComponentInDto componentInDto);

    @Mapping(target = "review", source = "reviews")
    public abstract ComponentOutDto componentToOutDto(Component component);

    @IterableMapping(elementTargetType = ComponentOutDto.class)
    public abstract Collection<ComponentOutDto> componentsToOutDtos(Collection<Component> components);
}
