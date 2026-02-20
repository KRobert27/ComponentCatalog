package edu.bbte.idde.krim2255.spring.dataaccess.repository;

import edu.bbte.idde.krim2255.spring.model.Review;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Profile("jpa")
public interface ReviewJpaRepo extends JpaRepository<Review, Long> {
}
