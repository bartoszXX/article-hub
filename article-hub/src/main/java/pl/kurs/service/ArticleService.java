package pl.kurs.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.kurs.model.AppUser;
import pl.kurs.model.Article;
import pl.kurs.model.ArticleLike;
import pl.kurs.model.command.CreateArticleCommand;
import pl.kurs.model.dto.ArticleDto;
import pl.kurs.model.dto.ArticleLikeDto;
import pl.kurs.repository.ArticleLikeRepository;
import pl.kurs.repository.ArticleRepository;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final CurrentUserService currentUserService;
    private final BannedWordService bannedWordService;
    private final ArticleLikeRepository likeRepository;

    @Transactional(readOnly = true)
    public Page<ArticleDto> findAll(Pageable pageable) {
        return articleRepository.findAllWithCounts(pageable);
    }

    @Transactional
    public ArticleDto save(CreateArticleCommand command) {
        AppUser currentUser = currentUserService.getCurrentUser();
        bannedWordService.validateContent(command.getContent());

        return ArticleDto.toDto(articleRepository.save(new Article(currentUser, command.getContent(), command.getTopic(), command.getTitle())));
    }

    @Transactional
    public ArticleLikeDto like(long id) {
        AppUser currentUser = currentUserService.getCurrentUser();
        Article article = articleRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Article id %d not found".formatted(id)));

        return ArticleLikeDto.toDto(likeRepository.save(new ArticleLike(currentUser, article)));
    }

}
