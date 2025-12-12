package pl.kurs.model.command;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateArticleCommand {

    @NotNull
    private Long articleId;
    @NotBlank
    private String title;
    @NotBlank
    private String topic;
    @NotBlank
    private String content;
}
