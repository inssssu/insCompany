package bitc.full502.inscompany.domain.dto;

import bitc.full502.inscompany.domain.entity.BoardEntity;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardDTO {

    private int id;
    private String title;
    private String description;
    private int viewCount;
    private String writer;
    private LocalDate createDate;

    public BoardEntity toEntity() {
        return BoardEntity.builder()
                .title(this.title)
                .description(this.description)
                .writer(this.writer)
                .build();
    }
}
