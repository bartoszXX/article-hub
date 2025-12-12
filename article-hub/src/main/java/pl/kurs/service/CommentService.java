package pl.kurs.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.kurs.model.AppUser;
import pl.kurs.model.Article;
import pl.kurs.model.Comment;
import pl.kurs.model.CommentLike;
import pl.kurs.model.command.CreateCommentCommand;
import pl.kurs.model.dto.CommentDto;
import pl.kurs.model.dto.CommentLikeDto;
import pl.kurs.repository.ArticleRepository;
import pl.kurs.repository.CommentLikeRepository;
import pl.kurs.repository.CommentRepository;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final ArticleRepository articleRepository;
    private final CommentLikeRepository likeRepository;
    private final CurrentUserService currentUserService;
    private final BannedWordService bannedWordService;

    @Transactional(readOnly = true)
    public Page<CommentDto> getCommentsForArticle(long articleId, Pageable pageable) {
        return commentRepository.findByArticleIdWithLikes(articleId, pageable);
    }

    @Transactional
    public CommentDto save(long articleId, CreateCommentCommand command) {
        AppUser currentUser = currentUserService.getCurrentUser();
        Article article = articleRepository.findById(articleId).orElseThrow(() -> new EntityNotFoundException("Article id %d not found".formatted(articleId)));
        bannedWordService.validateContent(command.getContent());

        return CommentDto.toDto(commentRepository.save(new Comment(currentUser, command.getContent(), article)));
    }

    @Transactional
    public CommentLikeDto like(long id) {
        AppUser currentUser = currentUserService.getCurrentUser();
        Comment comment = commentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Comment id %d not found".formatted(id)));

        return CommentLikeDto.toDto(likeRepository.save(new CommentLike(currentUser, comment)));
    }
}
