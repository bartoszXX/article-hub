package pl.kurs.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pl.kurs.model.command.CreateArticleCommand;
import pl.kurs.model.command.CreateCommentCommand;
import pl.kurs.model.dto.ArticleDto;
import pl.kurs.model.dto.ArticleLikeDto;
import pl.kurs.model.dto.CommentDto;
import pl.kurs.service.ArticleService;
import pl.kurs.service.CommentService;

@Controller
@RequestMapping("/api/v1/articles")
@RequiredArgsConstructor
@Slf4j
public class ArticleController {

    private final ArticleService articleService;
    private final CommentService commentService;

    @GetMapping
    public ResponseEntity<Page<ArticleDto>> findAllArticles(@PageableDefault Pageable pageable) {
        log.info("findAllArticles");
        return ResponseEntity.ok(articleService.findAll(pageable));
    }

    @GetMapping("/{id}/comments")
    public ResponseEntity<Page<CommentDto>> getComments(@PathVariable long id, @PageableDefault Pageable pageable) {
        log.info("getComments");
        return ResponseEntity.ok(commentService.getCommentsForArticle(id, pageable));
    }

    @PostMapping
    public ResponseEntity<ArticleDto> createArticle(@RequestBody @Valid CreateArticleCommand command) {
        log.info("createArticle({})", command);
        ArticleDto article = articleService.save(command);
        return new ResponseEntity<>(article, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<CommentDto> addComment(@PathVariable long id, @RequestBody @Valid CreateCommentCommand command) {
        log.info("addComment({},{})", id, command);
        CommentDto comment = commentService.save(id, command);
        return new ResponseEntity<>(comment, HttpStatus.CREATED);
    }

    @PostMapping("/{id}")
    public ResponseEntity<ArticleLikeDto> likeArticle(@PathVariable long id) {
        log.info("likeArticle({})", id);
        ArticleLikeDto articleLike = articleService.like(id);
        return new ResponseEntity<>(articleLike, HttpStatus.CREATED);
    }

}
