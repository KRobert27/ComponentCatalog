package edu.bbte.idde.krim2255.spring.mapper;

import edu.bbte.idde.krim2255.spring.dto.in.ReviewInDto;
import edu.bbte.idde.krim2255.spring.dto.outt.ReviewOutDto;
import edu.bbte.idde.krim2255.spring.model.Review;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collection;

@Mapper(componentModel = "spring")
public abstract class ReviewMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "component", ignore = true)
    public abstract Review dtoToReview(ReviewInDto reviewInDto);

    public abstract ReviewOutDto reviewOutDto(Review review);

    @IterableMapping(elementTargetType = ReviewOutDto.class)
    public abstract Collection<ReviewOutDto> reviewsToOutDtos(Collection<Review> reviews);
}
