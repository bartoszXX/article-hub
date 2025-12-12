package pl.kurs.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.kurs.model.AppUser;
import pl.kurs.model.Article;
import pl.kurs.model.dto.ArticleDto;

import java.time.LocalDateTime;
import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    @Query("""
                SELECT new pl.kurs.model.dto.ArticleDto(
                    a.id, a.author.id, a.title, a.topic, a.content,
                    COUNT(DISTINCT l.id), COUNT(DISTINCT c.id),
                    a.createdAt
                )
                FROM Article a
                LEFT JOIN a.likes l
                LEFT JOIN a.comments c
                GROUP BY a.id, a.author.id, a.title, a.topic, a.content, a.createdAt
            """)
    Page<ArticleDto> findAllWithCounts(Pageable pageable);

    @Query("SELECT a.author FROM Article a WHERE a.createdAt >= :start AND a.createdAt < :end GROUP BY a.author ORDER BY COUNT(a) DESC LIMIT 1")
    Optional<AppUser> findTopAuthorByDay(LocalDateTime start, LocalDateTime end);
}
