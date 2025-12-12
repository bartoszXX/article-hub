package pl.kurs.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pl.kurs.model.dto.CommentLikeDto;
import pl.kurs.service.CommentService;

@Controller
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
@Slf4j
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/{id}")
    public ResponseEntity<CommentLikeDto> likeComment(@PathVariable long id) {
        log.info("likeComment({})", id);
        CommentLikeDto commentLike = commentService.like(id);
        return new ResponseEntity<>(commentLike, HttpStatus.CREATED);
    }
}
