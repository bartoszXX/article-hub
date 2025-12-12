package pl.kurs.model.dto;

import pl.kurs.model.ArticleLike;

import java.time.LocalDateTime;

public record ArticleLikeDto(long id, long userId, long articleId, LocalDateTime likedAt) {
    public static ArticleLikeDto toDto(ArticleLike articleLike) {
        return new ArticleLikeDto(articleLike.getId(),
                articleLike.getAppUser().getId(),
                articleLike.getArticle().getId(),
                articleLike.getLikedAt());
    }
}
