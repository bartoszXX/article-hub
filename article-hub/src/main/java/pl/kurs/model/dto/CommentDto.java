package pl.kurs.model.dto;

import pl.kurs.model.Comment;

import java.time.LocalDateTime;

public record CommentDto(long id, long authorId, String content, long likes, LocalDateTime createdAt) {
    public static CommentDto toDto(Comment comment) {
        return new CommentDto(comment.getId(),
                comment.getAuthor().getId(),
                comment.getContent(),
                comment.getLikes().size(),
                comment.getCreatedAt());
    }
}
