package pl.kurs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kurs.model.ArticleLike;

public interface ArticleLikeRepository extends JpaRepository<ArticleLike, Long> {
}
