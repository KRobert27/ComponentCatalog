package edu.bbte.idde.krim2255.spring.controller;

import edu.bbte.idde.krim2255.spring.dto.in.ReviewInDto;
import edu.bbte.idde.krim2255.spring.dto.outt.ReviewOutDto;
import edu.bbte.idde.krim2255.spring.mapper.ReviewMapper;
import edu.bbte.idde.krim2255.spring.model.Review;
import edu.bbte.idde.krim2255.spring.service.ComponentService;
import edu.bbte.idde.krim2255.spring.service.ReviewService;
import edu.bbte.idde.krim2255.spring.service.exceptions.NotFoundServiceException;
import edu.bbte.idde.krim2255.spring.service.exceptions.ServiceException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/components/{componentId}/reviews")
@Profile("jpa")
@CrossOrigin(origins = "*")
public class ReviewController {
    @Autowired
    private ComponentService componentService;
    @Autowired
    private ReviewService reviewService;
    @Autowired
    private ReviewMapper reviewMapper;

    @GetMapping
    public Collection<ReviewOutDto> getReviewsByComponent(@PathVariable Long componentId)
            throws NotFoundServiceException, ServiceException {

        var component = componentService.findById(componentId);

        if (component.isEmpty()) {
            throw new NotFoundServiceException("Component with ID " + componentId + " not found.");
        }

        return reviewMapper.reviewsToOutDtos(component.get().getReviews());
    }

    @PostMapping
    public ReviewOutDto addReviewToComponent(@PathVariable Long componentId,
                                             @RequestBody @Valid ReviewInDto reviewInDto)
            throws NotFoundServiceException, ServiceException {
        var component = componentService.findById(componentId);

        if (component.isEmpty()) {
            throw new NotFoundServiceException("Component with ID " + componentId + " not found.");
        }

        Review review = reviewMapper.dtoToReview(reviewInDto);
        review.setComponent(component.get());

        return reviewMapper.reviewOutDto(reviewService.save(review));
    }

    @DeleteMapping("{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReviewFromComponent(@PathVariable Long componentId, @PathVariable Long reviewId)
            throws NotFoundServiceException, ServiceException {

        var component = componentService.findById(componentId);

        if (component.isEmpty()) {
            throw new NotFoundServiceException("Component with ID " + componentId + " not found.");
        }

        var review = reviewService.findById(reviewId);

        if (review.isEmpty()) {
            throw new NotFoundServiceException("Review with ID " + reviewId + " not found.");
        }

        if (!review.get().getComponent().getId().equals(componentId)) {
            throw new IllegalArgumentException("Review does not belong to the specified component.");
        }

        reviewService.deleteById(reviewId);
    }

    @GetMapping("/{reviewId}")
    public ReviewOutDto getReviewById(@PathVariable Long componentId, @PathVariable Long reviewId)
            throws NotFoundServiceException, ServiceException {

        var component = componentService.findById(componentId);

        if (component.isEmpty()) {
            throw new NotFoundServiceException("Component with ID " + componentId + " not found.");
        }

        var review = reviewService.findById(reviewId);

        if (review.isEmpty()) {
            throw new NotFoundServiceException("Review with ID " + reviewId + " not found.");
        }

        if (!review.get().getComponent().getId().equals(componentId)) {
            throw new NotFoundServiceException("Review does not belong to the specified component.");
        }

        return reviewMapper.reviewOutDto(review.get());
    }
}
