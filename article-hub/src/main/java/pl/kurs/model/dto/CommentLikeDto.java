package pl.kurs.model.dto;

import pl.kurs.model.CommentLike;

import java.time.LocalDateTime;

public record CommentLikeDto(long id, long userId, long commentId, LocalDateTime likedAt) {
    public static CommentLikeDto toDto(CommentLike commentLike) {
        return new CommentLikeDto(commentLike.getId(),
                commentLike.getAppUser().getId(),
                commentLike.getComment().getId(),
                commentLike.getLikedAt());
    }
}
