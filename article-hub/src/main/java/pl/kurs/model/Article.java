package pl.kurs.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String title;
    private String topic;

    @Lob
    private String content;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private AppUser author;

    @OneToMany(mappedBy = "article")
    private Set<ArticleLike> likes = new HashSet<>();

    @OneToMany(mappedBy = "article")
    private Set<Comment> comments = new HashSet<>();

    public Article(AppUser author, String content, String topic, String title) {
        this.author = author;
        this.content = content;
        this.topic = topic;
        this.title = title;
    }
}
