package pl.kurs.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"app_user_id", "article_id"}))
@Getter
@Setter
@NoArgsConstructor
public class ArticleLike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "app_user_id")
    private AppUser appUser;

    @ManyToOne
    @JoinColumn(name = "article_id")
    private Article article;

    @CreationTimestamp
    private LocalDateTime likedAt;

    public ArticleLike(AppUser appUser, Article article) {
        this.appUser = appUser;
        this.article = article;
    }
}
