package pl.kurs.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.kurs.model.AppUser;
import pl.kurs.repository.ArticleRepository;
import pl.kurs.repository.CommentRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final ArticleRepository articleRepository;
    private final CommentRepository commentRepository;
    private final EmailService emailService;

    @Scheduled(cron = "0 0 0 * * *")
    @Transactional(readOnly = true)
    public void rewardTopUsers() {
        LocalDateTime start = LocalDate.now().minusDays(1).atStartOfDay();
        LocalDateTime end = LocalDate.now().atStartOfDay();

        Optional<AppUser> bestArticleUser = articleRepository.findTopAuthorByDay(start, end);
        Optional<AppUser> bestCommentUser = commentRepository.findTopCommenterByDay(start, end);

        bestArticleUser.ifPresent(id -> emailService.sendEmail(bestArticleUser.get().getEmail(), "publishing articles"));
        bestCommentUser.ifPresent(id -> emailService.sendEmail(bestCommentUser.get().getEmail(), "writing comments"));
    }

}
