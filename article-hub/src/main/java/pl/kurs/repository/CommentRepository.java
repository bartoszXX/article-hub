package pl.kurs.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.kurs.model.AppUser;
import pl.kurs.model.Comment;
import pl.kurs.model.dto.CommentDto;

import java.time.LocalDateTime;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment, Long> {


    @Query("""
                SELECT new pl.kurs.model.dto.CommentDto(
                    c.id, c.author.id, c.content, COUNT(cl.id), c.createdAt
                )
                FROM Comment c
                LEFT JOIN c.likes cl
                WHERE c.article.id = :articleId
                GROUP BY c.id, c.author.id, c.content, c.createdAt
            """)
    Page<CommentDto> findByArticleIdWithLikes(long articleId, Pageable pageable);

    @Query("SELECT c.author FROM Comment c WHERE c.createdAt >= :start AND c.createdAt < :end GROUP BY c.author ORDER BY COUNT(c) DESC LIMIT 1")
    Optional<AppUser> findTopCommenterByDay(LocalDateTime start, LocalDateTime end);
}
