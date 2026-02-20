package edu.bbte.idde.krim2255.spring.service;

import edu.bbte.idde.krim2255.spring.dataaccess.repository.ReviewJpaRepo;
import edu.bbte.idde.krim2255.spring.model.Review;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@Profile("jpa")
public class ReviewService {
    @Autowired
    private ReviewJpaRepo reviewJpaRepo;

    public Review save(Review review) {
        log.info("Saving review jpa");
        return reviewJpaRepo.save(review);
    }

    public Optional<Review> findById(Long reviewId) {
        log.info("FindByID review jpa");
        return reviewJpaRepo.findById(reviewId);
    }

    public void deleteById(Long reviewId) {
        log.info("DeleteByID review jpa");
        reviewJpaRepo.deleteById(reviewId);
    }

}
