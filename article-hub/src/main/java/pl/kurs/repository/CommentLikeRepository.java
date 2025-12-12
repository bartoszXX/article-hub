package pl.kurs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kurs.model.CommentLike;

public interface CommentLikeRepository extends JpaRepository<CommentLike, Long> {
}
