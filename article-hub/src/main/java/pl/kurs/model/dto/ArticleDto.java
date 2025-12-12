package pl.kurs.model.dto;

import pl.kurs.model.Article;

import java.time.LocalDateTime;

public record ArticleDto(long id, long authorId, String title, String topic, String content, long likes, long comments,
                         LocalDateTime createdAt) {
    public static ArticleDto toDto(Article article) {
        return new ArticleDto(article.getId(),
                article.getAuthor().getId(),
                article.getTitle(),
                article.getTopic(),
                article.getContent(),
                article.getLikes().size(),
                article.getComments().size(),
                article.getCreatedAt());
    }
}
